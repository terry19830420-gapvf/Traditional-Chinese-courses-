package com.example.data

import com.example.model.PictureChoice
import com.example.model.PictureMatchItem

/**
 * Curated 「我會國字 · 圈圈看」 look-and-circle visual discrimination items
 * covering all 80 characters in Taiwan Elementary Grades 1–2 (20 lessons × 4 items).
 * Distractors deliberately pair homophones, near-homophones, or visually confusable words.
 * All Zhuyin follows Taiwan MOE standards (neutral tone dot ˙ precedes syllable).
 */
object PictureMatchGrade1To2Data {
    val items: List<PictureMatchItem> = listOf(
        // ==================== GRADE 1 ====================
        // g1_l1: 一 二 三 四
        PictureMatchItem(
            id = "pm_g1_l1_1", lessonId = "g1_l1", targetChar = "一", targetZhuyin = "ㄧ",
            correct = PictureChoice("pm_g1_l1_1_c", "1️⃣", "一", "ㄧ", "Số một (1)"),
            distractor = PictureChoice("pm_g1_l1_1_d", "👕", "衣服", "ㄧ ˙ㄈㄨ", "Quần áo"),
            contrastNoteVi = "Đồng âm ㄧ: 「一」 là số 1; 「衣」 trong 衣服 nghĩa là áo."
        ),
        PictureMatchItem(
            id = "pm_g1_l1_2", lessonId = "g1_l1", targetChar = "二", targetZhuyin = "ㄦˋ",
            correct = PictureChoice("pm_g1_l1_2_c", "2️⃣", "二", "ㄦˋ", "Số hai (2)"),
            distractor = PictureChoice("pm_g1_l1_2_d", "👂", "耳朵", "ㄦˇ ㄉㄨㄛ", "Cái tai"),
            contrastNoteVi = "Gần âm ㄦ: 「二」(ㄦˋ thanh 4) là số 2; 「耳」(ㄦˇ thanh 3) là tai."
        ),
        PictureMatchItem(
            id = "pm_g1_l1_3", lessonId = "g1_l1", targetChar = "三", targetZhuyin = "ㄙㄢ",
            correct = PictureChoice("pm_g1_l1_3_c", "3️⃣", "三", "ㄙㄢ", "Số ba (3)"),
            distractor = PictureChoice("pm_g1_l1_3_d", "⛰️", "高山", "ㄍㄠ ㄕㄢ", "Núi cao"),
            contrastNoteVi = "Chú ý âm đầu: 「三」(ㄙㄢ đầu lưỡi thẳng) khác 「山」(ㄕㄢ uốn lưỡi)."
        ),
        PictureMatchItem(
            id = "pm_g1_l1_4", lessonId = "g1_l1", targetChar = "四", targetZhuyin = "ㄙˋ",
            correct = PictureChoice("pm_g1_l1_4_c", "4️⃣", "四", "ㄙˋ", "Số bốn (4)"),
            distractor = PictureChoice("pm_g1_l1_4_d", "🦁", "獅子", "ㄕ ˙ㄗ", "Sư tử"),
            contrastNoteVi = "「四」(ㄙˋ) không uốn lưỡi; 「獅」(ㄕ) uốn lưỡi."
        ),

        // g1_l2: 五 六 八 十
        PictureMatchItem(
            id = "pm_g1_l2_1", lessonId = "g1_l2", targetChar = "五", targetZhuyin = "ㄨˇ",
            correct = PictureChoice("pm_g1_l2_1_c", "5️⃣", "五", "ㄨˇ", "Số năm (5)"),
            distractor = PictureChoice("pm_g1_l2_1_d", "💃", "跳舞", "ㄊㄧㄠˋ ㄨˇ", "Nhảy múa"),
            contrastNoteVi = "Đồng âm ㄨˇ: 「五」 là số 5; 「舞」 trong 跳舞 là múa."
        ),
        PictureMatchItem(
            id = "pm_g1_l2_2", lessonId = "g1_l2", targetChar = "六", targetZhuyin = "ㄌㄧㄡˋ",
            correct = PictureChoice("pm_g1_l2_2_c", "6️⃣", "六", "ㄌㄧㄡˋ", "Số sáu (6)"),
            distractor = PictureChoice("pm_g1_l2_2_d", "🐄", "牛奶", "ㄋㄧㄡˊ ㄋㄞˇ", "Sữa bò"),
            contrastNoteVi = "Phân biệt ㄌ và ㄋ: 「六」(ㄌㄧㄡˋ) là số 6; 「牛」(ㄋㄧㄡˊ) là con bò."
        ),
        PictureMatchItem(
            id = "pm_g1_l2_3", lessonId = "g1_l2", targetChar = "八", targetZhuyin = "ㄅㄚ",
            correct = PictureChoice("pm_g1_l2_3_c", "8️⃣", "八", "ㄅㄚ", "Số tám (8)"),
            distractor = PictureChoice("pm_g1_l2_3_d", "🚌", "巴士", "ㄅㄚ ㄕˋ", "Xe buýt"),
            contrastNoteVi = "「八」(ㄅㄚ) là số 8; đừng nhầm với 「爸」(ㄅㄚˋ) là bố."
        ),
        PictureMatchItem(
            id = "pm_g1_l2_4", lessonId = "g1_l2", targetChar = "十", targetZhuyin = "ㄕˊ",
            correct = PictureChoice("pm_g1_l2_4_c", "🔟", "十", "ㄕˊ", "Số mười (10)"),
            distractor = PictureChoice("pm_g1_l2_4_d", "🪨", "石頭", "ㄕˊ ˙ㄊㄡ", "Hòn đá"),
            contrastNoteVi = "Đồng âm ㄕˊ: 「十」 là số 10; 「石」 trong 石頭 là đá."
        ),

        // g1_l3: 人 大 小 口
        PictureMatchItem(
            id = "pm_g1_l3_1", lessonId = "g1_l3", targetChar = "人", targetZhuyin = "ㄖㄣˊ",
            correct = PictureChoice("pm_g1_l3_1_c", "🧍", "大人", "ㄉㄚˋ ㄖㄣˊ", "Người lớn"),
            distractor = PictureChoice("pm_g1_l3_1_d", "🚪", "大門", "ㄉㄚˋ ㄇㄣˊ", "Cổng lớn"),
            contrastNoteVi = "Vận mẫu giống nhau (ㄣ): 「人」(ㄖㄣˊ) là người; 「門」(ㄇㄣˊ) là cửa."
        ),
        PictureMatchItem(
            id = "pm_g1_l3_2", lessonId = "g1_l3", targetChar = "大", targetZhuyin = "ㄉㄚˋ",
            correct = PictureChoice("pm_g1_l3_2_c", "🐘", "大象", "ㄉㄚˋ ㄒㄧㄤˋ", "Con voi (lớn)"),
            distractor = PictureChoice("pm_g1_l3_2_d", "🐜", "小螞蟻", "ㄒㄧㄠˇ ㄇㄚˇ ㄧˇ", "Con kiến nhỏ"),
            contrastNoteVi = "Trái nghĩa rõ rệt: 「大」(ㄉㄚˋ) to lớn ≠ 「小」(ㄒㄧㄠˇ) nhỏ bé."
        ),
        PictureMatchItem(
            id = "pm_g1_l3_3", lessonId = "g1_l3", targetChar = "小", targetZhuyin = "ㄒㄧㄠˇ",
            correct = PictureChoice("pm_g1_l3_3_c", "🐥", "小雞", "ㄒㄧㄠˇ ㄐㄧ", "Gà con (nhỏ)"),
            distractor = PictureChoice("pm_g1_l3_3_d", "😊", "微笑", "ㄨㄟˊ ㄒㄧㄠˋ", "Mỉm cười"),
            contrastNoteVi = "Gần âm ㄒㄧㄠ: 「小」(ㄒㄧㄠˇ thanh 3) là nhỏ; 「笑」(ㄒㄧㄠˋ thanh 4) là cười."
        ),
        PictureMatchItem(
            id = "pm_g1_l3_4", lessonId = "g1_l3", targetChar = "口", targetZhuyin = "ㄎㄡˇ",
            correct = PictureChoice("pm_g1_l3_4_c", "👄", "大口", "ㄉㄚˋ ㄎㄡˇ", "Miệng rộng / cái miệng"),
            distractor = PictureChoice("pm_g1_l3_4_d", "🐶", "小狗", "ㄒㄧㄠˇ ㄍㄡˇ", "Chó con"),
            contrastNoteVi = "Phân biệt bật hơi ㄎ/ㄍ: 「口」(ㄎㄡˇ) là miệng; 「狗」(ㄍㄡˇ) là chó."
        ),

        // g1_l4: 家 爸 媽 愛
        PictureMatchItem(
            id = "pm_g1_l4_1", lessonId = "g1_l4", targetChar = "家", targetZhuyin = "ㄐㄧㄚ",
            correct = PictureChoice("pm_g1_l4_1_c", "🏠", "回家", "ㄏㄨㄟˊ ㄐㄧㄚ", "Về nhà"),
            distractor = PictureChoice("pm_g1_l4_1_d", "🦆", "鴨子", "ㄧㄚ ˙ㄗ", "Con vịt"),
            contrastNoteVi = "「家」(ㄐㄧㄚ) có âm đầu ㄐ; 「鴨」(ㄧㄚ) không có phụ âm đầu."
        ),
        PictureMatchItem(
            id = "pm_g1_l4_2", lessonId = "g1_l4", targetChar = "爸", targetZhuyin = "ㄅㄚˋ",
            correct = PictureChoice("pm_g1_l4_2_c", "👨", "爸爸", "ㄅㄚˋ ˙ㄅㄚ", "Bố / Ba"),
            distractor = PictureChoice("pm_g1_l4_2_d", "8️⃣", "八點", "ㄅㄚ ㄉㄧㄢˇ", "Tám giờ"),
            contrastNoteVi = "Khác thanh điệu: 「爸」(ㄅㄚˋ thanh 4) là bố; 「八」(ㄅㄚ thanh 1) là số 8."
        ),
        PictureMatchItem(
            id = "pm_g1_l4_3", lessonId = "g1_l4", targetChar = "媽", targetZhuyin = "ㄇㄚ",
            correct = PictureChoice("pm_g1_l4_3_c", "👩", "媽媽", "ㄇㄚ ˙ㄇㄚ", "Mẹ / Má"),
            distractor = PictureChoice("pm_g1_l4_3_d", "🐴", "小馬", "ㄒㄧㄠˇ ㄇㄚˇ", "Ngựa con"),
            contrastNoteVi = "Khác thanh điệu: 「媽」(ㄇㄚ thanh 1) là mẹ; 「馬」(ㄇㄚˇ thanh 3) là ngựa."
        ),
        PictureMatchItem(
            id = "pm_g1_l4_4", lessonId = "g1_l4", targetChar = "愛", targetZhuyin = "ㄞˋ",
            correct = PictureChoice("pm_g1_l4_4_c", "❤️", "愛心", "ㄞˋ ㄒㄧㄣ", "Trái tim / yêu thương"),
            distractor = PictureChoice("pm_g1_l4_4_d", "🥦", "青菜", "ㄑㄧㄥ ㄘㄞˋ", "Rau xanh"),
            contrastNoteVi = "「愛」(ㄞˋ) là yêu; 「菜」(ㄘㄞˋ) có thêm âm đầu ㄘ."
        ),

        // g1_l5: 你 好 早 謝
        PictureMatchItem(
            id = "pm_g1_l5_1", lessonId = "g1_l5", targetChar = "你", targetZhuyin = "ㄋㄧˇ",
            correct = PictureChoice("pm_g1_l5_1_c", "🙋", "你好", "ㄋㄧˇ ㄏㄠˇ", "Chào bạn"),
            distractor = PictureChoice("pm_g1_l5_1_d", "🌾", "白米", "ㄅㄞˊ ㄇㄧˇ", "Gạo trắng"),
            contrastNoteVi = "「你」(ㄋㄧˇ) là bạn; 「米」(ㄇㄧˇ) có âm đầu ㄇ là gạo."
        ),
        PictureMatchItem(
            id = "pm_g1_l5_2", lessonId = "g1_l5", targetChar = "好", targetZhuyin = "ㄏㄠˇ",
            correct = PictureChoice("pm_g1_l5_2_c", "👍", "真好", "ㄓㄣ ㄏㄠˇ", "Rất tốt / giỏi"),
            distractor = PictureChoice("pm_g1_l5_2_d", "🐯", "老虎", "ㄌㄠˇ ㄏㄨˇ", "Con hổ"),
            contrastNoteVi = "Chú ý vận mẫu: 「好」(ㄏㄠˇ) là tốt; 「虎」(ㄏㄨˇ) là con hổ."
        ),
        PictureMatchItem(
            id = "pm_g1_l5_3", lessonId = "g1_l5", targetChar = "早", targetZhuyin = "ㄗㄠˇ",
            correct = PictureChoice("pm_g1_l5_3_c", "🌅", "早安", "ㄗㄠˇ ㄢ", "Chào buổi sáng"),
            distractor = PictureChoice("pm_g1_l5_3_d", "🚿", "洗澡", "ㄒㄧˇ ㄗㄠˇ", "Tắm rửa"),
            contrastNoteVi = "Đồng âm ㄗㄠˇ: 「早」 là buổi sáng sớm; 「澡」 trong 洗澡 là tắm."
        ),
        PictureMatchItem(
            id = "pm_g1_l5_4", lessonId = "g1_l5", targetChar = "謝", targetZhuyin = "ㄒㄧㄝˋ",
            correct = PictureChoice("pm_g1_l5_4_c", "🙏", "謝謝", "ㄒㄧㄝˋ ˙ㄒㄧㄝ", "Cảm ơn"),
            distractor = PictureChoice("pm_g1_l5_4_d", "👟", "球鞋", "ㄑㄧㄡˊ ㄒㄧㄝˊ", "Giày thể thao"),
            contrastNoteVi = "Gần âm ㄒㄧㄝ: 「謝」(ㄒㄧㄝˋ thanh 4) cảm ơn; 「鞋」(ㄒㄧㄝˊ thanh 2) đôi giày."
        ),

        // g1_l6: 我 是 叫 名
        PictureMatchItem(
            id = "pm_g1_l6_1", lessonId = "g1_l6", targetChar = "我", targetZhuyin = "ㄨㄛˇ",
            correct = PictureChoice("pm_g1_l6_1_c", "🙋", "我自己", "ㄨㄛˇ ㄗˋ ㄐㄧˇ", "Bản thân tôi"),
            distractor = PictureChoice("pm_g1_l6_1_d", "🔥", "火把", "ㄏㄨㄛˇ ㄅㄚˇ", "Ngọn đuốc"),
            contrastNoteVi = "「我」(ㄨㄛˇ) là tôi; 「火」(ㄏㄨㄛˇ) thêm âm đầu ㄏ là lửa."
        ),
        PictureMatchItem(
            id = "pm_g1_l6_2", lessonId = "g1_l6", targetChar = "是", targetZhuyin = "ㄕˋ",
            correct = PictureChoice("pm_g1_l6_2_c", "✅", "是的", "ㄕˋ ˙ㄉㄜ", "Đúng / Là vậy"),
            distractor = PictureChoice("pm_g1_l6_2_d", "🍅", "柿子", "ㄕˋ ˙ㄗ", "Quả hồng"),
            contrastNoteVi = "Đồng âm ㄕˋ: 「是」 là đúng/là; 「柿」 trong 柿子 là quả hồng."
        ),
        PictureMatchItem(
            id = "pm_g1_l6_3", lessonId = "g1_l6", targetChar = "叫", targetZhuyin = "ㄐㄧㄠˋ",
            correct = PictureChoice("pm_g1_l6_3_c", "📣", "叫名字", "ㄐㄧㄠˋ ㄇㄧㄥˊ ˙ㄗ", "Gọi tên / kêu"),
            distractor = PictureChoice("pm_g1_l6_3_d", "🦶", "雙腳", "ㄕㄨㄤ ㄐㄧㄠˇ", "Đôi bàn chân"),
            contrastNoteVi = "Khác thanh điệu: 「叫」(ㄐㄧㄠˋ thanh 4) gọi; 「腳」(ㄐㄧㄠˇ thanh 3) chân."
        ),
        PictureMatchItem(
            id = "pm_g1_l6_4", lessonId = "g1_l6", targetChar = "名", targetZhuyin = "ㄇㄧㄥˊ",
            correct = PictureChoice("pm_g1_l6_4_c", "🏷️", "名牌", "ㄇㄧㄥˊ ㄆㄞˊ", "Thẻ tên"),
            distractor = PictureChoice("pm_g1_l6_4_d", "💡", "明亮", "ㄇㄧㄥˊ ㄌㄧㄤˋ", "Sáng sủa"),
            contrastNoteVi = "Đồng âm ㄇㄧㄥˊ: 「名」 là tên gọi; 「明」 là sáng/ngày mai."
        ),

        // g1_l7: 天 日 月 星
        PictureMatchItem(
            id = "pm_g1_l7_1", lessonId = "g1_l7", targetChar = "天", targetZhuyin = "ㄊㄧㄢ",
            correct = PictureChoice("pm_g1_l7_1_c", "🌤️", "藍天", "ㄌㄢˊ ㄊㄧㄢ", "Bầu trời xanh"),
            distractor = PictureChoice("pm_g1_l7_1_d", "🍰", "甜點", "ㄊㄧㄢˊ ㄉㄧㄢˇ", "Món tráng miệng ngọt"),
            contrastNoteVi = "Gần âm ㄊㄧㄢ: 「天」(ㄊㄧㄢ thanh 1) là trời; 「甜」(ㄊㄧㄢˊ thanh 2) là ngọt."
        ),
        PictureMatchItem(
            id = "pm_g1_l7_2", lessonId = "g1_l7", targetChar = "日", targetZhuyin = "ㄖˋ",
            correct = PictureChoice("pm_g1_l7_2_c", "☀️", "日出", "ㄖˋ ㄔㄨ", "Mặt trời mọc"),
            distractor = PictureChoice("pm_g1_l7_2_d", "🌙", "月亮", "ㄩㄝˋ ㄌㄧㄤˋ", "Mặt trăng"),
            contrastNoteVi = "Cặp đối lập: 「日」(ㄖˋ) là mặt trời/ban ngày; 「月」(ㄩㄝˋ) là mặt trăng."
        ),
        PictureMatchItem(
            id = "pm_g1_l7_3", lessonId = "g1_l7", targetChar = "月", targetZhuyin = "ㄩㄝˋ",
            correct = PictureChoice("pm_g1_l7_3_c", "🌙", "月亮", "ㄩㄝˋ ㄌㄧㄤˋ", "Mặt trăng"),
            distractor = PictureChoice("pm_g1_l7_3_d", "🎵", "音樂", "ㄧㄣ ㄩㄝˋ", "Âm nhạc"),
            contrastNoteVi = "Đồng âm ㄩㄝˋ: 「月」 là trăng/tháng; 「樂」 trong 音樂 là nhạc."
        ),
        PictureMatchItem(
            id = "pm_g1_l7_4", lessonId = "g1_l7", targetChar = "星", targetZhuyin = "ㄒㄧㄥ",
            correct = PictureChoice("pm_g1_l7_4_c", "⭐", "星星", "ㄒㄧㄥ ㄒㄧㄥ", "Ngôi sao"),
            distractor = PictureChoice("pm_g1_l7_4_d", "❤️", "愛心", "ㄞˋ ㄒㄧㄣ", "Trái tim"),
            contrastNoteVi = "Chú ý đuôi ㄥ vs ㄣ: 「星」(ㄒㄧㄥ) là sao; 「心」(ㄒㄧㄣ) là tim."
        ),

        // g1_l8: 山 水 火 土 (Classic Taiwan worksheet set!)
        PictureMatchItem(
            id = "pm_g1_l8_1", lessonId = "g1_l8", targetChar = "山", targetZhuyin = "ㄕㄢ",
            correct = PictureChoice("pm_g1_l8_1_c", "⛰️", "高山", "ㄍㄠ ㄕㄢ", "Núi cao"),
            distractor = PictureChoice("pm_g1_l8_1_d", "3️⃣", "三個", "ㄙㄢ ˙ㄍㄜ", "Ba cái"),
            contrastNoteVi = "「山」(ㄕㄢ) uốn lưỡi; 「三」(ㄙㄢ) không uốn lưỡi."
        ),
        PictureMatchItem(
            id = "pm_g1_l8_2", lessonId = "g1_l8", targetChar = "水", targetZhuyin = "ㄕㄨㄟˇ",
            correct = PictureChoice("pm_g1_l8_2_c", "💧", "喝水", "ㄏㄜ ㄕㄨㄟˇ", "Uống nước"),
            distractor = PictureChoice("pm_g1_l8_2_d", "😴", "睡覺", "ㄕㄨㄟˋ ㄐㄧㄠˋ", "Ngủ"),
            contrastNoteVi = "Khác thanh điệu: 「水」(ㄕㄨㄟˇ thanh 3) nước; 「睡」(ㄕㄨㄟˋ thanh 4) ngủ."
        ),
        PictureMatchItem(
            id = "pm_g1_l8_3", lessonId = "g1_l8", targetChar = "火", targetZhuyin = "ㄏㄨㄛˇ",
            correct = PictureChoice("pm_g1_l8_3_c", "🔥", "火堆", "ㄏㄨㄛˇ ㄉㄨㄟ", "Đống lửa"),
            distractor = PictureChoice("pm_g1_l8_3_d", "🌸", "花朵", "ㄏㄨㄚ ㄉㄨㄛˇ", "Bông hoa"),
            contrastNoteVi = "Phân biệt ㄏㄨㄛˇ (lửa) và ㄏㄨㄚ (hoa) — dễ nhầm trong phiếu bài tập lớp 1!"
        ),
        PictureMatchItem(
            id = "pm_g1_l8_4", lessonId = "g1_l8", targetChar = "土", targetZhuyin = "ㄊㄨˇ",
            correct = PictureChoice("pm_g1_l8_4_c", "🟫", "泥土", "ㄋㄧˊ ㄊㄨˇ", "Đất / bùn đất"),
            distractor = PictureChoice("pm_g1_l8_4_d", "🐰", "兔子", "ㄊㄨˋ ˙ㄗ", "Con thỏ"),
            contrastNoteVi = "Khác thanh điệu: 「土」(ㄊㄨˇ thanh 3) đất; 「兔」(ㄊㄨˋ thanh 4) thỏ."
        ),

        // g1_l9: 木 花 草 樹
        PictureMatchItem(
            id = "pm_g1_l9_1", lessonId = "g1_l9", targetChar = "木", targetZhuyin = "ㄇㄨˋ",
            correct = PictureChoice("pm_g1_l9_1_c", "🪵", "木頭", "ㄇㄨˋ ˙ㄊㄡ", "Khúc gỗ"),
            distractor = PictureChoice("pm_g1_l9_1_d", "👀", "目光", "ㄇㄨˋ ㄍㄨㄤ", "Ánh mắt"),
            contrastNoteVi = "Đồng âm ㄇㄨˋ: 「木」 là gỗ/cây; 「目」 là con mắt."
        ),
        PictureMatchItem(
            id = "pm_g1_l9_2", lessonId = "g1_l9", targetChar = "花", targetZhuyin = "ㄏㄨㄚ",
            correct = PictureChoice("pm_g1_l9_2_c", "🌸", "紅花", "ㄏㄨㄥˊ ㄏㄨㄚ", "Bông hoa đỏ"),
            distractor = PictureChoice("pm_g1_l9_2_d", "🔥", "火把", "ㄏㄨㄛˇ ㄅㄚˇ", "Ngọn lửa"),
            contrastNoteVi = "「花」(ㄏㄨㄚ) là hoa; 「火」(ㄏㄨㄛˇ) là lửa."
        ),
        PictureMatchItem(
            id = "pm_g1_l9_3", lessonId = "g1_l9", targetChar = "草", targetZhuyin = "ㄘㄠˇ",
            correct = PictureChoice("pm_g1_l9_3_c", "🌿", "青草", "ㄑㄧㄥ ㄘㄠˇ", "Cỏ xanh"),
            distractor = PictureChoice("pm_g1_l9_3_d", "🌅", "早晨", "ㄗㄠˇ ㄔㄣˊ", "Buổi sáng"),
            contrastNoteVi = "Phân biệt bật hơi ㄘ/ㄗ: 「草」(ㄘㄠˇ) là cỏ; 「早」(ㄗㄠˇ) là sớm."
        ),
        PictureMatchItem(
            id = "pm_g1_l9_4", lessonId = "g1_l9", targetChar = "樹", targetZhuyin = "ㄕㄨˋ",
            correct = PictureChoice("pm_g1_l9_4_c", "🌳", "大樹", "ㄉㄚˋ ㄕㄨˋ", "Cây lớn"),
            distractor = PictureChoice("pm_g1_l9_4_d", "📚", "書本", "ㄕㄨ ㄅㄣˇ", "Sách vở"),
            contrastNoteVi = "Khác thanh điệu: 「樹」(ㄕㄨˋ thanh 4) cái cây; 「書」(ㄕㄨ thanh 1) sách."
        ),

        // g1_l10: 馬 魚 鳥 貓
        PictureMatchItem(
            id = "pm_g1_l10_1", lessonId = "g1_l10", targetChar = "馬", targetZhuyin = "ㄇㄚˇ",
            correct = PictureChoice("pm_g1_l10_1_c", "🐴", "白馬", "ㄅㄞˊ ㄇㄚˇ", "Ngựa trắng"),
            distractor = PictureChoice("pm_g1_l10_1_d", "👩", "媽媽", "ㄇㄚ ˙ㄇㄚ", "Mẹ"),
            contrastNoteVi = "Khác thanh điệu: 「馬」(ㄇㄚˇ thanh 3) ngựa; 「媽」(ㄇㄚ thanh 1) mẹ."
        ),
        PictureMatchItem(
            id = "pm_g1_l10_2", lessonId = "g1_l10", targetChar = "魚", targetZhuyin = "ㄩˊ",
            correct = PictureChoice("pm_g1_l10_2_c", "🐟", "金魚", "ㄐㄧㄣ ㄩˊ", "Cá vàng"),
            distractor = PictureChoice("pm_g1_l10_2_d", "🌧️", "下雨", "ㄒㄧㄚˋ ㄩˇ", "Trời mưa"),
            contrastNoteVi = "Gần âm ㄩ: 「魚」(ㄩˊ thanh 2) là cá; 「雨」(ㄩˇ thanh 3) là mưa."
        ),
        PictureMatchItem(
            id = "pm_g1_l10_3", lessonId = "g1_l10", targetChar = "鳥", targetZhuyin = "ㄋㄧㄠˇ",
            correct = PictureChoice("pm_g1_l10_3_c", "🐦", "小鳥", "ㄒㄧㄠˇ ㄋㄧㄠˇ", "Chim nhỏ"),
            distractor = PictureChoice("pm_g1_l10_3_d", "🐄", "黃牛", "ㄏㄨㄤˊ ㄋㄧㄡˊ", "Bò vàng"),
            contrastNoteVi = "Nhìn kỹ chữ Hán & vận mẫu: 「鳥」(ㄋㄧㄠˇ) chim ≠ 「牛」(ㄋㄧㄡˊ) bò."
        ),
        PictureMatchItem(
            id = "pm_g1_l10_4", lessonId = "g1_l10", targetChar = "貓", targetZhuyin = "ㄇㄠ",
            correct = PictureChoice("pm_g1_l10_4_c", "🐱", "小貓", "ㄒㄧㄠˇ ㄇㄠ", "Mèo con"),
            distractor = PictureChoice("pm_g1_l10_4_d", "🪶", "羽毛", "ㄩˇ ㄇㄠˊ", "Lông vũ"),
            contrastNoteVi = "Gần âm ㄇㄠ: 「貓」(ㄇㄠ thanh 1) là mèo; 「毛」(ㄇㄠˊ thanh 2) là lông."
        ),

        // ==================== GRADE 2 ====================
        // g2_l1: 學 生 校 師
        PictureMatchItem(
            id = "pm_g2_l1_1", lessonId = "g2_l1", targetChar = "學", targetZhuyin = "ㄒㄩㄝˊ",
            correct = PictureChoice("pm_g2_l1_1_c", "🎓", "上學", "ㄕㄤˋ ㄒㄩㄝˊ", "Đi học"),
            distractor = PictureChoice("pm_g2_l1_1_d", "❄️", "下雪", "ㄒㄧㄚˋ ㄒㄩㄝˇ", "Tuyết rơi"),
            contrastNoteVi = "Khác thanh điệu: 「學」(ㄒㄩㄝˊ thanh 2) học; 「雪」(ㄒㄩㄝˇ thanh 3) tuyết."
        ),
        PictureMatchItem(
            id = "pm_g2_l1_2", lessonId = "g2_l1", targetChar = "生", targetZhuyin = "ㄕㄥ",
            correct = PictureChoice("pm_g2_l1_2_c", "🧒", "學生", "ㄒㄩㄝˊ ㄕㄥ", "Học sinh"),
            distractor = PictureChoice("pm_g2_l1_2_d", "🔊", "聲音", "ㄕㄥ ㄧㄣ", "Âm thanh"),
            contrastNoteVi = "Đồng âm ㄕㄥ: 「生」 là sinh/học sinh; 「聲」 là âm thanh."
        ),
        PictureMatchItem(
            id = "pm_g2_l1_3", lessonId = "g2_l1", targetChar = "校", targetZhuyin = "ㄒㄧㄠˋ",
            correct = PictureChoice("pm_g2_l1_3_c", "🏫", "學校", "ㄒㄩㄝˊ ㄒㄧㄠˋ", "Trường học"),
            distractor = PictureChoice("pm_g2_l1_3_d", "😄", "笑臉", "ㄒㄧㄠˋ ㄌㄧㄢˇ", "Mặt cười"),
            contrastNoteVi = "Đồng âm ㄒㄧㄠˋ: 「校」 là trường học; 「笑」 là cười."
        ),
        PictureMatchItem(
            id = "pm_g2_l1_4", lessonId = "g2_l1", targetChar = "師", targetZhuyin = "ㄕ",
            correct = PictureChoice("pm_g2_l1_4_c", "👩‍🏫", "老師", "ㄌㄠˇ ㄕ", "Thầy / Cô giáo"),
            distractor = PictureChoice("pm_g2_l1_4_d", "🦁", "獅子", "ㄕ ˙ㄗ", "Sư tử"),
            contrastNoteVi = "Đồng âm ㄕ: 「師」 là giáo viên; 「獅」 là sư tử."
        ),

        // g2_l2: 書 筆 字 寫
        PictureMatchItem(
            id = "pm_g2_l2_1", lessonId = "g2_l2", targetChar = "書", targetZhuyin = "ㄕㄨ",
            correct = PictureChoice("pm_g2_l2_1_c", "📖", "看書", "ㄎㄢˋ ㄕㄨ", "Đọc sách"),
            distractor = PictureChoice("pm_g2_l2_1_d", "🌳", "大樹", "ㄉㄚˋ ㄕㄨˋ", "Cây lớn"),
            contrastNoteVi = "Khác thanh điệu: 「書」(ㄕㄨ thanh 1) sách; 「樹」(ㄕㄨˋ thanh 4) cây."
        ),
        PictureMatchItem(
            id = "pm_g2_l2_2", lessonId = "g2_l2", targetChar = "筆", targetZhuyin = "ㄅㄧˇ",
            correct = PictureChoice("pm_g2_l2_2_c", "✏️", "鉛筆", "ㄑㄧㄢ ㄅㄧˇ", "Bút chì"),
            distractor = PictureChoice("pm_g2_l2_2_d", "👃", "鼻子", "ㄅㄧˊ ˙ㄗ", "Cái mũi"),
            contrastNoteVi = "Khác thanh điệu: 「筆」(ㄅㄧˇ thanh 3) bút; 「鼻」(ㄅㄧˊ thanh 2) mũi."
        ),
        PictureMatchItem(
            id = "pm_g2_l2_3", lessonId = "g2_l2", targetChar = "字", targetZhuyin = "ㄗˋ",
            correct = PictureChoice("pm_g2_l2_3_c", "🔤", "國字", "ㄍㄨㄛˊ ㄗˋ", "Chữ Hán / Chữ viết"),
            distractor = PictureChoice("pm_g2_l2_3_d", "🧻", "衛生紙", "ㄨㄟˋ ㄕㄥ ㄓˇ", "Giấy ăn"),
            contrastNoteVi = "「字」(ㄗˋ) không uốn lưỡi; 「紙」(ㄓˇ) uốn lưỡi."
        ),
        PictureMatchItem(
            id = "pm_g2_l2_4", lessonId = "g2_l2", targetChar = "寫", targetZhuyin = "ㄒㄧㄝˇ",
            correct = PictureChoice("pm_g2_l2_4_c", "✍️", "寫字", "ㄒㄧㄝˇ ㄗˋ", "Viết chữ"),
            distractor = PictureChoice("pm_g2_l2_4_d", "👟", "鞋子", "ㄒㄧㄝˊ ˙ㄗ", "Đôi giày"),
            contrastNoteVi = "Khác thanh điệu: 「寫」(ㄒㄧㄝˇ thanh 3) viết; 「鞋」(ㄒㄧㄝˊ thanh 2) giày."
        ),

        // g2_l3: 紅 藍 白 黑
        PictureMatchItem(
            id = "pm_g2_l3_1", lessonId = "g2_l3", targetChar = "紅", targetZhuyin = "ㄏㄨㄥˊ",
            correct = PictureChoice("pm_g2_l3_1_c", "🔴", "紅色", "ㄏㄨㄥˊ ㄙㄜˋ", "Màu đỏ"),
            distractor = PictureChoice("pm_g2_l3_1_d", "🌈", "彩虹", "ㄘㄞˇ ㄏㄨㄥˊ", "Cầu vồng"),
            contrastNoteVi = "Đồng âm ㄏㄨㄥˊ: 「紅」 màu đỏ; 「虹」 cầu vồng (cả hai đều mang bộ/liên quan màu sắc)."
        ),
        PictureMatchItem(
            id = "pm_g2_l3_2", lessonId = "g2_l3", targetChar = "藍", targetZhuyin = "ㄌㄢˊ",
            correct = PictureChoice("pm_g2_l3_2_c", "🔵", "藍色", "ㄌㄢˊ ㄙㄜˋ", "Màu xanh dương"),
            distractor = PictureChoice("pm_g2_l3_2_d", "🧺", "籃子", "ㄌㄢˊ ˙ㄗ", "Cái giỏ"),
            contrastNoteVi = "Đồng âm ㄌㄢˊ: 「藍」 (bộ Thảo 艹) màu xanh lam; 「籃」 (bộ Trúc 竹) cái giỏ."
        ),
        PictureMatchItem(
            id = "pm_g2_l3_3", lessonId = "g2_l3", targetChar = "白", targetZhuyin = "ㄅㄞˊ",
            correct = PictureChoice("pm_g2_l3_3_c", "⚪", "白色", "ㄅㄞˊ ㄙㄜˋ", "Màu trắng"),
            distractor = PictureChoice("pm_g2_l3_3_d", "💯", "一百", "ㄧˋ ㄅㄞˇ", "Một trăm"),
            contrastNoteVi = "Khác thanh điệu: 「白」(ㄅㄞˊ thanh 2) trắng; 「百」(ㄅㄞˇ thanh 3) trăm."
        ),
        PictureMatchItem(
            id = "pm_g2_l3_4", lessonId = "g2_l3", targetChar = "黑", targetZhuyin = "ㄏㄟ",
            correct = PictureChoice("pm_g2_l3_4_c", "⚫", "黑色", "ㄏㄟ ㄙㄜˋ", "Màu đen"),
            distractor = PictureChoice("pm_g2_l3_4_d", "🌊", "海水", "ㄏㄞˇ ㄕㄨㄟˇ", "Nước biển"),
            contrastNoteVi = "Phân biệt ㄏㄟ (đen) và ㄏㄞˇ (biển)."
        ),

        // g2_l4: 吃 喝 飯 麵
        PictureMatchItem(
            id = "pm_g2_l4_1", lessonId = "g2_l4", targetChar = "吃", targetZhuyin = "ㄔ",
            correct = PictureChoice("pm_g2_l4_1_c", "🍽️", "吃飯", "ㄔ ㄈㄢˋ", "Ăn cơm"),
            distractor = PictureChoice("pm_g2_l4_1_d", "🦆", "池塘", "ㄔˊ ㄊㄤˊ", "Ao hồ"),
            contrastNoteVi = "Khác thanh điệu: 「吃」(ㄔ thanh 1) ăn; 「池」(ㄔˊ thanh 2) cái ao."
        ),
        PictureMatchItem(
            id = "pm_g2_l4_2", lessonId = "g2_l4", targetChar = "喝", targetZhuyin = "ㄏㄜ",
            correct = PictureChoice("pm_g2_l4_2_c", "🥤", "喝茶", "ㄏㄜ ㄔㄚˊ", "Uống trà"),
            distractor = PictureChoice("pm_g2_l4_2_d", "🏞️", "小河", "ㄒㄧㄠˇ ㄏㄜˊ", "Dòng sông nhỏ"),
            contrastNoteVi = "Khác thanh điệu: 「喝」(ㄏㄜ thanh 1) uống; 「河」(ㄏㄜˊ thanh 2) sông."
        ),
        PictureMatchItem(
            id = "pm_g2_l4_3", lessonId = "g2_l4", targetChar = "飯", targetZhuyin = "ㄈㄢˋ",
            correct = PictureChoice("pm_g2_l4_3_c", "🍚", "白飯", "ㄅㄞˊ ㄈㄢˋ", "Cơm trắng"),
            distractor = PictureChoice("pm_g2_l4_3_d", "⛵", "帆船", "ㄈㄢ ㄔㄨㄢˊ", "Thuyền buồm"),
            contrastNoteVi = "Khác thanh điệu: 「飯」(ㄈㄢˋ thanh 4) cơm; 「帆」(ㄈㄢ thanh 1) cánh buồm."
        ),
        PictureMatchItem(
            id = "pm_g2_l4_4", lessonId = "g2_l4", targetChar = "麵", targetZhuyin = "ㄇㄧㄢˋ",
            correct = PictureChoice("pm_g2_l4_4_c", "🍜", "牛肉麵", "ㄋㄧㄡˊ ㄖㄡˋ ㄇㄧㄢˋ", "Mì bò Đài Loan"),
            distractor = PictureChoice("pm_g2_l4_4_d", "🍞", "吐司", "ㄊㄨˇ ㄙ", "Bánh mì lát"),
            contrastNoteVi = "「麵」 là mì sợi; ở Đài Loan 「麵包」 mới là bánh mì."
        ),

        // g2_l5: 茶 奶 冰 甜
        PictureMatchItem(
            id = "pm_g2_l5_1", lessonId = "g2_l5", targetChar = "茶", targetZhuyin = "ㄔㄚˊ",
            correct = PictureChoice("pm_g2_l5_1_c", "🍵", "熱茶", "ㄖㄜˋ ㄔㄚˊ", "Trà nóng"),
            distractor = PictureChoice("pm_g2_l5_1_d", "🍴", "叉子", "ㄔㄚ ˙ㄗ", "Cái nĩa"),
            contrastNoteVi = "Khác thanh điệu: 「茶」(ㄔㄚˊ thanh 2) trà; 「叉」(ㄔㄚ thanh 1) cái nĩa."
        ),
        PictureMatchItem(
            id = "pm_g2_l5_2", lessonId = "g2_l5", targetChar = "奶", targetZhuyin = "ㄋㄞˇ",
            correct = PictureChoice("pm_g2_l5_2_c", "🧋", "珍珠奶茶", "ㄓㄣ ㄓㄨ ㄋㄞˇ ㄔㄚˊ", "Trà sữa trân châu"),
            distractor = PictureChoice("pm_g2_l5_2_d", "👵", "奶奶", "ㄋㄞˇ ˙ㄋㄞ", "Bà nội"),
            contrastNoteVi = "Cùng chữ 「奶」! Ghép 「茶」 thành trà sữa, lặp đôi 「奶奶」 là bà nội."
        ),
        PictureMatchItem(
            id = "pm_g2_l5_3", lessonId = "g2_l5", targetChar = "冰", targetZhuyin = "ㄅㄧㄥ",
            correct = PictureChoice("pm_g2_l5_3_c", "🧊", "冰塊", "ㄅㄧㄥ ㄎㄨㄞˋ", "Đá viên"),
            distractor = PictureChoice("pm_g2_l5_3_d", "🍪", "餅乾", "ㄅㄧㄥˇ ㄍㄢ", "Bánh quy"),
            contrastNoteVi = "Khác thanh điệu: 「冰」(ㄅㄧㄥ thanh 1) đá lạnh; 「餅」(ㄅㄧㄥˇ thanh 3) bánh."
        ),
        PictureMatchItem(
            id = "pm_g2_l5_4", lessonId = "g2_l5", targetChar = "甜", targetZhuyin = "ㄊㄧㄢˊ",
            correct = PictureChoice("pm_g2_l5_4_c", "🍬", "甜點", "ㄊㄧㄢˊ ㄉㄧㄢˇ", "Kẹo / Đồ ngọt"),
            distractor = PictureChoice("pm_g2_l5_4_d", "🌾", "稻田", "ㄉㄠˋ ㄊㄧㄢˊ", "Ruộng lúa"),
            contrastNoteVi = "Đồng âm ㄊㄧㄢˊ: 「甜」 là vị ngọt; 「田」 là cánh đồng ruộng."
        ),

        // g2_l6: 菜 果 瓜 豆
        PictureMatchItem(
            id = "pm_g2_l6_1", lessonId = "g2_l6", targetChar = "菜", targetZhuyin = "ㄘㄞˋ",
            correct = PictureChoice("pm_g2_l6_1_c", "🥬", "青菜", "ㄑㄧㄥ ㄘㄞˋ", "Rau xanh"),
            distractor = PictureChoice("pm_g2_l6_1_d", "🌈", "彩色", "ㄘㄞˇ ㄙㄜˋ", "Nhiều màu sắc"),
            contrastNoteVi = "Khác thanh điệu: 「菜」(ㄘㄞˋ thanh 4) rau; 「彩」(ㄘㄞˇ thanh 3) màu sắc."
        ),
        PictureMatchItem(
            id = "pm_g2_l6_2", lessonId = "g2_l6", targetChar = "果", targetZhuyin = "ㄍㄨㄛˇ",
            correct = PictureChoice("pm_g2_l6_2_c", "🍎", "水果", "ㄕㄨㄟˇ ㄍㄨㄛˇ", "Trái cây"),
            distractor = PictureChoice("pm_g2_l6_2_d", "🍲", "火鍋", "ㄏㄨㄛˇ ㄍㄨㄛ", "Lẩu nóng"),
            contrastNoteVi = "Khác thanh điệu: 「果」(ㄍㄨㄛˇ thanh 3) quả; 「鍋」(ㄍㄨㄛ thanh 1) nồi lẩu."
        ),
        PictureMatchItem(
            id = "pm_g2_l6_3", lessonId = "g2_l6", targetChar = "瓜", targetZhuyin = "ㄍㄨㄚ",
            correct = PictureChoice("pm_g2_l6_3_c", "🍉", "西瓜", "ㄒㄧ ㄍㄨㄚ", "Dưa hấu"),
            distractor = PictureChoice("pm_g2_l6_3_d", "🌬️", "刮風", "ㄍㄨㄚ ㄈㄥ", "Gió thổi"),
            contrastNoteVi = "Đồng âm ㄍㄨㄚ: 「瓜」 là dưa; 「刮」 trong 刮風 là thổi mạnh."
        ),
        PictureMatchItem(
            id = "pm_g2_l6_4", lessonId = "g2_l6", targetChar = "豆", targetZhuyin = "ㄉㄡˋ",
            correct = PictureChoice("pm_g2_l6_4_c", "🫘", "紅豆", "ㄏㄨㄥˊ ㄉㄡˋ", "Đậu đỏ"),
            distractor = PictureChoice("pm_g2_l6_4_d", "🌟", "北斗星", "ㄅㄟˇ ㄉㄡˇ ㄒㄧㄥ", "Chòm sao Bắc Đẩu"),
            contrastNoteVi = "Gần âm ㄉㄡ: 「豆」(ㄉㄡˋ thanh 4) hạt đậu; 「斗」(ㄉㄡˇ thanh 3) cái đấu."
        ),

        // g2_l7: 今 明 昨 午
        PictureMatchItem(
            id = "pm_g2_l7_1", lessonId = "g2_l7", targetChar = "今", targetZhuyin = "ㄐㄧㄣ",
            correct = PictureChoice("pm_g2_l7_1_c", "📅", "今天", "ㄐㄧㄣ ㄊㄧㄢ", "Hôm nay"),
            distractor = PictureChoice("pm_g2_l7_1_d", "🥇", "黃金", "ㄏㄨㄤˊ ㄐㄧㄣ", "Vàng ròng"),
            contrastNoteVi = "Đồng âm ㄐㄧㄣ: 「今」 là hôm nay; 「金」 là vàng/kim loại."
        ),
        PictureMatchItem(
            id = "pm_g2_l7_2", lessonId = "g2_l7", targetChar = "明", targetZhuyin = "ㄇㄧㄥˊ",
            correct = PictureChoice("pm_g2_l7_2_c", "🌄", "明天", "ㄇㄧㄥˊ ㄊㄧㄢ", "Ngày mai"),
            distractor = PictureChoice("pm_g2_l7_2_d", "🏷️", "名字", "ㄇㄧㄥˊ ˙ㄗ", "Tên gọi"),
            contrastNoteVi = "Đồng âm ㄇㄧㄥˊ: 「明」 (日+月) là sáng/mai; 「名」 là tên."
        ),
        PictureMatchItem(
            id = "pm_g2_l7_3", lessonId = "g2_l7", targetChar = "昨", targetZhuyin = "ㄗㄨㄛˊ",
            correct = PictureChoice("pm_g2_l7_3_c", "⏮️", "昨天", "ㄗㄨㄛˊ ㄊㄧㄢ", "Hôm qua"),
            distractor = PictureChoice("pm_g2_l7_3_d", "🪑", "坐下", "ㄗㄨㄛˋ ㄒㄧㄚˋ", "Ngồi xuống"),
            contrastNoteVi = "Khác thanh điệu: 「昨」(ㄗㄨㄛˊ thanh 2) hôm qua; 「坐」(ㄗㄨㄛˋ thanh 4) ngồi."
        ),
        PictureMatchItem(
            id = "pm_g2_l7_4", lessonId = "g2_l7", targetChar = "午", targetZhuyin = "ㄨˇ",
            correct = PictureChoice("pm_g2_l7_4_c", "🕛", "中午", "ㄓㄨㄥ ㄨˇ", "Buổi trưa"),
            distractor = PictureChoice("pm_g2_l7_4_d", "5️⃣", "數字五", "ㄕㄨˋ ㄗˋ ㄨˇ", "Số năm"),
            contrastNoteVi = "Đồng âm ㄨˇ: 「午」 là buổi trưa (12 giờ); 「五」 là số 5."
        ),

        // g2_l8: 點 分 年 週
        PictureMatchItem(
            id = "pm_g2_l8_1", lessonId = "g2_l8", targetChar = "點", targetZhuyin = "ㄉㄧㄢˇ",
            correct = PictureChoice("pm_g2_l8_1_c", "⏰", "八點", "ㄅㄚ ㄉㄧㄢˇ", "Tám giờ"),
            distractor = PictureChoice("pm_g2_l8_1_d", "🏪", "商店", "ㄕㄤ ㄉㄧㄢˋ", "Cửa hàng"),
            contrastNoteVi = "Khác thanh điệu: 「點」(ㄉㄧㄢˇ thanh 3) giờ/chấm; 「店」(ㄉㄧㄢˋ thanh 4) cửa tiệm."
        ),
        PictureMatchItem(
            id = "pm_g2_l8_2", lessonId = "g2_l8", targetChar = "分", targetZhuyin = "ㄈㄣ",
            correct = PictureChoice("pm_g2_l8_2_c", "⏱️", "十分鐘", "ㄕˊ ㄈㄣ ㄓㄨㄥ", "Mười phút"),
            distractor = PictureChoice("pm_g2_l8_2_d", "🐝", "蜜蜂", "ㄇㄧˋ ㄈㄥ", "Con ong"),
            contrastNoteVi = "Đuôi ㄣ vs ㄥ: 「分」(ㄈㄣ) là phút; 「蜂」(ㄈㄥ) là con ong."
        ),
        PictureMatchItem(
            id = "pm_g2_l8_3", lessonId = "g2_l8", targetChar = "年", targetZhuyin = "ㄋㄧㄢˊ",
            correct = PictureChoice("pm_g2_l8_3_c", "🧧", "新年", "ㄒㄧㄣ ㄋㄧㄢˊ", "Năm mới"),
            distractor = PictureChoice("pm_g2_l8_3_d", "🐮", "小牛", "ㄒㄧㄠˇ ㄋㄧㄡˊ", "Bê con"),
            contrastNoteVi = "Cẩn thận nhầm vần: 「年」(ㄋㄧㄢˊ) năm; 「牛」(ㄋㄧㄡˊ) bò."
        ),
        PictureMatchItem(
            id = "pm_g2_l8_4", lessonId = "g2_l8", targetChar = "週", targetZhuyin = "ㄓㄡ",
            correct = PictureChoice("pm_g2_l8_4_c", "🗓️", "週末", "ㄓㄡ ㄇㄛˋ", "Cuối tuần"),
            distractor = PictureChoice("pm_g2_l8_4_d", "🥣", "白粥", "ㄅㄞˊ ㄓㄡ", "Cháo trắng"),
            contrastNoteVi = "Đồng âm ㄓㄡ: 「週」 là tuần lễ; 「粥」 là món cháo."
        ),

        // g2_l9: 風 雨 雲 晴
        PictureMatchItem(
            id = "pm_g2_l9_1", lessonId = "g2_l9", targetChar = "風", targetZhuyin = "ㄈㄥ",
            correct = PictureChoice("pm_g2_l9_1_c", "🌬️", "大風", "ㄉㄚˋ ㄈㄥ", "Gió lớn"),
            distractor = PictureChoice("pm_g2_l9_1_d", "🐝", "蜜蜂", "ㄇㄧˋ ㄈㄥ", "Con ong mật"),
            contrastNoteVi = "Đồng âm ㄈㄥ: 「風」 là gió; 「蜂」 là con ong."
        ),
        PictureMatchItem(
            id = "pm_g2_l9_2", lessonId = "g2_l9", targetChar = "雨", targetZhuyin = "ㄩˇ",
            correct = PictureChoice("pm_g2_l9_2_c", "🌧️", "下雨", "ㄒㄧㄚˋ ㄩˇ", "Trời mưa"),
            distractor = PictureChoice("pm_g2_l9_2_d", "🌽", "玉米", "ㄩˋ ㄇㄧˇ", "Bắp ngô"),
            contrastNoteVi = "Gần âm ㄩ: 「雨」(ㄩˇ thanh 3) mưa; 「玉」(ㄩˋ thanh 4) ngô/ngọc."
        ),
        PictureMatchItem(
            id = "pm_g2_l9_3", lessonId = "g2_l9", targetChar = "雲", targetZhuyin = "ㄩㄣˊ",
            correct = PictureChoice("pm_g2_l9_3_c", "☁️", "白雲", "ㄅㄞˊ ㄩㄣˊ", "Mây trắng"),
            distractor = PictureChoice("pm_g2_l9_3_d", "🏃", "運動", "ㄩㄣˋ ㄉㄨㄥˋ", "Vận động / thể thao"),
            contrastNoteVi = "Khác thanh điệu: 「雲」(ㄩㄣˊ thanh 2) mây; 「運」(ㄩㄣˋ thanh 4) vận động."
        ),
        PictureMatchItem(
            id = "pm_g2_l9_4", lessonId = "g2_l9", targetChar = "晴", targetZhuyin = "ㄑㄧㄥˊ",
            correct = PictureChoice("pm_g2_l9_4_c", "☀️", "晴天", "ㄑㄧㄥˊ ㄊㄧㄢ", "Trời nắng"),
            distractor = PictureChoice("pm_g2_l9_4_d", "🐸", "青蛙", "ㄑㄧㄥ ㄨㄚ", "Con ếch"),
            contrastNoteVi = "「晴」(ㄑㄧㄥˊ) có bộ Nhật 日 = trời nắng; 「青」(ㄑㄧㄥ) là màu xanh."
        ),

        // g2_l10: 眼 耳 看 聽
        PictureMatchItem(
            id = "pm_g2_l10_1", lessonId = "g2_l10", targetChar = "眼", targetZhuyin = "ㄧㄢˇ",
            correct = PictureChoice("pm_g2_l10_1_c", "👁️", "眼睛", "ㄧㄢˇ ㄐㄧㄥ", "Đôi mắt"),
            distractor = PictureChoice("pm_g2_l10_1_d", "🧂", "海鹽", "ㄏㄞˇ ㄧㄢˊ", "Muối biển"),
            contrastNoteVi = "Khác thanh điệu: 「眼」(ㄧㄢˇ thanh 3) mắt; 「鹽」(ㄧㄢˊ thanh 2) muối."
        ),
        PictureMatchItem(
            id = "pm_g2_l10_2", lessonId = "g2_l10", targetChar = "耳", targetZhuyin = "ㄦˇ",
            correct = PictureChoice("pm_g2_l10_2_c", "👂", "耳朵", "ㄦˇ ㄉㄨㄛ", "Đôi tai"),
            distractor = PictureChoice("pm_g2_l10_2_d", "2️⃣", "數字二", "ㄕㄨˋ ㄗˋ ㄦˋ", "Số hai"),
            contrastNoteVi = "Gần âm ㄦ: 「耳」(ㄦˇ thanh 3) tai; 「二」(ㄦˋ thanh 4) số 2."
        ),
        PictureMatchItem(
            id = "pm_g2_l10_3", lessonId = "g2_l10", targetChar = "看", targetZhuyin = "ㄎㄢˋ",
            correct = PictureChoice("pm_g2_l10_3_c", "🔭", "看遠方", "ㄎㄢˋ ㄩㄢˇ ㄈㄤ", "Nhìn xa"),
            distractor = PictureChoice("pm_g2_l10_3_d", "🎧", "聽音樂", "ㄊㄧㄥ ㄧㄣ ㄩㄝˋ", "Nghe nhạc"),
            contrastNoteVi = "Phân biệt giác quan: 「看」(ㄎㄢˋ) dùng mắt để nhìn; 「聽」(ㄊㄧㄥ) dùng tai để nghe."
        ),
        PictureMatchItem(
            id = "pm_g2_l10_4", lessonId = "g2_l10", targetChar = "聽", targetZhuyin = "ㄊㄧㄥ",
            correct = PictureChoice("pm_g2_l10_4_c", "🎧", "專心聽", "ㄓㄨㄢ ㄒㄧㄣ ㄊㄧㄥ", "Chăm chú nghe"),
            distractor = PictureChoice("pm_g2_l10_4_d", "🛑", "紅燈停", "ㄏㄨㄥˊ ㄉㄥ ㄊㄧㄥˊ", "Đèn đỏ dừng lại"),
            contrastNoteVi = "Khác thanh điệu: 「聽」(ㄊㄧㄥ thanh 1) nghe; 「停」(ㄊㄧㄥˊ thanh 2) dừng lại."
        )
    )

    val byLessonId: Map<String, List<PictureMatchItem>> by lazy {
        items.groupBy { it.lessonId }
    }
}
