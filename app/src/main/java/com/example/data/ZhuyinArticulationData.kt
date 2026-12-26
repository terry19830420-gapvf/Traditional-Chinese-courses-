package com.example.data

import androidx.compose.runtime.Immutable

/**
 * Normalized 0f..1f phonetic pose coordinates used to drive both the
 * front mouth-shape animation and the sagittal tongue/airflow cutaway.
 */
@Immutable
data class MouthPose(
    val lipOpen: Float,          // 0 = closed, 1 = wide open jaw
    val lipRound: Float,         // 0 = spread/smile, 0.5 = neutral, 1 = tight rounded O
    val lowerLipToTeeth: Float = 0f, // 1 = labiodental (ㄈ)
    val tongueTipX: Float,       // 0 = front behind teeth, 1 = pulled back
    val tongueTipY: Float,       // 0 = floor of mouth, 1 = pressed against palate/ridge
    val tongueBodyX: Float,      // 0 = front, 0.5 = central, 1 = back
    val tongueBodyY: Float,      // 0 = low, 1 = high against roof of mouth
    val tongueCurl: Float = 0f   // 0 = flat, 1 = curled retroflex (ㄓㄔㄕㄖㄦ)
)

@Immutable
data class ZhuyinArticulationProfile(
    val symbol: String,
    val groupLabelZh: String,
    val groupLabelVi: String,
    val airBadgeZh: String,
    val airBadgeVi: String,
    val cueVi: String,
    val voiced: Boolean,
    val nasal: Boolean,
    val aspirated: Boolean,
    val fricative: Boolean,
    val startPose: MouthPose,
    val endPose: MouthPose
)

/**
 * Phonetically grounded articulation profiles for all 37 Taiwan Bopomofo symbols.
 */
object ZhuyinArticulationData {

    private val neutralOpen = MouthPose(
        lipOpen = 0.42f, lipRound = 0.35f,
        tongueTipX = 0.16f, tongueTipY = 0.22f,
        tongueBodyX = 0.45f, tongueBodyY = 0.34f
    )
    private val midO = MouthPose(
        lipOpen = 0.48f, lipRound = 0.78f,
        tongueTipX = 0.28f, tongueTipY = 0.18f,
        tongueBodyX = 0.76f, tongueBodyY = 0.56f
    )
    private val midE = MouthPose(
        lipOpen = 0.46f, lipRound = 0.22f,
        tongueTipX = 0.24f, tongueTipY = 0.22f,
        tongueBodyX = 0.68f, tongueBodyY = 0.50f
    )
    private val highI = MouthPose(
        lipOpen = 0.18f, lipRound = 0.04f,
        tongueTipX = 0.14f, tongueTipY = 0.38f,
        tongueBodyX = 0.18f, tongueBodyY = 0.84f
    )
    private val highU = MouthPose(
        lipOpen = 0.20f, lipRound = 0.96f,
        tongueTipX = 0.34f, tongueTipY = 0.20f,
        tongueBodyX = 0.82f, tongueBodyY = 0.82f
    )
    private val highYu = MouthPose(
        lipOpen = 0.18f, lipRound = 0.94f,
        tongueTipX = 0.14f, tongueTipY = 0.38f,
        tongueBodyX = 0.20f, tongueBodyY = 0.86f
    )
    private val openA = MouthPose(
        lipOpen = 0.92f, lipRound = 0.32f,
        tongueTipX = 0.18f, tongueTipY = 0.10f,
        tongueBodyX = 0.52f, tongueBodyY = 0.14f
    )
    private val nasalFrontEnd = MouthPose(
        lipOpen = 0.22f, lipRound = 0.32f,
        tongueTipX = 0.12f, tongueTipY = 0.92f,
        tongueBodyX = 0.36f, tongueBodyY = 0.46f
    )
    private val nasalBackEnd = MouthPose(
        lipOpen = 0.28f, lipRound = 0.42f,
        tongueTipX = 0.32f, tongueTipY = 0.18f,
        tongueBodyX = 0.82f, tongueBodyY = 0.92f
    )

    val profiles: List<ZhuyinArticulationProfile> = listOf(
        // ==================== 21 INITIALS (聲母) ====================
        ZhuyinArticulationProfile(
            symbol = "ㄅ", groupLabelZh = "雙唇音", groupLabelVi = "Hai môi",
            airBadgeZh = "不送氣", airBadgeVi = "Không bật hơi",
            cueVi = "Khép kín hai môi rồi mở nhẹ tự nhiên, không bật hơi mạnh.",
            voiced = false, nasal = false, aspirated = false, fricative = false,
            startPose = MouthPose(0.0f, 0.46f, 0f, 0.20f, 0.20f, 0.55f, 0.38f),
            endPose = midO
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄆ", groupLabelZh = "雙唇音", groupLabelVi = "Hai môi",
            airBadgeZh = "送氣!", airBadgeVi = "Bật hơi mạnh",
            cueVi = "Khép chặt hai môi rồi đẩy luồng hơi mạnh bật thẳng ra ngoài.",
            voiced = false, nasal = false, aspirated = true, fricative = false,
            startPose = MouthPose(0.0f, 0.48f, 0f, 0.20f, 0.20f, 0.55f, 0.38f),
            endPose = midO
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄇ", groupLabelZh = "雙唇音", groupLabelVi = "Hai môi",
            airBadgeZh = "鼻音", airBadgeVi = "Âm mũi",
            cueVi = "Khép kín hai môi, hạ ngạc mềm để luồng hơi thoát qua khoang mũi.",
            voiced = true, nasal = true, aspirated = false, fricative = false,
            startPose = MouthPose(0.0f, 0.45f, 0f, 0.20f, 0.20f, 0.55f, 0.38f),
            endPose = midO.copy(lipOpen = 0.42f)
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄈ", groupLabelZh = "唇齒音", groupLabelVi = "Răng môi",
            airBadgeZh = "擦音", airBadgeVi = "Âm xát",
            cueVi = "Răng trên chạm nhẹ môi dưới, hơi xát liên tục qua khe hở nhỏ.",
            voiced = false, nasal = false, aspirated = false, fricative = true,
            startPose = MouthPose(0.10f, 0.32f, 1.0f, 0.24f, 0.18f, 0.62f, 0.44f),
            endPose = MouthPose(0.16f, 0.40f, 0.85f, 0.24f, 0.18f, 0.64f, 0.48f)
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄉ", groupLabelZh = "舌尖音", groupLabelVi = "Đầu lưỡi",
            airBadgeZh = "不送氣", airBadgeVi = "Không bật hơi",
            cueVi = "Đầu lưỡi chạm chắc lợi trên rồi bật nhẹ xuống, không đẩy hơi.",
            voiced = false, nasal = false, aspirated = false, fricative = false,
            startPose = MouthPose(0.24f, 0.28f, 0f, 0.10f, 0.94f, 0.38f, 0.48f),
            endPose = midE
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄊ", groupLabelZh = "舌尖音", groupLabelVi = "Đầu lưỡi",
            airBadgeZh = "送氣!", airBadgeVi = "Bật hơi mạnh",
            cueVi = "Đầu lưỡi chặn ở lợi trên rồi thả ra kèm luồng hơi bật mạnh.",
            voiced = false, nasal = false, aspirated = true, fricative = false,
            startPose = MouthPose(0.24f, 0.28f, 0f, 0.10f, 0.94f, 0.38f, 0.48f),
            endPose = midE
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄋ", groupLabelZh = "舌尖音", groupLabelVi = "Đầu lưỡi",
            airBadgeZh = "鼻音", airBadgeVi = "Âm mũi",
            cueVi = "Đầu lưỡi chạm lợi trên, dây thanh rung và hơi thoát qua mũi.",
            voiced = true, nasal = true, aspirated = false, fricative = false,
            startPose = MouthPose(0.22f, 0.28f, 0f, 0.10f, 0.94f, 0.38f, 0.46f),
            endPose = midE
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄌ", groupLabelZh = "舌尖音", groupLabelVi = "Đầu lưỡi",
            airBadgeZh = "邊音", airBadgeVi = "Âm bên",
            cueVi = "Đầu lưỡi chạm lợi trên nhưng hai bên lưỡi hạ thấp cho hơi đi qua.",
            voiced = true, nasal = false, aspirated = false, fricative = false,
            startPose = MouthPose(0.30f, 0.26f, 0f, 0.12f, 0.88f, 0.42f, 0.40f),
            endPose = midE
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄍ", groupLabelZh = "舌根音", groupLabelVi = "Cuống lưỡi",
            airBadgeZh = "不送氣", airBadgeVi = "Không bật hơi",
            cueVi = "Cuống lưỡi nâng lên chặn ngạc mềm rồi hạ nhẹ, không bật hơi.",
            voiced = false, nasal = false, aspirated = false, fricative = false,
            startPose = MouthPose(0.36f, 0.32f, 0f, 0.36f, 0.18f, 0.82f, 0.94f),
            endPose = midE
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄎ", groupLabelZh = "舌根音", groupLabelVi = "Cuống lưỡi",
            airBadgeZh = "送氣!", airBadgeVi = "Bật hơi mạnh",
            cueVi = "Cuống lưỡi chặn ngạc mềm rồi bật mạnh đẩy luồng hơi ra ngoài.",
            voiced = false, nasal = false, aspirated = true, fricative = false,
            startPose = MouthPose(0.38f, 0.34f, 0f, 0.36f, 0.18f, 0.82f, 0.94f),
            endPose = midE
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄏ", groupLabelZh = "舌根音", groupLabelVi = "Cuống lưỡi",
            airBadgeZh = "擦音", airBadgeVi = "Âm xát",
            cueVi = "Cuống lưỡi nâng gần ngạc mềm tạo khe hẹp, đẩy hơi xát nhẹ.",
            voiced = false, nasal = false, aspirated = false, fricative = true,
            startPose = MouthPose(0.42f, 0.32f, 0f, 0.34f, 0.18f, 0.80f, 0.78f),
            endPose = midE.copy(tongueBodyY = 0.70f)
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄐ", groupLabelZh = "舌面音", groupLabelVi = "Mặt lưỡi",
            airBadgeZh = "不送氣", airBadgeVi = "Không bật hơi",
            cueVi = "Khóe môi hơi kéo ngang, mặt lưỡi trước áp sát ngạc cứng, không bật hơi.",
            voiced = false, nasal = false, aspirated = false, fricative = false,
            startPose = MouthPose(0.14f, 0.05f, 0f, 0.14f, 0.36f, 0.22f, 0.92f),
            endPose = highI
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄑ", groupLabelZh = "舌面音", groupLabelVi = "Mặt lưỡi",
            airBadgeZh = "送氣!", airBadgeVi = "Bật hơi mạnh",
            cueVi = "Khóe môi dẹt ngang, mặt lưỡi áp ngạc cứng rồi bật hơi rõ rệt.",
            voiced = false, nasal = false, aspirated = true, fricative = false,
            startPose = MouthPose(0.14f, 0.05f, 0f, 0.14f, 0.36f, 0.22f, 0.92f),
            endPose = highI
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄒ", groupLabelZh = "舌面音", groupLabelVi = "Mặt lưỡi",
            airBadgeZh = "擦音", airBadgeVi = "Âm xát",
            cueVi = "Khóe môi kéo nhẹ, mặt lưỡi nâng gần ngạc cứng cho hơi xát mỏng.",
            voiced = false, nasal = false, aspirated = false, fricative = true,
            startPose = MouthPose(0.16f, 0.04f, 0f, 0.14f, 0.36f, 0.22f, 0.82f),
            endPose = highI
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄓ", groupLabelZh = "捲舌音", groupLabelVi = "Uốn lưỡi",
            airBadgeZh = "捲舌·不送氣", airBadgeVi = "Uốn lưỡi",
            cueVi = "Uốn cong đầu lưỡi lên vòm cứng phía sau lợi, không bật hơi.",
            voiced = false, nasal = false, aspirated = false, fricative = false,
            startPose = MouthPose(0.24f, 0.56f, 0f, 0.36f, 0.92f, 0.52f, 0.56f, tongueCurl = 1.0f),
            endPose = MouthPose(0.30f, 0.52f, 0f, 0.34f, 0.72f, 0.52f, 0.52f, tongueCurl = 0.82f)
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄔ", groupLabelZh = "捲舌音", groupLabelVi = "Uốn lưỡi",
            airBadgeZh = "捲舌·送氣!", airBadgeVi = "Uốn lưỡi bật hơi",
            cueVi = "Uốn cong đầu lưỡi lên vòm cứng rồi bật hơi mạnh ra ngoài.",
            voiced = false, nasal = false, aspirated = true, fricative = false,
            startPose = MouthPose(0.24f, 0.58f, 0f, 0.36f, 0.92f, 0.52f, 0.56f, tongueCurl = 1.0f),
            endPose = MouthPose(0.32f, 0.56f, 0f, 0.34f, 0.72f, 0.52f, 0.52f, tongueCurl = 0.80f)
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄕ", groupLabelZh = "捲舌音", groupLabelVi = "Uốn lưỡi",
            airBadgeZh = "捲舌·擦音", airBadgeVi = "Uốn lưỡi xát",
            cueVi = "Uốn cong đầu lưỡi gần vòm cứng tạo khe nhỏ, xì hơi đều liên tục.",
            voiced = false, nasal = false, aspirated = false, fricative = true,
            startPose = MouthPose(0.26f, 0.58f, 0f, 0.36f, 0.80f, 0.52f, 0.54f, tongueCurl = 0.95f),
            endPose = MouthPose(0.28f, 0.56f, 0f, 0.36f, 0.74f, 0.52f, 0.52f, tongueCurl = 0.85f)
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄖ", groupLabelZh = "捲舌音", groupLabelVi = "Uốn lưỡi",
            airBadgeZh = "捲舌·濁音", airBadgeVi = "Uốn lưỡi hữu thanh",
            cueVi = "Uốn lưỡi giống ㄕ nhưng RUNG dây thanh quản (nghe ấm và mềm hơn).",
            voiced = true, nasal = false, aspirated = false, fricative = true,
            startPose = MouthPose(0.26f, 0.54f, 0f, 0.36f, 0.78f, 0.52f, 0.54f, tongueCurl = 0.92f),
            endPose = MouthPose(0.30f, 0.50f, 0f, 0.34f, 0.70f, 0.50f, 0.50f, tongueCurl = 0.82f)
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄗ", groupLabelZh = "平舌音", groupLabelVi = "Thẳng lưỡi",
            airBadgeZh = "平舌·不送氣", airBadgeVi = "Không uốn lưỡi",
            cueVi = "Giữ lưỡi phẳng, đầu lưỡi gần mặt sau răng trên, không bật hơi.",
            voiced = false, nasal = false, aspirated = false, fricative = false,
            startPose = MouthPose(0.14f, 0.14f, 0f, 0.06f, 0.82f, 0.34f, 0.44f),
            endPose = MouthPose(0.20f, 0.12f, 0f, 0.08f, 0.62f, 0.34f, 0.46f)
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄘ", groupLabelZh = "平舌音", groupLabelVi = "Thẳng lưỡi",
            airBadgeZh = "平舌·送氣!", airBadgeVi = "Bật hơi mạnh",
            cueVi = "Giữ lưỡi phẳng sau răng trên rồi bật hơi mạnh như 'tx' nhẹ.",
            voiced = false, nasal = false, aspirated = true, fricative = false,
            startPose = MouthPose(0.14f, 0.14f, 0f, 0.06f, 0.82f, 0.34f, 0.44f),
            endPose = MouthPose(0.22f, 0.12f, 0f, 0.08f, 0.62f, 0.34f, 0.46f)
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄙ", groupLabelZh = "平舌音", groupLabelVi = "Thẳng lưỡi",
            airBadgeZh = "平舌·擦音", airBadgeVi = "Âm xát",
            cueVi = "Khép nhẹ răng, đầu lưỡi phẳng gần răng cửa, đẩy hơi xì mỏng như 's'.",
            voiced = false, nasal = false, aspirated = false, fricative = true,
            startPose = MouthPose(0.16f, 0.10f, 0f, 0.06f, 0.72f, 0.34f, 0.44f),
            endPose = MouthPose(0.18f, 0.10f, 0f, 0.06f, 0.66f, 0.34f, 0.44f)
        ),

        // ==================== 3 MEDIALS (介音) ====================
        ZhuyinArticulationProfile(
            symbol = "ㄧ", groupLabelZh = "介音 · 齊齒", groupLabelVi = "Giới âm · Miệng dẹt",
            airBadgeZh = "母音·濁音", airBadgeVi = "Âm mở cao trước",
            cueVi = "Miệng mỉm cười kéo ngang, mặt lưỡi nâng cao về phía trước như chữ 'i'.",
            voiced = true, nasal = false, aspirated = false, fricative = false,
            startPose = highI,
            endPose = highI.copy(lipOpen = 0.24f)
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄨ", groupLabelZh = "介音 · 合口", groupLabelVi = "Giới âm · Tròn môi",
            airBadgeZh = "圓唇·濁音", airBadgeVi = "Tròn môi cao sau",
            cueVi = "Chu môi tròn nhỏ nhô ra trước, cuống lưỡi rút lùi lên cao như chữ 'u'.",
            voiced = true, nasal = false, aspirated = false, fricative = false,
            startPose = highU,
            endPose = highU.copy(lipOpen = 0.26f)
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄩ", groupLabelZh = "介音 · 撮口", groupLabelVi = "Giới âm · Chụm môi",
            airBadgeZh = "圓唇前母音", airBadgeVi = "Lưỡi 'i' · môi 'u'",
            cueVi = "Đặt lưỡi giống chữ 'i' nhưng đồng thời chu tròn chặt hai môi như 'u'.",
            voiced = true, nasal = false, aspirated = false, fricative = false,
            startPose = highYu,
            endPose = highYu.copy(lipOpen = 0.24f)
        ),

        // ==================== 13 FINALS (韻母) ====================
        ZhuyinArticulationProfile(
            symbol = "ㄚ", groupLabelZh = "單韻母", groupLabelVi = "Vận mẫu đơn",
            airBadgeZh = "大張口", airBadgeVi = "Mở miệng rộng",
            cueVi = "Há miệng rộng nhất, hạ thấp hàm và để lưỡi nằm phẳng ở đáy miệng.",
            voiced = true, nasal = false, aspirated = false, fricative = false,
            startPose = openA.copy(lipOpen = 0.78f),
            endPose = openA
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄛ", groupLabelZh = "單韻母", groupLabelVi = "Vận mẫu đơn",
            airBadgeZh = "圓唇母音", airBadgeVi = "Tròn môi giữa",
            cueVi = "Môi mở vừa và chu tròn rõ rệt, cuống lưỡi hơi nâng về phía sau.",
            voiced = true, nasal = false, aspirated = false, fricative = false,
            startPose = midO.copy(lipOpen = 0.56f),
            endPose = midO.copy(lipOpen = 0.42f, lipRound = 0.86f)
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄜ", groupLabelZh = "單韻母", groupLabelVi = "Vận mẫu đơn",
            airBadgeZh = "扁平唇", airBadgeVi = "Môi thả lỏng",
            cueVi = "Miệng mở vừa KHÔNG tròn môi (dẹt nhẹ giống âm 'ơ'), lưỡi lùi nhẹ.",
            voiced = true, nasal = false, aspirated = false, fricative = false,
            startPose = midE,
            endPose = midE.copy(lipOpen = 0.38f)
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄝ", groupLabelZh = "單韻母", groupLabelVi = "Vận mẫu đơn",
            airBadgeZh = "微張前母音", airBadgeVi = "Âm 'ê' mở",
            cueVi = "Khóe môi hơi mở ngang hơn 'ê' Việt một chút, mặt lưỡi trước nâng vừa.",
            voiced = true, nasal = false, aspirated = false, fricative = false,
            startPose = MouthPose(0.50f, 0.08f, 0f, 0.14f, 0.28f, 0.24f, 0.56f),
            endPose = MouthPose(0.42f, 0.06f, 0f, 0.14f, 0.30f, 0.22f, 0.60f)
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄞ", groupLabelZh = "複韻母", groupLabelVi = "Vận mẫu kép",
            airBadgeZh = "滑音 ㄚ→ㄧ", airBadgeVi = "Trượt rộng → dẹt",
            cueVi = "Bắt đầu mở rộng miệng (ㄚ), sau đó khép dần và mỉm môi trượt lên (ㄧ).",
            voiced = true, nasal = false, aspirated = false, fricative = false,
            startPose = openA,
            endPose = highI
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄟ", groupLabelZh = "複韻母", groupLabelVi = "Vận mẫu kép",
            airBadgeZh = "滑音 ㄝ→ㄧ", airBadgeVi = "Trượt 'ê' → 'i'",
            cueVi = "Từ khẩu hình mở vừa (ㄝ), nâng lưỡi trước và kéo dẹt môi về (ㄧ).",
            voiced = true, nasal = false, aspirated = false, fricative = false,
            startPose = MouthPose(0.48f, 0.10f, 0f, 0.14f, 0.26f, 0.26f, 0.56f),
            endPose = highI
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄠ", groupLabelZh = "複韻母", groupLabelVi = "Vận mẫu kép",
            airBadgeZh = "滑音 ㄚ→ㄨ", airBadgeVi = "Trượt rộng → tròn",
            cueVi = "Mở miệng rộng (ㄚ), rồi nhanh chóng thu tròn môi nhô ra trước (ㄨ).",
            voiced = true, nasal = false, aspirated = false, fricative = false,
            startPose = openA,
            endPose = highU
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄡ", groupLabelZh = "複韻母", groupLabelVi = "Vận mẫu kép",
            airBadgeZh = "滑音 ㄛ→ㄨ", airBadgeVi = "Trượt 'ô' → 'u'",
            cueVi = "Bắt đầu tròn môi vừa (ㄛ), rồi chu nhỏ môi chặt hơn và lùi lưỡi (ㄨ).",
            voiced = true, nasal = false, aspirated = false, fricative = false,
            startPose = midO,
            endPose = highU
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄢ", groupLabelZh = "鼻韻母", groupLabelVi = "Vận mẫu mũi trước",
            airBadgeZh = "前鼻音", airBadgeVi = "Mũi trước (-n)",
            cueVi = "Mở rộng (ㄚ) rồi nâng ĐẦU LƯỠI chạm lợi trên, đẩy hơi qua mũi.",
            voiced = true, nasal = true, aspirated = false, fricative = false,
            startPose = openA.copy(lipOpen = 0.80f),
            endPose = nasalFrontEnd
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄣ", groupLabelZh = "鼻韻母", groupLabelVi = "Vận mẫu mũi trước",
            airBadgeZh = "前鼻音", airBadgeVi = "Mũi trước (-n)",
            cueVi = "Miệng thả lỏng (ㄜ) rồi nâng ĐẦU LƯỠI chạm lợi trên, đẩy hơi qua mũi.",
            voiced = true, nasal = true, aspirated = false, fricative = false,
            startPose = neutralOpen,
            endPose = nasalFrontEnd
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄤ", groupLabelZh = "鼻韻母", groupLabelVi = "Vận mẫu mũi sau",
            airBadgeZh = "後鼻音", airBadgeVi = "Mũi sau (-ng)",
            cueVi = "Mở rộng (ㄚ) rồi nâng CUỐNG LƯỠI áp ngạc mềm, ngân vang qua mũi.",
            voiced = true, nasal = true, aspirated = false, fricative = false,
            startPose = openA,
            endPose = nasalBackEnd
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄥ", groupLabelZh = "鼻韻母", groupLabelVi = "Vận mẫu mũi sau",
            airBadgeZh = "後鼻音", airBadgeVi = "Mũi sau (-ng)",
            cueVi = "Miệng mở vừa (ㄜ) rồi nâng CUỐNG LƯỠI chạm ngạc mềm, vang sâu qua mũi.",
            voiced = true, nasal = true, aspirated = false, fricative = false,
            startPose = midE,
            endPose = nasalBackEnd
        ),
        ZhuyinArticulationProfile(
            symbol = "ㄦ", groupLabelZh = "捲舌韻母", groupLabelVi = "Vận mẫu uốn lưỡi",
            airBadgeZh = "捲舌母音", airBadgeVi = "Uốn lưỡi cong lên",
            cueVi = "Phát âm giữa 'ơ' đồng thời uốn cong đầu lưỡi ngược lên vòm miệng.",
            voiced = true, nasal = false, aspirated = false, fricative = false,
            startPose = neutralOpen,
            endPose = MouthPose(0.40f, 0.44f, 0f, 0.42f, 0.78f, 0.56f, 0.54f, tongueCurl = 1.0f)
        )
    )

    val bySymbol: Map<String, ZhuyinArticulationProfile> = profiles.associateBy { it.symbol }
}
