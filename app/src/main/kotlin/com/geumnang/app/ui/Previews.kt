package com.geumnang.app.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.geumnang.app.data.CuratedWisdom
import com.geumnang.app.data.OpenedRecord
import com.geumnang.app.data.PersonalPouch
import com.geumnang.app.ui.screens.ArchiveScreen
import com.geumnang.app.ui.screens.CreatePouchScreen
import com.geumnang.app.ui.screens.HomeScreen
import com.geumnang.app.ui.screens.PouchOpenScreen
import com.geumnang.app.ui.theme.GeumnangTheme
import com.geumnang.app.ui.theme.SilkDye
import com.geumnang.app.ui.theme.ThemePreference

private val SamplePersonalPouches = listOf(
    PersonalPouch(
        id = "p1",
        triggerLabel = "화나서 충동적으로 답장하고 싶을 때",
        headline = "지금 보내는 말은 십 분 뒤의 내가 제일 후회한다.\n메모장에만 적어두고 휴대폰을 엎어놓자.",
        actionStep = "찬물 한 잔 마시고 30분 뒤에 다시 읽어보기",
        dyeName = SilkDye.INDIGO.name,
        createdAtMillis = 1_766_000_000_000L,
        isSealed = true,
    ),
)

private val SampleRecord = OpenedRecord(
    id = "r1",
    slipId = "crisis_1",
    isPersonal = false,
    situationLabel = "일이 완전히 꼬였을 때",
    headline = "불이 난 집에서 가구를 정리하지 않는다.\n먼저 몸부터 밖으로 빼라.",
    perspective = "위기가 닥쳤을 때 사람을 무너뜨리는 건 사건 자체보다 '지금 당장 모든 걸 원상 복구해야 한다'는 조급함입니다. 손실을 0으로 만들려다 더 큰 것을 태우지 말고, 지금 가장 먼저 지켜야 할 것 하나만 챙기세요.",
    actionStep = "지금 벌어진 일에서 '오늘 안에 반드시 막아야 할 것' 단 한 가지만 종이나 메모장에 적고, 나머지는 내일 칸으로 미루세요.",
    source = "손자병법 · 군쟁편의 뜻에서",
    dyeName = SilkDye.INDIGO.name,
    openedAtMillis = 1_766_400_000_000L,
    memo = "우선 당장 급한 메일 한 통만 보내고 숨을 고르자.",
    isBookmarked = true,
)

@Preview(name = "Home Day", showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun HomeDayPreview() {
    GeumnangTheme(preference = ThemePreference.DAY) {
        HomeScreen(
            situationPouches = CuratedWisdom.pouches,
            personalPouches = SamplePersonalPouches,
            availableUpdate = null,
            onOpenSituation = {},
            onOpenPersonal = {},
            onCreatePersonal = {},
            onOpenUpdate = {},
            onToggleTheme = {},
        )
    }
}

@Preview(name = "Home Night", showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun HomeNightPreview() {
    GeumnangTheme(preference = ThemePreference.NIGHT) {
        HomeScreen(
            situationPouches = CuratedWisdom.pouches,
            personalPouches = SamplePersonalPouches,
            availableUpdate = null,
            onOpenSituation = {},
            onOpenPersonal = {},
            onCreatePersonal = {},
            onOpenUpdate = {},
            onToggleTheme = {},
        )
    }
}

@Preview(name = "Unseal Ritual", showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun UnsealRitualPreview() {
    val pouch = CuratedWisdom.pouches.first()
    GeumnangTheme(preference = ThemePreference.DAY) {
        PouchOpenScreen(
            pouchLabel = pouch.label,
            pouchHint = pouch.hint,
            sealChar = pouch.sealChar,
            dye = pouch.dye,
            isPersonal = false,
            activeRecord = null,
            onUnsealComplete = {},
            onDrawAnother = {},
            onToggleBookmark = {},
            onSaveMemo = { _, _ -> },
            onShare = {},
            onResealPersonal = null,
            onEditPersonal = null,
            onClose = {},
        )
    }
}

@Preview(name = "Unfolded Slip", showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun UnfoldedSlipPreview() {
    val pouch = CuratedWisdom.pouches.first()
    GeumnangTheme(preference = ThemePreference.DAY) {
        PouchOpenScreen(
            pouchLabel = pouch.label,
            pouchHint = pouch.hint,
            sealChar = pouch.sealChar,
            dye = pouch.dye,
            isPersonal = false,
            activeRecord = SampleRecord,
            onUnsealComplete = {},
            onDrawAnother = {},
            onToggleBookmark = {},
            onSaveMemo = { _, _ -> },
            onShare = {},
            onResealPersonal = null,
            onEditPersonal = null,
            onClose = {},
        )
    }
}

@Preview(name = "Archive Timeline", showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun ArchivePreview() {
    GeumnangTheme(preference = ThemePreference.DAY) {
        ArchiveScreen(
            records = listOf(SampleRecord),
            activeFilter = ArchiveFilter.ALL,
            onSelectFilter = {},
            onOpenRecord = {},
        )
    }
}

@Preview(name = "Create Pouch", showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun CreatePouchPreview() {
    GeumnangTheme(preference = ThemePreference.DAY) {
        CreatePouchScreen(
            editingPouch = null,
            onSave = { _, _, _, _ -> },
            onDelete = null,
            onClose = {},
        )
    }
}
