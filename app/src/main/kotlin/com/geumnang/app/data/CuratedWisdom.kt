package com.geumnang.app.data

import com.geumnang.app.ui.theme.SilkDye

/**
 * Curated situational pouches & strategy slips.
 * Written in calm, grounded, idiomatic Korean — practical tactics rather than hollow platitudes.
 */
object CuratedWisdom {

    val pouches: List<SituationPouch> = listOf(
        SituationPouch(
            id = "crisis",
            label = "일이 완전히 꼬였을 때",
            hint = "수습 · 실수 · 감당 안 되는 위기",
            sealChar = "急",
            dye = SilkDye.INDIGO,
            slips = listOf(
                StrategySlip(
                    id = "crisis_1",
                    situationId = "crisis",
                    headline = "불이 난 집에서 가구를 정리하지 않는다.\n먼저 몸부터 밖으로 빼라.",
                    perspective = "위기가 닥쳤을 때 사람을 무너뜨리는 건 사건 자체보다 '지금 당장 모든 걸 원상 복구해야 한다'는 조급함입니다. 손실을 0으로 만들려다 더 큰 것을 태우지 말고, 지금 가장 먼저 지켜야 할 것 하나만 챙기세요.",
                    actionStep = "지금 벌어진 일에서 '오늘 안에 반드시 막아야 할 것' 단 한 가지만 종이나 메모장에 적고, 나머지는 내일 칸으로 미루세요.",
                    source = "손자병법 · 군쟁편의 뜻에서",
                ),
                StrategySlip(
                    id = "crisis_2",
                    situationId = "crisis",
                    headline = "성문이 열려 있을수록\n지휘관은 천천히 거문고를 탄다.",
                    perspective = "제갈량이 사마의의 대군 앞에서 성문을 열어젖힌 건 대담해서가 아니라, 당황하는 기색이 패배를 앞당긴다는 걸 알았기 때문입니다. 호흡이 가빠진 상태에서 내린 수습책은 대개 두 번째 사고를 부릅니다.",
                    actionStep = "자리에서 일어나 차가운 물 한 잔을 천천히 마시는 3분 동안만 아무 결정도, 아무 연락도 하지 마세요.",
                    source = "삼국지연의 · 공성계에서",
                ),
                StrategySlip(
                    id = "crisis_3",
                    situationId = "crisis",
                    headline = "벌어진 사실과 머릿속 재앙을\n한 줄의 선으로 갈라놓아라.",
                    perspective = "실수가 생기면 뇌는 곧바로 1년 뒤의 파국까지 앞당겨 상상합니다. 지금 진짜로 일어난 손해는 대개 생각보다 좁고 구체적입니다. 상상을 떼어내야 비로소 손댈 수 있는 크기가 됩니다.",
                    actionStep = "메모에 왼쪽은 '이미 일어난 사실', 오른쪽은 '내 걱정'으로 나누어 각각 두 줄씩만 적어보세요.",
                    source = "세네카 · 루킬리우스에게 보내는 편지에서",
                ),
                StrategySlip(
                    id = "crisis_4",
                    situationId = "crisis",
                    headline = "숨길수록 빚은 이자를 부르고,\n먼저 꺼내 보이면 주도권이 돌아온다.",
                    perspective = "문제를 혼자 덮어두려 할수록 선택지는 줄어들고 마음의 압박만 커집니다. 사실을 짧고 담백하게 먼저 알리는 쪽이 사과할 시간도, 대안을 제안할 주도권도 쥐게 됩니다.",
                    actionStep = "핑계나 긴 해명 없이 '현재 상황 — 내가 할 조치 — 필요한 도움' 세 문장으로 알릴 초안을 써보세요.",
                    source = "실전의 원칙",
                ),
                StrategySlip(
                    id = "crisis_5",
                    situationId = "crisis",
                    headline = "이길 수 없는 싸움에서 잘 지는 것도\n훌륭한 병법이다.",
                    perspective = "모든 판을 뒤집을 수는 없습니다. 이미 넘어간 판을 붙잡고 밤을 새우기보다, 어디서 손절하고 다음 판으로 넘어갈지 정하는 편이 훨씬 큰 사람을 살립니다.",
                    actionStep = "'이 일이 6개월 뒤에도 내 삶을 흔들까?' 스스로에게 묻고, 지금 당장 포기해도 되는 자존심 하나를 내려놓으세요.",
                    source = "삼국지 · 퇴각의 지혜에서",
                ),
                StrategySlip(
                    id = "crisis_6",
                    situationId = "crisis",
                    headline = "큰 산은 통째로 옮기지 못해도\n앞에 놓인 돌 하나는 치울 수 있다.",
                    perspective = "일이 감당 안 될 때는 전체 지도를 자꾸 펼쳐 보기 때문입니다. 지금 필요한 건 완벽한 마스터플랜이 아니라, 10분 안에 끝낼 수 있는 가장 작은 물리적 행동 하나입니다.",
                    actionStep = "지금 이 문제를 풀기 위해 5분 안에 할 수 있는 가장 하찮고 작은 일(메일 한 통, 파일 열기, 전화 한 번) 하나만 바로 시작하세요.",
                    source = "채근담의 뜻에서",
                ),
            ),
        ),
        SituationPouch(
            id = "relation",
            label = "누군가에게 크게 치였을 때",
            hint = "억울함 · 갈등 · 말로 받은 상처",
            sealChar = "和",
            dye = SilkDye.PINE,
            slips = listOf(
                StrategySlip(
                    id = "relation_1",
                    situationId = "relation",
                    headline = "혀끝까지 올라온 반박은\n세 시간 뒤에 꺼내도 늦지 않는다.",
                    perspective = "억울할 때 바로 쏘아붙인 말은 상대를 설득하지 못하고 오히려 내 약점만 드러냅니다. 감정이 식은 뒤에 건넨 짧은 한 문장이, 흥분해서 쏟아낸 열 문장보다 훨씬 무겁습니다.",
                    actionStep = "지금 보내고 싶은 답장을 메모장에만 끝까지 써두고, 전송은 딱 두 시간 뒤로 미루세요.",
                    source = "명심보감 · 언어편의 뜻에서",
                ),
                StrategySlip(
                    id = "relation_2",
                    situationId = "relation",
                    headline = "상대가 던진 화살을 주워\n스스로 가슴에 두 번 꽂지 마라.",
                    perspective = "그 사람의 무례한 말은 딱 한 번 날아왔을 뿐인데, 집에 돌아와 밤새 되뇌며 열 번 스무 번 더 상처를 내는 건 나 자신입니다. 남의 거친 태도를 내 안방까지 초대할 이유는 없습니다.",
                    actionStep = "방금 머릿속에서 되감기하던 그 사람의 말을 멈추고, 지금 내 눈앞에 있는 물건 다섯 가지를 속으로 이름 불러보세요.",
                    source = "초기 불교 · 두 번째 화살의 비유에서",
                ),
                StrategySlip(
                    id = "relation_3",
                    situationId = "relation",
                    headline = "모든 사람에게 좋은 사람으로 남으려 하면\n가장 먼저 나 자신이 버려진다.",
                    perspective = "관계를 지키려다 선을 넘긴 요구까지 받아들이면, 결국 상대도 원망하고 나도 미워하게 됩니다. 단호하지만 예의 있는 거절이 어설픈 친절보다 관계를 오래 지킵니다.",
                    actionStep = "길게 사과하지 말고 '이번에는 어렵습니다'라는 담백한 한 문장을 마음속으로 세 번 소리 내어 읽어보세요.",
                    source = "인간관계의 경계",
                ),
                StrategySlip(
                    id = "relation_4",
                    situationId = "relation",
                    headline = "상대의 무례함은 내 가치의 성적표가 아니라\n그 사람 그릇의 크기다.",
                    perspective = "날 선 말에 유독 오래 흔들리는 건 '내가 정말 모자라서 그런가' 하고 속으로 동의해 버리기 때문입니다. 상대의 서툰 화풀이를 내 정체성으로 번역하지 마세요.",
                    actionStep = "그 사람의 말 뒤에 '— 그건 그 사람의 지금 여유가 부족해서 나온 말이다'라고 속으로 덧붙여 보세요.",
                    source = "마르쿠스 아우렐리우스 · 명상록에서",
                ),
                StrategySlip(
                    id = "relation_5",
                    situationId = "relation",
                    headline = "이길 필요 없는 말싸움에서는\n자리를 뜨는 쪽이 이긴 것이다.",
                    perspective = "이미 들을 마음이 닫힌 사람에게 진심을 증명하려는 건 밑 빠진 독에 물을 붓는 일입니다. 설득이 통하지 않는다는 걸 알아차렸다면, 에너지를 회수하는 게 가장 영리한 수입니다.",
                    actionStep = "대화창을 닫고 알림을 잠시 끈 뒤, 지금 내 기분을 환기할 물리적 공간(다른 방, 복도, 밖)으로 5분만 이동하세요.",
                    source = "손자병법 · 피실격허의 뜻에서",
                ),
                StrategySlip(
                    id = "relation_6",
                    situationId = "relation",
                    headline = "미움이 커질수록 상대가 내 하루의\n가장 비싼 자리를 차지한다.",
                    perspective = "미워하는 사람을 머릿속에 세워두는 동안 정작 내 편인 사람들과 내 시간은 뒷전으로 밀립니다. 용서가 안 된다면 굳이 용서하려 애쓰지 말고, 그저 내 시간표에서 그 사람을 빼세요.",
                    actionStep = "오늘 남은 시간 동안 나를 편하게 해주는 사람 한 명에게 안부 메시지를 짧게 보내거나, 오직 나만 즐거운 일 하나를 예약하세요.",
                    source = "채근담의 뜻에서",
                ),
            ),
        ),
        SituationPouch(
            id = "decision",
            label = "선택 앞에서 발이 안 떨어질 때",
            hint = "갈림길 · 후회 두려움 · 결정 장애",
            sealChar = "決",
            dye = SilkDye.OCHRE,
            slips = listOf(
                StrategySlip(
                    id = "decision_1",
                    situationId = "decision",
                    headline = "완벽한 확신을 기다리는 것은\n결국 '아무것도 고르지 않음'을 고르는 일이다.",
                    perspective = "어느 쪽을 골라도 100% 안전한 길은 처음부터 존재하지 않습니다. 70% 정도의 확신만 모여도 움직여야 길이 열리고, 가면서 고치는 편이 제자리에 서서 재는 것보다 늘 빠릅니다.",
                    actionStep = "두 선택지 중 '되돌릴 수 있는 쪽'인지 '되돌릴 수 없는 쪽'인지 먼저 가려보세요. 되돌릴 수 있다면 오늘 안에 바로 정해도 됩니다.",
                    source = "결단의 원칙",
                ),
                StrategySlip(
                    id = "decision_2",
                    situationId = "decision",
                    headline = "무엇을 얻을지보다\n어떤 불편을 기꺼이 감당할지로 골라라.",
                    perspective = "장점만 비교하면 모든 선택지가 그럴듯해 보여 결정이 안 납니다. 대신 '이 선택을 했을 때 따라오는 최악의 단점'을 놓고, 내가 감당할 수 있는 쪽을 고르면 답이 선명해집니다.",
                    actionStep = "고민 중인 선택지마다 '이걸 고르면 겪을 귀찮은 일'을 한 줄씩 적고, 그중 덜 싫은 쪽에 표시해 보세요.",
                    source = "실전 판단의 지혜",
                ),
                StrategySlip(
                    id = "decision_3",
                    situationId = "decision",
                    headline = "친한 친구가 똑같은 고민을 들고 왔다면\n너는 이미 답을 알고 있다.",
                    perspective = "내 일이 되면 두려움과 체면이 시야를 가려 쉬운 문제도 꼬여 보입니다. 한 걸음만 떨어져 제삼자의 눈으로 바라보면, 머릿속에 이미 기울어진 답이 보입니다.",
                    actionStep = "가장 아끼는 후배나 친구가 지금 나와 똑같은 상황이라면 뭐라고 조언해 줄지 한 문장으로 적어보세요.",
                    source = "인지적 거리두기",
                ),
                StrategySlip(
                    id = "decision_4",
                    situationId = "decision",
                    headline = "선택 자체가 정답을 만드는 게 아니라,\n고른 뒤의 걸음이 그 길을 정답으로 만든다.",
                    perspective = "A를 고르든 B를 고르든 가지 않은 길은 언제나 아름다워 보입니다. 제갈량도 완벽한 판을 받은 적이 없었습니다. 손에 쥔 패를 어떻게 쓰느냐가 승부를 갈랐을 뿐입니다.",
                    actionStep = "동전을 던져보세요. 공중에 떴을 때 속으로 '이쪽이 나왔으면 좋겠다'고 바란 쪽이 지금 내 진짜 마음입니다.",
                    source = "삼국지의 교훈에서",
                ),
                StrategySlip(
                    id = "decision_5",
                    situationId = "decision",
                    headline = "남의 박수를 받으려고 고른 길은\n지칠 때 아무도 대신 걸어주지 않는다.",
                    perspective = "주변의 시선과 기대 때문에 망설이고 있다면 잠시 소음을 꺼야 합니다. 결국 매일 아침 그 선택의 결과 속에서 살아갈 사람은 조언해 준 사람들이 아니라 나 자신입니다.",
                    actionStep = "아무에게도 말하지 않아도 되고, 아무도 평가하지 않는다면 어느 쪽을 고를지 10초만 솔직하게 떠올려 보세요.",
                    source = "쇼펜하우어 · 소품과 부록의 뜻에서",
                ),
                StrategySlip(
                    id = "decision_6",
                    situationId = "decision",
                    headline = "결정이 너무 크면\n일주일짜리 작은 실험으로 쪼개라.",
                    perspective = "인생 전체를 걸고 결정하려니 발이 떨어지지 않습니다. 거창한 결심 대신 '딱 일주일만 이렇게 해보고 다시 판단한다'고 기한을 줄이면 두려움이 절반 이하로 작아집니다.",
                    actionStep = "이 선택을 본격적으로 하기 전에, 이번 주 안에 가볍게 시험해 볼 수 있는 작은 첫걸음 하나만 정하세요.",
                    source = "실행의 지혜",
                ),
            ),
        ),
        SituationPouch(
            id = "selfdoubt",
            label = "스스로가 한심하게 느껴질 때",
            hint = "자책 · 비교 · 번아웃 · 무기력",
            sealChar = "靜",
            dye = SilkDye.PLUM,
            slips = listOf(
                StrategySlip(
                    id = "selfdoubt_1",
                    situationId = "selfdoubt",
                    headline = "남의 무대 위 하이라이트와\n나의 무대 뒤 민낯을 비교하지 마라.",
                    perspective = "남들은 잘 풀린 결과만 보여주고, 나는 내 안의 흔들림과 실수까지 빠짐없이 들여다봅니다. 애초에 공정할 수 없는 저울 위에 자신을 올려놓고 채찍질하지 마세요.",
                    actionStep = "지금 보고 있던 SNS나 비교가 올라오는 화면을 바로 닫고, 휴대폰을 30분만 손 닿지 않는 곳에 엎어두세요.",
                    source = "일상의 자중",
                ),
                StrategySlip(
                    id = "selfdoubt_2",
                    situationId = "selfdoubt",
                    headline = "지쳐서 멈춘 것은 나태함이 아니라\n엔진이 타지 않게 막아준 안전장치다.",
                    perspective = "아무것도 하기 싫고 무기력할 때 '나는 왜 이 모양일까' 하고 몰아붙이면 회복만 더뎌집니다. 밭도 한 해 묵혀야 다음 해 곡식이 자랍니다. 지금은 게으른 게 아니라 바닥난 것입니다.",
                    actionStep = "오늘 해야 할 일 목록에서 '반드시 오늘 안 해도 죽지 않는 일' 두 개를 과감히 지우고, 죄책감 없이 쉬세요.",
                    source = "채근담 · 휴식의 지혜에서",
                ),
                StrategySlip(
                    id = "selfdoubt_3",
                    situationId = "selfdoubt",
                    headline = "채찍으로 자신을 때려서 멀리 간 사람은 없다.\n말을 아껴야 천 리를 간다.",
                    perspective = "스스로에게 가장 모진 말을 퍼부으면서 '이래야 정신 차리지'라고 믿는 습관은 의욕만 꺾어놓습니다. 어제 실수한 나를 구박할 시간에, 오늘 조금 덜 힘들게 도울 방법을 찾는 편이 낫습니다.",
                    actionStep = "방금 스스로에게 속으로 던진 비난을, 지친 친구에게 건넬 말투로 한 번만 부드럽게 바꿔 말해보세요.",
                    source = "자기 자비의 원칙",
                ),
                StrategySlip(
                    id = "selfdoubt_4",
                    situationId = "selfdoubt",
                    headline = "오늘 망친 한 장면이\n내 인생 전체의 결말은 아니다.",
                    perspective = "유비도 마흔이 넘도록 자기 땅 한 평 없이 떠돌았습니다. 지금의 막막한 구간은 책 전체가 아니라 그저 조금 길고 지루한 한 챕터일 뿐입니다. 책장을 덮을 때가 아닙니다.",
                    actionStep = "3년 전 이맘때 나를 괴롭혔던 걱정 하나를 떠올려 보세요. 지금은 얼마나 희미해졌는지 가만히 확인해 보세요.",
                    source = "삼국지 · 대기만성의 교훈에서",
                ),
                StrategySlip(
                    id = "selfdoubt_5",
                    situationId = "selfdoubt",
                    headline = "기분이 바닥일 때는\n인생을 평가하지 말고 몸부터 돌보아라.",
                    perspective = "수면 부족, 공복, 피로가 겹치면 뇌는 객관적인 현실마저 절망적으로 해석합니다. 지금 밀려오는 자기혐오의 절반은 내 인격의 문제가 아니라 단순한 체력 고갈일 가능성이 큽니다.",
                    actionStep = "거창한 반성은 내일로 미루고, 지금 따뜻한 물로 세수하거나 배를 채우거나 20분만 눈을 감으세요.",
                    source = "몸과 마음의 원칙",
                ),
                StrategySlip(
                    id = "selfdoubt_6",
                    situationId = "selfdoubt",
                    headline = "아직 도착하지 못했을 뿐,\n어제보다 한 뼘은 분명히 건너왔다.",
                    perspective = "남은 거리만 쳐다보면 늘 제자리걸음 같습니다. 가끔은 뒤를 돌아 내가 이미 통과해 온 날들을 봐야 합니다. 여기까지 버텨 온 사실 자체가 이미 만만치 않은 실력입니다.",
                    actionStep = "최근 한 달 동안 내가 어떻게든 해낸 아주 작은 일(출근, 약속 지키기, 밥 챙겨 먹기 등) 세 가지를 손가락으로 꼽아보세요.",
                    source = "기록의 힘",
                ),
            ),
        ),
        SituationPouch(
            id = "night",
            label = "잠이 오지 않는 새벽에",
            hint = "불안 · 후회 · 외로움 · 끝없는 생각",
            sealChar = "夜",
            dye = SilkDye.CHARCOAL,
            slips = listOf(
                StrategySlip(
                    id = "night_1",
                    situationId = "night",
                    headline = "새벽 두 시에 내린 결론은\n단 하나도 믿지 마라.",
                    perspective = "밤에는 이성을 담당하는 전두엽이 먼저 잠들고, 불안만 깨어 목소리를 키웁니다. 지금 머릿속을 맴도는 비관적인 생각들은 진실이 아니라, 졸린 뇌가 띄워 올린 그림자일 뿐입니다.",
                    actionStep = "'이 생각은 내일 오전 10시에 다시 본다'고 속으로 선언하고, 지금 머릿속 회의에 정회를 내리세요.",
                    source = "밤의 수칙",
                ),
                StrategySlip(
                    id = "night_2",
                    situationId = "night",
                    headline = "지나간 어제는 고칠 수 없고,\n오지 않은 내일은 지금 당겨 쓸 수 없다.",
                    perspective = "침대에 누워 과거를 후회하고 미래를 걱정하느라 지금 이 이불 속의 안전함마저 놓치고 있습니다. 적어도 지금 이 순간, 당장 무너지는 건 아무것도 없습니다.",
                    actionStep = "이불의 무게와 베개가 머리를 받쳐주는 감각에 집중하며, 숨을 4초 들이마시고 6초에 걸쳐 천천히 내쉬는 호흡을 네 번만 반복하세요.",
                    source = "마르쿠스 아우렐리우스 · 명상록에서",
                ),
                StrategySlip(
                    id = "night_3",
                    situationId = "night",
                    headline = "머릿속에서 맴도는 고민은\n종이 위에 내려놓아야 비로소 잠잠해진다.",
                    perspective = "생각을 머릿속에만 굴리면 뇌는 '잊어버리면 안 되는 중요한 일'로 착각해 계속 경고음을 울립니다. 밖으로 꺼내 적어두면 뇌가 비로소 경계를 풀고 쉴 준비를 합니다.",
                    actionStep = "아래 메모 칸에 지금 머리를 붙잡고 있는 걱정 딱 두 줄만 쏟아내어 적어두고, 앱을 닫아두세요.",
                    source = "인지 정리의 지혜",
                ),
                StrategySlip(
                    id = "night_4",
                    situationId = "night",
                    headline = "잠이 안 온다고 애쓸수록\n잠은 더 멀리 달아난다.",
                    perspective = "'빨리 자야 내일 안 피곤한데'라는 조바심이 오히려 심박수를 올립니다. 꼭 잠들지 않아도 괜찮습니다. 어둠 속에서 눈을 감고 몸을 뉘어두는 것만으로도 절반 이상의 휴식은 이루어집니다.",
                    actionStep = "잠들어야 한다는 목표를 내려놓고, 그냥 '내 몸이 쉬는 시간'이라 여기며 어깨와 턱에 들어간 힘부터 툭 풀어보세요.",
                    source = "수면의 역설",
                ),
                StrategySlip(
                    id = "night_5",
                    situationId = "night",
                    headline = "아무리 깊은 밤도\n해가 뜨는 시간을 막은 적은 없다.",
                    perspective = "지금의 외로움과 막막함이 영원할 것처럼 느껴지지만, 감정은 언제나 파도처럼 밀려왔다 빠집니다. 오늘 밤을 완벽하게 견디려 애쓰지 않아도, 시간은 어쨌든 아침 쪽으로 흐릅니다.",
                    actionStep = "화면을 어둡게 줄이고, 내일 아침에 마실 따뜻한 차나 커피 한 잔을 떠올리며 눈을 감으세요.",
                    source = "새벽을 건너는 법",
                ),
                StrategySlip(
                    id = "night_6",
                    situationId = "night",
                    headline = "오늘 하루를 무사히 건너온 것만으로\n오늘의 몫은 이미 다했다.",
                    perspective = "더 잘했어야 했는데, 더 버텼어야 했는데 하는 아쉬움은 낮의 나에게 맡겨두세요. 오늘의 나는 이미 하루를 끝까지 살아냈습니다. 밤에는 채점표를 덮어둘 자격이 있습니다.",
                    actionStep = "가슴 위에 한 손을 얹고 '오늘도 고생했다, 이제 쉬자'라고 짧게 마음속으로 건네세요.",
                    source = "하루를 닫는 의식",
                ),
            ),
        ),
    )

    fun findPouch(id: String): SituationPouch? = pouches.firstOrNull { it.id == id }

    fun findSlip(slipId: String): Pair<SituationPouch, StrategySlip>? {
        for (pouch in pouches) {
            val slip = pouch.slips.firstOrNull { it.id == slipId }
            if (slip != null) return pouch to slip
        }
        return null
    }
}
