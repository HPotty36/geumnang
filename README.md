<div align="center">

<picture>
  <source media="(prefers-color-scheme: dark)" srcset=".github/assets/banner-ko-dark.png">
  <source media="(prefers-color-scheme: light)" srcset=".github/assets/banner-ko-light.png">
  <img alt="금낭 — 인생이 힘들 때 매듭을 풀어 꺼내보는 꾀주머니" src=".github/assets/banner-ko-light.png" width="100%">
</picture>

<br>

**인생이 흔들리거나 막막한 순간, 상황에 맞는 주머니의 매듭을 풀어 꺼내보는 안드로이드 꾀주머니 앱**<br>
삼국지 제갈량의 금낭묘계(錦囊妙計)처럼, 상황별 비책 30선과 미래의 나에게 미리 봉인해 두는 개인 꾀주머니를 담았습니다.

[![Android](https://img.shields.io/badge/Android-8.0%2B-2B3E34?style=flat-square&logo=android&logoColor=white)](#설치)
[![Kotlin](https://img.shields.io/badge/Kotlin-Jetpack%20Compose-233443?style=flat-square&logo=kotlin&logoColor=white)](#직접-빌드하기)
[![비책](https://img.shields.io/badge/tactics-30%20slips%20%C2%B7%205%20pouches-A42B24?style=flat-square)](#상황별-꾀주머니)
[![오프라인](https://img.shields.io/badge/storage-offline%20local-6B4F34?style=flat-square)](#서랍-기록)
[![서체](https://img.shields.io/badge/type-Gowun%20Batang%20%C2%B7%20Pretendard-282725?style=flat-square)](DESIGN.md)

[설치](#설치) · [기능](#기능) · [디자인](DESIGN.md) · [직접 빌드하기](#직접-빌드하기) · [English](README.en.md)

</div>

<br>

![주머니 · 매듭 풀기 · 비책지 · 서랍 화면](.github/assets/gallery-ko.png)

![같은 화면을 밤 먹지(다크) 모드로: 주머니 · 매듭 풀기 · 비책지 · 새 꾀 묶기](.github/assets/gallery-dark-ko.png)

## 설치

Android 8.0 (API 26) 이상에서 동작합니다. 서버나 로그인 없이 기기 안에서만 작동합니다.

```bash
git clone https://github.com/HPotty36/geumnang.git
cd geumnang
./gradlew :app:assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

APK는 `app/build/outputs/apk/debug/app-debug.apk`에 생성됩니다.

## 기능

### 상황별 꾀주머니
오늘의 운세처럼 무작위로 문장을 던지지 않고, 지금 겪고 있는 위기에 맞는 주머니를 직접 고릅니다. 다섯 가지 천연 염색 비단 주머니에 총 30개의 비책이 들어 있으며, 같은 주머니를 여러 번 열어도 읽지 않은 비책부터 중복 없이 꺼내 줍니다.

| 주머니 | 비단 빛깔 | 낙관 | 다루는 순간 |
|---|---|---|---|
| **일이 완전히 꼬였을 때** | 쪽빛 `#233443` | 急 | 수습 · 실수 · 감당 안 되는 위기 |
| **누군가에게 크게 치였을 때** | 송엽 `#2B3E34` | 和 | 억울함 · 갈등 · 말로 받은 상처 |
| **선택 앞에서 발이 안 떨어질 때** | 황토 `#6B4F34` | 決 | 갈림길 · 후회 두려움 · 결정 장애 |
| **스스로가 한심하게 느껴질 때** | 자단 `#4D2B33` | 靜 | 자책 · 비교 · 번아웃 · 무기력 |
| **잠이 오지 않는 새벽에** | 먹빛 `#282725` | 夜 | 불안 · 후회 · 외로움 · 끝없는 생각 |

### 매듭 풀기 개봉 의식
주머니를 고르면 전체 화면에 봉인된 비단 주머니가 놓입니다. 주머니를 길게 누르거나 아래로 당기면 단계별 햅틱 진동과 함께 끈 매듭이 양옆으로 풀리고, 주머니 입구에서 한지 비책지가 서서히 올라옵니다. 한 번의 터치로 열고 싶을 때는 아래 **바로 열어보기**를 누르면 됩니다.

### 비책지와 지금 바로 할 한 수
펼쳐진 비책지는 막연한 위로 대신 네 가지로 구성됩니다.

- **핵심 비책** — 손자병법·삼국지연의·채근담·명상록·세네카·생활의 지혜에서 길어 올린 짧은 한 마디
- **풀이** — 그 순간 시야를 좁히는 원인을 차분히 짚어 주는 짧은 설명과 출처 표기
- **지금 바로 할 한 수** — 1~5분 안에 바로 실행하고 체크할 수 있는 구체적 행동 하나
- **이 순간의 짧은 메모** — 적어 두는 즉시 서랍에 함께 보관되며, 간직(북마크)·텍스트 공유도 바로 할 수 있습니다

### 내가 미리 묶어두는 주머니
제갈량이 위기가 닥치기 전에 미리 비단 주머니를 써 두었듯, 평온한 날 미래의 나에게 건넬 꾀를 직접 작성해 봉인합니다.

- 바깥 띠지에는 **"언제 열어볼 주머니인가요?"**(예: *화나서 충동적으로 답장하고 싶을 때*)만 보이고, 본문은 매듭을 풀기 전까지 가려져 있습니다.
- 5가지 비단 빛깔을 실시간 미리보기로 고를 수 있고, 개봉한 뒤에는 **다시 봉인하기**로 다음 위기를 위해 다시 묶어 둘 수 있습니다.

### 서랍 기록
개봉한 모든 비책과 그때 남긴 메모가 날짜 축을 따라 차곡차곡 쌓입니다. **전체 · 간직한 꾀 · 내가 묶은 꾀**로 걸러 볼 수 있고, 모든 데이터는 앱 내부 로컬 JSON(`geumnang_state_v1.json`)에만 저장됩니다.

### 낮 한지 / 밤 먹지
오른쪽 위 달·해 아이콘으로 언제든 테마를 전환합니다. 새벽에 침대에서 열어도 눈부시지 않도록 순백 대신 미색 한지(`#F4F2EC`), 순흑 대신 먹지(`#141413`)를 씁니다. 자세한 색·서체 규칙은 [DESIGN.md](DESIGN.md)에 정리해 두었습니다.

## 직접 빌드하기

Android Studio(JDK 17 이상)와 Android SDK가 필요합니다.

```bash
git clone https://github.com/HPotty36/geumnang.git
cd geumnang
./gradlew :app:assembleDebug
```

<details>
<summary><b>프로젝트 구조</b></summary>

<br>

```
app/src/main/
  kotlin/com/geumnang/app/
    MainActivity.kt                Edge-to-edge 진입점
    data/
      Models.kt                    SituationPouch, StrategySlip, PersonalPouch, OpenedRecord
      CuratedWisdom.kt             5개 상황 주머니 · 30개 비책과 1분 실천 행동
      GeumnangRepository.kt        로컬 JSON 영속화 · 중복 없는 비책 추출
    ui/
      GeumnangApp.kt               2탭 셸(주머니·서랍), 오버레이 전환, 공유 인텐트
      GeumnangViewModel.kt         단방향 UI 상태 관리
      Previews.kt                  낮·밤 Compose Preview 모음
      components/
        SilkPouchArtwork.kt        Canvas 비단 주머니, 매듭 풀기 애니메이션, 낙관 스탬프
        GeumnangIcons.kt           1.6dp 단일 굵기 커스텀 벡터 아이콘 세트
      screens/
        HomeScreen.kt              상황별 주머니 및 내가 묶어둔 주머니 목록
        PouchOpenScreen.kt         매듭 풀기 의식 + 이중 헤어라인 비책지 뷰
        CreatePouchScreen.kt       개인 봉인 주머니 작성·편집기 (실시간 미리보기)
        ArchiveScreen.kt           날짜순 서랍 타임라인 및 상세 뷰
      theme/
        Color.kt                   낮 한지 / 밤 먹지 팔레트 + 5가지 천연 염색 비단 색
        Type.kt                    고운바탕 · 프리텐다드 서체 및 한국어 어절 줄바꿈
        Theme.kt                   시스템·낮·밤 테마 및 상태바 아이콘 제어
  res/
    font/                          Gowun Batang (Regular/Bold), Pretendard (4 weights)
    drawable/                      적응형 비단 주머니 런처 아이콘
tools/
  readme_banner.html               README 배너 생성기 (?lang=ko|en&theme=light|dark)
  readme_gallery.html              4단 화면 갤러리 생성기 (?lang=ko|en&theme=light|dark)
DESIGN.md                          색·서체·레이아웃 디자인 규칙
```

</details>

## 만든 배경

삼국지연의에서 제갈량이 오나라로 떠나는 조운에게 비단 주머니 셋을 건네며 *"위급한 순간마다 순서대로 열어보라"*고 한 장면에서 출발했습니다. 흔한 명언 앱처럼 매일 알림을 보내는 대신, 정말 힘들고 머리가 하얘질 때 직접 꺼내 매듭을 풀고 지금 당장 할 한 가지를 찾을 수 있는 조용한 도구를 만들고 싶었습니다.

## 고지

개인 프로젝트입니다. 네트워크 통신이나 외부 추적 없이 기기 내부에만 기록을 저장합니다.
번들 서체는 [고운바탕 (OFL)](https://github.com/google/fonts/tree/main/ofl/gowunbatang)과 [프리텐다드 (OFL)](https://github.com/orioncactus/pretendard)을 사용합니다.
