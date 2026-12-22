package com.geumnang.app.update

/**
 * Simple semantic version comparator supporting optional leading 'v' (e.g. "v1.2.0", "1.0").
 */
data class AppVersion(
    val major: Int,
    val minor: Int,
    val patch: Int,
    val preRelease: String? = null,
) : Comparable<AppVersion> {

    override fun compareTo(other: AppVersion): Int {
        if (major != other.major) return major.compareTo(other.major)
        if (minor != other.minor) return minor.compareTo(other.minor)
        if (patch != other.patch) return patch.compareTo(other.patch)
        return when {
            preRelease == null && other.preRelease == null -> 0
            preRelease == null -> 1 // release > pre-release
            other.preRelease == null -> -1
            else -> preRelease.compareTo(other.preRelease)
        }
    }

    override fun toString(): String = buildString {
        append("$major.$minor.$patch")
        if (!preRelease.isNullOrBlank()) append("-$preRelease")
    }

    companion object {
        fun parse(raw: String): AppVersion? {
            val cleaned = raw.trim().removePrefix("v").removePrefix("V")
            if (cleaned.isEmpty()) return null
            val parts = cleaned.split("-", limit = 2)
            val numbers = parts[0].split(".")
            val major = numbers.getOrNull(0)?.toIntOrNull() ?: return null
            val minor = numbers.getOrNull(1)?.toIntOrNull() ?: 0
            val patch = numbers.getOrNull(2)?.toIntOrNull() ?: 0
            val pre = parts.getOrNull(1)?.takeIf { it.isNotBlank() }
            return AppVersion(major, minor, patch, pre)
        }
    }
}
