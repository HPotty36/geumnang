package com.geumnang.app.update

import android.content.Context
import com.geumnang.app.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import java.security.MessageDigest
import kotlin.coroutines.coroutineContext

data class ReleaseInfo(
    val tagName: String,
    val version: AppVersion,
    val title: String,
    val notes: String,
    val htmlUrl: String,
    val publishedAt: String,
    val apkName: String,
    val apkDownloadUrl: String,
    val apkSizeBytes: Long,
    val expectedSha256: String?,
)

sealed interface CheckReleaseResult {
    data class UpdateAvailable(val release: ReleaseInfo) : CheckReleaseResult
    data class UpToDate(val latestTag: String?) : CheckReleaseResult
    data object NoReleasesYet : CheckReleaseResult
    data class Error(val message: String) : CheckReleaseResult
}

sealed interface DownloadResult {
    data class Success(val apkFile: File) : DownloadResult
    data class Error(val message: String) : DownloadResult
}

@Serializable
private data class GitHubReleaseDto(
    @SerialName("tag_name") val tagName: String = "",
    val name: String = "",
    val body: String = "",
    @SerialName("html_url") val htmlUrl: String = "",
    @SerialName("published_at") val publishedAt: String = "",
    val draft: Boolean = false,
    val prerelease: Boolean = false,
    val assets: List<GitHubAssetDto> = emptyList(),
)

@Serializable
private data class GitHubAssetDto(
    val name: String = "",
    val size: Long = 0L,
    @SerialName("browser_download_url") val browserDownloadUrl: String = "",
    val digest: String? = null,
)

class GitHubUpdater(
    private val context: Context,
    private val repo: String = BuildConfig.GITHUB_REPO,
) {
    private val json = Json { ignoreUnknownKeys = true }

    private val updatesDir: File
        get() = File(context.applicationContext.cacheDir, "updates").apply { mkdirs() }

    suspend fun checkLatestRelease(currentVersionName: String = BuildConfig.VERSION_NAME): CheckReleaseResult =
        withContext(Dispatchers.IO) {
            val currentVersion = AppVersion.parse(currentVersionName) ?: AppVersion(1, 0, 0)
            val endpoint = "https://api.github.com/repos/$repo/releases/latest"

            var connection: HttpURLConnection? = null
            try {
                connection = (URL(endpoint).openConnection() as HttpURLConnection).apply {
                    requestMethod = "GET"
                    connectTimeout = 10_000
                    readTimeout = 12_000
                    setRequestProperty("Accept", "application/vnd.github+json")
                    setRequestProperty("User-Agent", "Geumnang/$currentVersionName")
                }

                when (val code = connection.responseCode) {
                    HttpURLConnection.HTTP_OK -> {
                        val payload = connection.inputStream.bufferedReader().use { it.readText() }
                        val dto = json.decodeFromString<GitHubReleaseDto>(payload)
                        val latestVersion = AppVersion.parse(dto.tagName)
                            ?: return@withContext CheckReleaseResult.Error("릴리스 버전 형식(${dto.tagName})을 읽을 수 없습니다.")

                        if (latestVersion <= currentVersion) {
                            return@withContext CheckReleaseResult.UpToDate(dto.tagName)
                        }

                        val apkAsset = dto.assets.firstOrNull {
                            it.name.endsWith(".apk", ignoreCase = true) && it.browserDownloadUrl.isNotBlank()
                        } ?: return@withContext CheckReleaseResult.Error(
                            "새 릴리스(${dto.tagName})에 설치 가능한 APK 파일이 첨부되어 있지 않습니다.",
                        )

                        val sha256 = extractSha256(apkAsset.digest, dto.body, apkAsset.name)

                        CheckReleaseResult.UpdateAvailable(
                            ReleaseInfo(
                                tagName = dto.tagName,
                                version = latestVersion,
                                title = dto.name.ifBlank { dto.tagName },
                                notes = dto.body.trim(),
                                htmlUrl = dto.htmlUrl.ifBlank { "https://github.com/$repo/releases" },
                                publishedAt = dto.publishedAt,
                                apkName = apkAsset.name,
                                apkDownloadUrl = apkAsset.browserDownloadUrl,
                                apkSizeBytes = apkAsset.size,
                                expectedSha256 = sha256,
                            ),
                        )
                    }

                    HttpURLConnection.HTTP_NOT_FOUND -> CheckReleaseResult.NoReleasesYet

                    403 -> CheckReleaseResult.Error("GitHub 요청 한도에 잠시 도달했습니다. 잠시 후 다시 시도해 주세요.")

                    else -> CheckReleaseResult.Error("업데이트 확인에 실패했습니다 (HTTP $code).")
                }
            } catch (_: IOException) {
                CheckReleaseResult.Error("네트워크에 연결할 수 없습니다. 인터넷 상태를 확인해 주세요.")
            } catch (e: Exception) {
                CheckReleaseResult.Error("업데이트 확인 중 오류가 발생했습니다: ${e.message ?: "알 수 없는 오류"}")
            } finally {
                connection?.disconnect()
            }
        }

    suspend fun downloadAndVerifyApk(
        release: ReleaseInfo,
        onProgress: (downloadedBytes: Long, totalBytes: Long) -> Unit,
        onVerifying: () -> Unit,
    ): DownloadResult = withContext(Dispatchers.IO) {
        val safeFileName = release.apkName.replace(Regex("[^a-zA-Z0-9._-]"), "_")
        val targetFile = File(updatesDir, safeFileName)
        val tempFile = File(updatesDir, "$safeFileName.part")

        // Remove stale APKs from previous versions
        updatesDir.listFiles()?.forEach { file ->
            if (file.name != safeFileName && file.name != tempFile.name) {
                file.delete()
            }
        }

        // Reuse already downloaded and verified file if exact match
        if (targetFile.exists() && isFileValid(targetFile, release.apkSizeBytes, release.expectedSha256)) {
            onProgress(targetFile.length(), targetFile.length())
            return@withContext DownloadResult.Success(targetFile)
        }

        var connection: HttpURLConnection? = null
        try {
            connection = openFollowingRedirects(release.apkDownloadUrl)
            val code = connection.responseCode
            if (code != HttpURLConnection.HTTP_OK) {
                return@withContext DownloadResult.Error("APK를 내려받지 못했습니다 (HTTP $code).")
            }

            val totalBytes = connection.contentLengthLong.takeIf { it > 0L } ?: release.apkSizeBytes
            val digest = MessageDigest.getInstance("SHA-256")
            var downloaded = 0L

            connection.inputStream.use { input ->
                FileOutputStream(tempFile).use { output ->
                    val buffer = ByteArray(16 * 1024)
                    var read = input.read(buffer)
                    while (read != -1) {
                        coroutineContext.ensureActive()
                        output.write(buffer, 0, read)
                        digest.update(buffer, 0, read)
                        downloaded += read
                        onProgress(downloaded, totalBytes)
                        read = input.read(buffer)
                    }
                    output.flush()
                }
            }

            onVerifying()

            if (release.apkSizeBytes > 0L && tempFile.length() != release.apkSizeBytes) {
                tempFile.delete()
                return@withContext DownloadResult.Error("내려받은 파일 크기가 릴리스 정보와 다릅니다. 다시 시도해 주세요.")
            }

            val actualSha256 = digest.digest().joinToString("") { "%02x".format(it) }
            if (!release.expectedSha256.isNullOrBlank() &&
                !actualSha256.equals(release.expectedSha256, ignoreCase = true)
            ) {
                tempFile.delete()
                return@withContext DownloadResult.Error("파일 무결성(SHA-256) 검증에 실패해 설치를 중단했습니다.")
            }

            if (targetFile.exists()) targetFile.delete()
            if (!tempFile.renameTo(targetFile)) {
                tempFile.copyTo(targetFile, overwrite = true)
                tempFile.delete()
            }

            DownloadResult.Success(targetFile)
        } catch (_: IOException) {
            tempFile.delete()
            DownloadResult.Error("내려받는 도중 네트워크 연결이 끊겼습니다. 다시 시도해 주세요.")
        } catch (e: Exception) {
            tempFile.delete()
            DownloadResult.Error("다운로드 중 오류가 발생했습니다: ${e.message ?: "알 수 없는 오류"}")
        } finally {
            connection?.disconnect()
        }
    }

    private fun openFollowingRedirects(startUrl: String, maxRedirects: Int = 5): HttpURLConnection {
        var currentUrl = startUrl
        repeat(maxRedirects) {
            val conn = (URL(currentUrl).openConnection() as HttpURLConnection).apply {
                instanceFollowRedirects = false
                connectTimeout = 12_000
                readTimeout = 30_000
                setRequestProperty("User-Agent", "Geumnang/${BuildConfig.VERSION_NAME}")
            }
            val code = conn.responseCode
            if (code in 300..399) {
                val next = conn.getHeaderField("Location")
                conn.disconnect()
                if (next.isNullOrBlank()) throw IOException("Redirect without Location")
                currentUrl = next
            } else {
                return conn
            }
        }
        throw IOException("Too many redirects")
    }

    private fun isFileValid(file: File, expectedSize: Long, expectedSha256: String?): Boolean {
        if (expectedSize > 0L && file.length() != expectedSize) return false
        if (expectedSha256.isNullOrBlank()) return true
        val digest = MessageDigest.getInstance("SHA-256")
        file.inputStream().use { input ->
            val buf = ByteArray(16 * 1024)
            var read = input.read(buf)
            while (read != -1) {
                digest.update(buf, 0, read)
                read = input.read(buf)
            }
        }
        val actual = digest.digest().joinToString("") { "%02x".format(it) }
        return actual.equals(expectedSha256, ignoreCase = true)
    }

    private fun extractSha256(assetDigest: String?, releaseBody: String, apkName: String): String? {
        if (!assetDigest.isNullOrBlank()) {
            val cleaned = assetDigest.trim().removePrefix("sha256:").trim()
            if (cleaned.matches(Regex("[0-9a-fA-F]{64}"))) return cleaned.lowercase()
        }
        // Optional fallback: match "<64-hex>  <apkName>" or "SHA-256: <64-hex>" in release notes
        val escapedName = Regex.escape(apkName)
        val byName = Regex("([0-9a-fA-F]{64})\\s+\\*?$escapedName").find(releaseBody)?.groupValues?.get(1)
        if (byName != null) return byName.lowercase()

        val labeled = Regex("SHA-?256[:\\s]+([0-9a-fA-F]{64})", RegexOption.IGNORE_CASE)
            .find(releaseBody)?.groupValues?.get(1)
        return labeled?.lowercase()
    }
}
