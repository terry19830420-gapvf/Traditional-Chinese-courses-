package com.example.data

import androidx.compose.runtime.Immutable

@Immutable
data class FillInBlankItem(
    val id: String,
    val lessonId: String,
    val sentenceWithBlank: String,
    val answerChar: String,
    val answerZhuyin: String,
    val answerMeaningVi: String,
    val distractors: List<Triple<String, String, String>>, // char, zhuyin, meaningVi
    val hintVi: String,
    val fullSentenceVi: String
) {
    val fullSentenceZh: String
        get() = sentenceWithBlank.replace("□", answerChar)
}

/**
 * Curated Taiwan Traditional Chinese fill-in-the-blank questions for Grades 1–3 (30 lessons × 2 = 60 items).
 * Each target character belongs to its lesson, and distractors share the same grammatical category.
 */
object FillInBlankGrade1To3Data {
    val items: List<FillInBlankItem> = listOf(
        // Grade 1
        FillInBlankItem(
            id = "g1_l1_fb1", lessonId = "g1_l1",
            sentenceWithBlank = "□、二、三，我們開始跑步。",
            answerChar = "一", answerZhuyin = "ㄧ", answerMeaningVi = "Số một (1)",
            distractors = listOf(Triple("五", "ㄨˇ", "Số năm"), Triple("十", "ㄕˊ", "Số mười"), Triple("八", "ㄅㄚ", "Số tám")),
            hintVi = "___, hai, ba, chúng ta bắt đầu chạy.",
            fullSentenceVi = "Một, hai, ba, chúng ta bắt đầu chạy."
        ),
        FillInBlankItem(
            id = "g1_l1_fb2", lessonId = "g1_l1",
            sentenceWithBlank = "星期□我有中文課，就是星期三的隔天。",
            answerChar = "四", answerZhuyin = "ㄙˋ", answerMeaningVi = "Số bốn (4)",
            distractors = listOf(Triple("一", "ㄧ", "Số một"), Triple("二", "ㄦˋ", "Số hai"), Triple("六", "ㄌㄧㄡˋ", "Số sáu")),
            hintVi = "Thứ ___ (ngay sau thứ Tư) tôi có tiết tiếng Trung.",
            fullSentenceVi = "Thứ Năm tôi có tiết tiếng Trung, tức là ngày sau thứ Tư."
        ),
        FillInBlankItem(
            id = "g1_l2_fb1", lessonId = "g1_l2",
            sentenceWithBlank = "一隻手有□根手指頭。",
            answerChar = "五", answerZhuyin = "ㄨˇ", answerMeaningVi = "Số năm (5)",
            distractors = listOf(Triple("三", "ㄙㄢ", "Số ba"), Triple("八", "ㄅㄚ", "Số tám"), Triple("十", "ㄕˊ", "Số mười")),
            hintVi = "Một bàn tay có ___ ngón tay.",
            fullSentenceVi = "Một bàn tay có năm ngón tay."
        ),
        FillInBlankItem(
            id = "g1_l2_fb2", lessonId = "g1_l2",
            sentenceWithBlank = "兩隻手加起來有□根手指頭。",
            answerChar = "十", answerZhuyin = "ㄕˊ", answerMeaningVi = "Số mười (10)",
            distractors = listOf(Triple("六", "ㄌㄧㄡˋ", "Số sáu"), Triple("八", "ㄅㄚ", "Số tám"), Triple("四", "ㄙˋ", "Số bốn")),
            hintVi = "Hai bàn tay cộng lại có ___ ngón tay.",
            fullSentenceVi = "Hai bàn tay cộng lại có mười ngón tay."
        ),
        FillInBlankItem(
            id = "g1_l3_fb1", lessonId = "g1_l3",
            sentenceWithBlank = "大象的耳朵很大，老鼠的耳朵很□。",
            answerChar = "小", answerZhuyin = "ㄒㄧㄠˇ", answerMeaningVi = "Nhỏ",
            distractors = listOf(Triple("長", "ㄔㄤˊ", "Dài"), Triple("高", "ㄍㄠ", "Cao"), Triple("甜", "ㄊㄧㄢˊ", "Ngọt")),
            hintVi = "Tai voi rất to, tai chuột rất ___.",
            fullSentenceVi = "Tai voi rất to, tai chuột rất nhỏ."
        ),
        FillInBlankItem(
            id = "g1_l3_fb2", lessonId = "g1_l3",
            sentenceWithBlank = "公園裡有很多大□在散步。",
            answerChar = "人", answerZhuyin = "ㄖㄣˊ", answerMeaningVi = "Người",
            distractors = listOf(Triple("鳥", "ㄋㄧㄠˇ", "Chim"), Triple("山", "ㄕㄢ", "Núi"), Triple("水", "ㄕㄨㄟˇ", "Nước")),
            hintVi = "Trong công viên có nhiều ___ lớn đang đi dạo.",
            fullSentenceVi = "Trong công viên có nhiều người lớn đang đi dạo."
        ),
        FillInBlankItem(
            id = "g1_l4_fb1", lessonId = "g1_l4",
            sentenceWithBlank = "放學以後，我想趕快回□。",
            answerChar = "家", answerZhuyin = "ㄐㄧㄚ", answerMeaningVi = "Nhà",
            distractors = listOf(Triple("雲", "ㄩㄣˊ", "Mây"), Triple("草", "ㄘㄠˇ", "Cỏ"), Triple("筆", "ㄅㄧˇ", "Bút")),
            hintVi = "Sau khi tan học, tôi muốn mau về ___.",
            fullSentenceVi = "Sau khi tan học, tôi muốn mau về nhà."
        ),
        FillInBlankItem(
            id = "g1_l4_fb2", lessonId = "g1_l4",
            sentenceWithBlank = "我最□爸爸和媽媽了！",
            answerChar = "愛", answerZhuyin = "ㄞˋ", answerMeaningVi = "Yêu",
            distractors = listOf(Triple("吃", "ㄔ", "Ăn"), Triple("爬", "ㄆㄚˊ", "Leo trèo"), Triple("跳", "ㄊㄧㄠˋ", "Nhảy")),
            hintVi = "Tôi ___ bố và mẹ nhất!",
            fullSentenceVi = "Tôi yêu bố và mẹ nhất!"
        ),
        FillInBlankItem(
            id = "g1_l5_fb1", lessonId = "g1_l5",
            sentenceWithBlank = "□上好，我們該起床刷牙了。",
            answerChar = "早", answerZhuyin = "ㄗㄠˇ", answerMeaningVi = "Buổi sáng / sớm",
            distractors = listOf(Triple("雨", "ㄩˇ", "Mưa"), Triple("甜", "ㄊㄧㄢˊ", "Ngọt"), Triple("黑", "ㄏㄟ", "Đen")),
            hintVi = "Chào buổi ___, chúng ta nên thức dậy đánh răng rồi.",
            fullSentenceVi = "Chào buổi sáng, chúng ta nên thức dậy đánh răng rồi."
        ),
        FillInBlankItem(
            id = "g1_l5_fb2", lessonId = "g1_l5",
            sentenceWithBlank = "別人幫忙我的時候，我要說「□謝」。",
            answerChar = "謝", answerZhuyin = "ㄒㄧㄝˋ", answerMeaningVi = "Cảm ơn",
            distractors = listOf(Triple("好", "ㄏㄠˇ", "Tốt"), Triple("早", "ㄗㄠˇ", "Sớm"), Triple("你", "ㄋㄧˇ", "Bạn")),
            hintVi = "Khi người khác giúp mình, tôi phải nói 'Cảm ___'.",
            fullSentenceVi = "Khi người khác giúp mình, tôi phải nói 'Cảm ơn'."
        ),
        FillInBlankItem(
            id = "g1_l6_fb1", lessonId = "g1_l6",
            sentenceWithBlank = "你好，我□小明，今年七歲。",
            answerChar = "叫", answerZhuyin = "ㄐㄧㄠˋ", answerMeaningVi = "Tên là / gọi là",
            distractors = listOf(Triple("吃", "ㄔ", "Ăn"), Triple("喝", "ㄏㄜ", "Uống"), Triple("跑", "ㄆㄠˇ", "Chạy")),
            hintVi = "Xin chào, tôi ___ là Tiểu Minh, năm nay bảy tuổi.",
            fullSentenceVi = "Xin chào, tôi tên là Tiểu Minh, năm nay bảy tuổi."
        ),
        FillInBlankItem(
            id = "g1_l6_fb2", lessonId = "g1_l6",
            sentenceWithBlank = "請問你的□字怎麼寫？",
            answerChar = "名", answerZhuyin = "ㄇㄧㄥˊ", answerMeaningVi = "Tên",
            distractors = listOf(Triple("天", "ㄊㄧㄢ", "Trời"), Triple("水", "ㄕㄨㄟˇ", "Nước"), Triple("花", "ㄏㄨㄚ", "Hoa")),
            hintVi = "Xin hỏi ___ của bạn viết như thế nào?",
            fullSentenceVi = "Xin hỏi tên của bạn viết như thế nào?"
        ),
        FillInBlankItem(
            id = "g1_l7_fb1", lessonId = "g1_l7",
            sentenceWithBlank = "晚上的天空中有一閃一閃的□星。",
            answerChar = "星", answerZhuyin = "ㄒㄧㄥ", answerMeaningVi = "Ngôi sao",
            distractors = listOf(Triple("火", "ㄏㄨㄛˇ", "Lửa"), Triple("草", "ㄘㄠˇ", "Cỏ"), Triple("魚", "ㄩˊ", "Cá")),
            hintVi = "Trên bầu trời buổi tối có những ngôi ___ lấp lánh.",
            fullSentenceVi = "Trên bầu trời buổi tối có những ngôi sao lấp lánh."
        ),
        FillInBlankItem(
            id = "g1_l7_fb2", lessonId = "g1_l7",
            sentenceWithBlank = "中秋節晚上的□亮又圓又大。",
            answerChar = "月", answerZhuyin = "ㄩㄝˋ", answerMeaningVi = "Mặt trăng",
            distractors = listOf(Triple("木", "ㄇㄨˋ", "Gỗ"), Triple("土", "ㄊㄨˇ", "Đất"), Triple("鞋", "ㄒㄧㄝˊ", "Giày")),
            hintVi = "Mặt ___ tối Trung thu vừa tròn vừa to.",
            fullSentenceVi = "Mặt trăng tối Trung thu vừa tròn vừa to."
        ),
        FillInBlankItem(
            id = "g1_l8_fb1", lessonId = "g1_l8",
            sentenceWithBlank = "渴了就要多喝□，對身體很好。",
            answerChar = "水", answerZhuyin = "ㄕㄨㄟˇ", answerMeaningVi = "Nước",
            distractors = listOf(Triple("火", "ㄏㄨㄛˇ", "Lửa"), Triple("土", "ㄊㄨˇ", "Đất"), Triple("木", "ㄇㄨˋ", "Gỗ")),
            hintVi = "Khát thì nên uống nhiều ___, rất tốt cho sức khỏe.",
            fullSentenceVi = "Khát thì nên uống nhiều nước, rất tốt cho sức khỏe."
        ),
        FillInBlankItem(
            id = "g1_l8_fb2", lessonId = "g1_l8",
            sentenceWithBlank = "我們全家要去阿里□看日出。",
            answerChar = "山", answerZhuyin = "ㄕㄢ", answerMeaningVi = "Núi",
            distractors = listOf(Triple("筆", "ㄅㄧˇ", "Bút"), Triple("茶", "ㄔㄚˊ", "Trà"), Triple("門", "ㄇㄣˊ", "Cửa")),
            hintVi = "Cả nhà tôi sẽ đi ___ A Lý xem bình minh.",
            fullSentenceVi = "Cả nhà tôi sẽ đi núi A Lý xem bình minh."
        ),
        FillInBlankItem(
            id = "g1_l9_fb1", lessonId = "g1_l9",
            sentenceWithBlank = "春天來了，公園裡的□都開了。",
            answerChar = "花", answerZhuyin = "ㄏㄨㄚ", answerMeaningVi = "Hoa",
            distractors = listOf(Triple("石", "ㄕˊ", "Đá"), Triple("水", "ㄕㄨㄟˇ", "Nước"), Triple("雲", "ㄩㄣˊ", "Mây")),
            hintVi = "Mùa xuân đến rồi, ___ trong công viên đều nở rộ.",
            fullSentenceVi = "Mùa xuân đến rồi, hoa trong công viên đều nở rộ."
        ),
        FillInBlankItem(
            id = "g1_l9_fb2", lessonId = "g1_l9",
            sentenceWithBlank = "夏天好熱，我們坐在大□下乘涼。",
            answerChar = "樹", answerZhuyin = "ㄕㄨˋ", answerMeaningVi = "Cây lớn",
            distractors = listOf(Triple("魚", "ㄩˊ", "Cá"), Triple("星", "ㄒㄧㄥ", "Sao"), Triple("火", "ㄏㄨㄛˇ", "Lửa")),
            hintVi = "Mùa hè nóng quá, chúng ta ngồi dưới gốc ___ lớn hóng mát.",
            fullSentenceVi = "Mùa hè nóng quá, chúng ta ngồi dưới gốc cây lớn hóng mát."
        ),
        FillInBlankItem(
            id = "g1_l10_fb1", lessonId = "g1_l10",
            sentenceWithBlank = "清澈的溪水裡有好多小□在游泳。",
            answerChar = "魚", answerZhuyin = "ㄩˊ", answerMeaningVi = "Cá",
            distractors = listOf(Triple("鳥", "ㄋㄧㄠˇ", "Chim"), Triple("馬", "ㄇㄚˇ", "Ngựa"), Triple("貓", "ㄇㄠ", "Mèo")),
            hintVi = "Trong dòng suối trong vắt có rất nhiều chú ___ nhỏ đang bơi.",
            fullSentenceVi = "Trong dòng suối trong vắt có rất nhiều chú cá nhỏ đang bơi."
        ),
        FillInBlankItem(
            id = "g1_l10_fb2", lessonId = "g1_l10",
            sentenceWithBlank = "樹枝上有兩隻小□在快樂地唱歌。",
            answerChar = "鳥", answerZhuyin = "ㄋㄧㄠˇ", answerMeaningVi = "Chim",
            distractors = listOf(Triple("魚", "ㄩˊ", "Cá"), Triple("貓", "ㄇㄠ", "Mèo"), Triple("馬", "ㄇㄚˇ", "Ngựa")),
            hintVi = "Trên cành cây có hai chú ___ nhỏ đang vui vẻ hót.",
            fullSentenceVi = "Trên cành cây có hai chú chim nhỏ đang vui vẻ hót."
        ),

        // Grade 2
        FillInBlankItem(
            id = "g2_l1_fb1", lessonId = "g2_l1",
            sentenceWithBlank = "老□每天在教室裡認真教我們。",
            answerChar = "師", answerZhuyin = "ㄕ", answerMeaningVi = "Giáo viên",
            distractors = listOf(Triple("貓", "ㄇㄠ", "Mèo"), Triple("雲", "ㄩㄣˊ", "Mây"), Triple("茶", "ㄔㄚˊ", "Trà")),
            hintVi = "Thầy/Cô ___ mỗi ngày đều dạy chúng tôi rất tận tâm trong lớp.",
            fullSentenceVi = "Thầy/Cô giáo mỗi ngày đều dạy chúng tôi rất tận tâm trong lớp."
        ),
        FillInBlankItem(
            id = "g2_l1_fb2", lessonId = "g2_l1",
            sentenceWithBlank = "星期一早上，我背書包去學□。",
            answerChar = "校", answerZhuyin = "ㄒㄧㄠˋ", answerMeaningVi = "Trường học",
            distractors = listOf(Triple("飯", "ㄈㄢˋ", "Cơm"), Triple("麵", "ㄇㄧㄢˋ", "Mì"), Triple("雨", "ㄩˇ", "Mưa")),
            hintVi = "Sáng thứ Hai, tôi đeo cặp đi tới ___ học.",
            fullSentenceVi = "Sáng thứ Hai, tôi đeo cặp đi tới trường học."
        ),
        FillInBlankItem(
            id = "g2_l2_fb1", lessonId = "g2_l2",
            sentenceWithBlank = "小安正在練習用鉛筆□國字。",
            answerChar = "寫", answerZhuyin = "ㄒㄧㄝˇ", answerMeaningVi = "Viết",
            distractors = listOf(Triple("吃", "ㄔ", "Ăn"), Triple("喝", "ㄏㄜ", "Uống"), Triple("睡", "ㄕㄨㄟˋ", "Ngủ")),
            hintVi = "Tiểu An đang luyện dùng bút chì ___ chữ Hán.",
            fullSentenceVi = "Tiểu An đang luyện dùng bút chì viết chữ Hán."
        ),
        FillInBlankItem(
            id = "g2_l2_fb2", lessonId = "g2_l2",
            sentenceWithBlank = "睡覺以前，我喜歡在床上看故事□。",
            answerChar = "書", answerZhuyin = "ㄕㄨ", answerMeaningVi = "Sách",
            distractors = listOf(Triple("鞋", "ㄒㄧㄝˊ", "Giày"), Triple("菜", "ㄘㄞˋ", "Rau"), Triple("湯", "ㄊㄤ", "Canh")),
            hintVi = "Trước khi đi ngủ, tôi thích đọc ___ truyện trên giường.",
            fullSentenceVi = "Trước khi đi ngủ, tôi thích đọc sách truyện trên giường."
        ),
        FillInBlankItem(
            id = "g2_l3_fb1", lessonId = "g2_l3",
            sentenceWithBlank = "晴天的時候，天空是□色的。",
            answerChar = "藍", answerZhuyin = "ㄌㄢˊ", answerMeaningVi = "Màu xanh dương",
            distractors = listOf(Triple("黑", "ㄏㄟ", "Đen"), Triple("紅", "ㄏㄨㄥˊ", "Đỏ"), Triple("白", "ㄅㄞˊ", "Trắng")),
            hintVi = "Vào ngày nắng, bầu trời có màu xanh ___.",
            fullSentenceVi = "Vào ngày nắng, bầu trời có màu xanh dương."
        ),
        FillInBlankItem(
            id = "g2_l3_fb2", lessonId = "g2_l3",
            sentenceWithBlank = "冬天下的雪是□色的，非常漂亮。",
            answerChar = "白", answerZhuyin = "ㄅㄞˊ", answerMeaningVi = "Màu trắng",
            distractors = listOf(Triple("黑", "ㄏㄟ", "Đen"), Triple("紅", "ㄏㄨㄥˊ", "Đỏ"), Triple("藍", "ㄌㄢˊ", "Xanh dương")),
            hintVi = "Tuyết rơi mùa đông có màu ___, rất đẹp.",
            fullSentenceVi = "Tuyết rơi mùa đông có màu trắng, rất đẹp."
        ),
        FillInBlankItem(
            id = "g2_l4_fb1", lessonId = "g2_l4",
            sentenceWithBlank = "小妹喜歡□蘋果。",
            answerChar = "吃", answerZhuyin = "ㄔ", answerMeaningVi = "Ăn",
            distractors = listOf(Triple("打", "ㄉㄚˇ", "Đánh / chơi"), Triple("玩", "ㄨㄢˊ", "Chơi"), Triple("爬", "ㄆㄚˊ", "Leo trèo")),
            hintVi = "Em gái thích ___ táo.",
            fullSentenceVi = "Em gái thích ăn táo."
        ),
        FillInBlankItem(
            id = "g2_l4_fb2", lessonId = "g2_l4",
            sentenceWithBlank = "天氣很熱，弟弟想□一杯冰開水。",
            answerChar = "喝", answerZhuyin = "ㄏㄜ", answerMeaningVi = "Uống",
            distractors = listOf(Triple("寫", "ㄒㄧㄝˇ", "Viết"), Triple("看", "ㄎㄢˋ", "Xem"), Triple("跑", "ㄆㄠˇ", "Chạy")),
            hintVi = "Trời nóng quá, em trai muốn ___ một ly nước đá.",
            fullSentenceVi = "Trời nóng quá, em trai muốn uống một ly nước đá."
        ),
        FillInBlankItem(
            id = "g2_l5_fb1", lessonId = "g2_l5",
            sentenceWithBlank = "台灣非常有名的飲料是珍珠奶□。",
            answerChar = "茶", answerZhuyin = "ㄔㄚˊ", answerMeaningVi = "Trà",
            distractors = listOf(Triple("飯", "ㄈㄢˋ", "Cơm"), Triple("麵", "ㄇㄧㄢˋ", "Mì"), Triple("菜", "ㄘㄞˋ", "Rau")),
            hintVi = "Thức uống rất nổi tiếng của Đài Loan là ___ sữa trân châu.",
            fullSentenceVi = "Thức uống rất nổi tiếng của Đài Loan là trà sữa trân châu."
        ),
        FillInBlankItem(
            id = "g2_l5_fb2", lessonId = "g2_l5",
            sentenceWithBlank = "這個芒果非常□，大家都愛吃。",
            answerChar = "甜", answerZhuyin = "ㄊㄧㄢˊ", answerMeaningVi = "Ngọt",
            distractors = listOf(Triple("辣", "ㄌㄚˋ", "Cay"), Triple("苦", "ㄎㄨˇ", "Đắng"), Triple("貴", "ㄍㄨㄟˋ", "Đắt")),
            hintVi = "Quả xoài này rất ___, ai cũng thích ăn.",
            fullSentenceVi = "Quả xoài này rất ngọt, ai cũng thích ăn."
        ),
        FillInBlankItem(
            id = "g2_l6_fb1", lessonId = "g2_l6",
            sentenceWithBlank = "早餐我喝了一杯熱□漿配油條。",
            answerChar = "豆", answerZhuyin = "ㄉㄡˋ", answerMeaningVi = "Đậu",
            distractors = listOf(Triple("瓜", "ㄍㄨㄚ", "Dưa"), Triple("菜", "ㄘㄞˋ", "Rau"), Triple("茶", "ㄔㄚˊ", "Trà")),
            hintVi = "Bữa sáng tôi uống một ly sữa ___ nóng ăn kèm quẩy.",
            fullSentenceVi = "Bữa sáng tôi uống một ly sữa đậu nành nóng ăn kèm quẩy."
        ),
        FillInBlankItem(
            id = "g2_l6_fb2", lessonId = "g2_l6",
            sentenceWithBlank = "夏天吃冰涼的西□最消暑了。",
            answerChar = "瓜", answerZhuyin = "ㄍㄨㄚ", answerMeaningVi = "Dưa",
            distractors = listOf(Triple("豆", "ㄉㄡˋ", "Đậu"), Triple("飯", "ㄈㄢˋ", "Cơm"), Triple("麵", "ㄇㄧㄢˋ", "Mì")),
            hintVi = "Mùa hè ăn dưa ___ mát lạnh là giải nhiệt nhất.",
            fullSentenceVi = "Mùa hè ăn dưa hấu mát lạnh là giải nhiệt nhất."
        ),
        FillInBlankItem(
            id = "g2_l7_fb1", lessonId = "g2_l7",
            sentenceWithBlank = "□天我去圖書館借書，今天要還書。",
            answerChar = "昨", answerZhuyin = "ㄗㄨㄛˊ", answerMeaningVi = "Hôm qua",
            distractors = listOf(Triple("明", "ㄇㄧㄥˊ", "Ngày mai"), Triple("今", "ㄐㄧㄣ", "Hôm nay"), Triple("午", "ㄨˇ", "Buổi trưa")),
            hintVi = "Hôm ___ tôi đi thư viện mượn sách, hôm nay phải trả.",
            fullSentenceVi = "Hôm qua tôi đi thư viện mượn sách, hôm nay phải trả."
        ),
        FillInBlankItem(
            id = "g2_l7_fb2", lessonId = "g2_l7",
            sentenceWithBlank = "今天星期六，□天就是星期日了。",
            answerChar = "明", answerZhuyin = "ㄇㄧㄥˊ", answerMeaningVi = "Ngày mai",
            distractors = listOf(Triple("昨", "ㄗㄨㄛˊ", "Hôm qua"), Triple("今", "ㄐㄧㄣ", "Hôm nay"), Triple("早", "ㄗㄠˇ", "Buổi sáng")),
            hintVi = "Hôm nay thứ Bảy, ngày ___ là Chủ nhật rồi.",
            fullSentenceVi = "Hôm nay thứ Bảy, ngày mai là Chủ nhật rồi."
        ),
        FillInBlankItem(
            id = "g2_l8_fb1", lessonId = "g2_l8",
            sentenceWithBlank = "現在是早上七□三十分，該出門了。",
            answerChar = "點", answerZhuyin = "ㄉㄧㄢˇ", answerMeaningVi = "Giờ",
            distractors = listOf(Triple("年", "ㄋㄧㄢˊ", "Năm"), Triple("週", "ㄓㄡ", "Tuần"), Triple("月", "ㄩㄝˋ", "Tháng")),
            hintVi = "Bây giờ là bảy ___ ba mươi phút sáng, đến lúc ra ngoài rồi.",
            fullSentenceVi = "Bây giờ là bảy giờ ba mươi phút sáng, đến lúc ra ngoài rồi."
        ),
        FillInBlankItem(
            id = "g2_l8_fb2", lessonId = "g2_l8",
            sentenceWithBlank = "一小時有六十□鐘。",
            answerChar = "分", answerZhuyin = "ㄈㄣ", answerMeaningVi = "Phút",
            distractors = listOf(Triple("點", "ㄉㄧㄢˇ", "Giờ"), Triple("年", "ㄋㄧㄢˊ", "Năm"), Triple("天", "ㄊㄧㄢ", "Ngày")),
            hintVi = "Một giờ có sáu mươi ___.",
            fullSentenceVi = "Một giờ có sáu mươi phút."
        ),
        FillInBlankItem(
            id = "g2_l9_fb1", lessonId = "g2_l9",
            sentenceWithBlank = "外面正在下□，記得帶雨傘出門。",
            answerChar = "雨", answerZhuyin = "ㄩˇ", answerMeaningVi = "Mưa",
            distractors = listOf(Triple("風", "ㄈㄥ", "Gió"), Triple("雲", "ㄩㄣˊ", "Mây"), Triple("晴", "ㄑㄧㄥˊ", "Nắng")),
            hintVi = "Bên ngoài trời đang ___, nhớ mang ô khi ra ngoài.",
            fullSentenceVi = "Bên ngoài trời đang mưa, nhớ mang ô khi ra ngoài."
        ),
        FillInBlankItem(
            id = "g2_l9_fb2", lessonId = "g2_l9",
            sentenceWithBlank = "今天的□很大，把落葉吹得到處都是。",
            answerChar = "風", answerZhuyin = "ㄈㄥ", answerMeaningVi = "Gió",
            distractors = listOf(Triple("雨", "ㄩˇ", "Mưa"), Triple("晴", "ㄑㄧㄥˊ", "Nắng"), Triple("花", "ㄏㄨㄚ", "Hoa")),
            hintVi = "Hôm nay ___ thổi rất mạnh, cuốn lá rụng bay khắp nơi.",
            fullSentenceVi = "Hôm nay gió rất mạnh, cuốn lá rụng bay khắp nơi."
        ),
        FillInBlankItem(
            id = "g2_l10_fb1", lessonId = "g2_l10",
            sentenceWithBlank = "上課要專心□老師說話。",
            answerChar = "聽", answerZhuyin = "ㄊㄧㄥ", answerMeaningVi = "Nghe",
            distractors = listOf(Triple("吃", "ㄔ", "Ăn"), Triple("寫", "ㄒㄧㄝˇ", "Viết"), Triple("穿", "ㄔㄨㄢ", "Mặc")),
            hintVi = "Trong giờ học phải tập trung ___ thầy cô giảng bài.",
            fullSentenceVi = "Trong giờ học phải tập trung nghe thầy cô giảng bài."
        ),
        FillInBlankItem(
            id = "g2_l10_fb2", lessonId = "g2_l10",
            sentenceWithBlank = "用□睛看書時要保持適當距離。",
            answerChar = "眼", answerZhuyin = "ㄧㄢˇ", answerMeaningVi = "Mắt",
            distractors = listOf(Triple("耳", "ㄦˇ", "Tai"), Triple("口", "ㄎㄡˇ", "Miệng"), Triple("手", "ㄕㄡˇ", "Tay")),
            hintVi = "Khi dùng ___ đọc sách cần giữ khoảng cách hợp lý.",
            fullSentenceVi = "Khi dùng mắt đọc sách cần giữ khoảng cách hợp lý."
        ),

        // Grade 3
        FillInBlankItem(
            id = "g3_l1_fb1", lessonId = "g3_l1",
            sentenceWithBlank = "我們到公車□牌等車回家。",
            answerChar = "站", answerZhuyin = "ㄓㄢˋ", answerMeaningVi = "Trạm / bến",
            distractors = listOf(Triple("船", "ㄔㄨㄢˊ", "Thuyền"), Triple("店", "ㄉㄧㄢˋ", "Cửa hàng"), Triple("門", "ㄇㄣˊ", "Cửa")),
            hintVi = "Chúng ta đến ___ xe buýt chờ xe về nhà.",
            fullSentenceVi = "Chúng ta đến trạm xe buýt chờ xe về nhà."
        ),
        FillInBlankItem(
            id = "g3_l1_fb2", lessonId = "g3_l1",
            sentenceWithBlank = "過馬□的時候要看紅綠燈。",
            answerChar = "路", answerZhuyin = "ㄌㄨˋ", answerMeaningVi = "Đường",
            distractors = listOf(Triple("船", "ㄔㄨㄢˊ", "Thuyền"), Triple("車", "ㄔㄜ", "Xe"), Triple("帽", "ㄇㄠˋ", "Mũ")),
            hintVi = "Khi sang ___ phải nhìn đèn giao thông.",
            fullSentenceVi = "Khi sang đường phải nhìn đèn giao thông."
        ),
        FillInBlankItem(
            id = "g3_l2_fb1", lessonId = "g3_l2",
            sentenceWithBlank = "台灣人寫字時大多用□手拿筆。",
            answerChar = "右", answerZhuyin = "ㄧㄡˋ", answerMeaningVi = "Bên phải",
            distractors = listOf(Triple("前", "ㄑㄧㄢˊ", "Trước"), Triple("後", "ㄏㄡˋ", "Sau"), Triple("上", "ㄕㄤˋ", "Trên")),
            hintVi = "Đa số người Đài Loan cầm bút viết chữ bằng tay ___.",
            fullSentenceVi = "Đa số người Đài Loan cầm bút viết chữ bằng tay phải."
        ),
        FillInBlankItem(
            id = "g3_l2_fb2", lessonId = "g3_l2",
            sentenceWithBlank = "請排好隊，不要插隊跑到□面去。",
            answerChar = "前", answerZhuyin = "ㄑㄧㄢˊ", answerMeaningVi = "Phía trước",
            distractors = listOf(Triple("左", "ㄗㄨㄛˇ", "Bên trái"), Triple("右", "ㄧㄡˋ", "Bên phải"), Triple("裡", "ㄌㄧˇ", "Bên trong")),
            hintVi = "Hãy xếp hàng ngay ngắn, đừng chen lấn lên phía ___.",
            fullSentenceVi = "Hãy xếp hàng ngay ngắn, đừng chen lấn lên phía trước."
        ),
        FillInBlankItem(
            id = "g3_l3_fb1", lessonId = "g3_l3",
            sentenceWithBlank = "快下雨了，趕快把衣服收到屋□。",
            answerChar = "裡", answerZhuyin = "ㄌㄧˇ", answerMeaningVi = "Bên trong",
            distractors = listOf(Triple("外", "ㄨㄞˋ", "Bên ngoài"), Triple("上", "ㄕㄤˋ", "Bên trên"), Triple("下", "ㄒㄧㄚˋ", "Bên dưới")),
            hintVi = "Sắp mưa rồi, mau cất quần áo vào ___ nhà.",
            fullSentenceVi = "Sắp mưa rồi, mau cất quần áo vào trong nhà."
        ),
        FillInBlankItem(
            id = "g3_l3_fb2", lessonId = "g3_l3",
            sentenceWithBlank = "天空的太陽在雲層的□面。",
            answerChar = "上", answerZhuyin = "ㄕㄤˋ", answerMeaningVi = "Bên trên",
            distractors = listOf(Triple("下", "ㄒㄧㄚˋ", "Bên dưới"), Triple("裡", "ㄌㄧˇ", "Bên trong"), Triple("左", "ㄗㄨㄛˇ", "Bên trái")),
            hintVi = "Mặt trời trên bầu trời nằm ở phía ___ lớp mây.",
            fullSentenceVi = "Mặt trời trên bầu trời nằm ở phía trên lớp mây."
        ),
        FillInBlankItem(
            id = "g3_l4_fb1", lessonId = "g3_l4",
            sentenceWithBlank = "空氣有點悶，我們把□戶打開通風。",
            answerChar = "窗", answerZhuyin = "ㄔㄨㄤ", answerMeaningVi = "Cửa sổ",
            distractors = listOf(Triple("廳", "ㄊㄧㄥ", "Phòng khách"), Triple("房", "ㄈㄤˊ", "Phòng"), Triple("鞋", "ㄒㄧㄝˊ", "Giày")),
            hintVi = "Không khí hơi ngột ngạt, mình mở cửa ___ cho thoáng gió.",
            fullSentenceVi = "Không khí hơi ngột ngạt, mình mở cửa sổ cho thoáng gió."
        ),
        FillInBlankItem(
            id = "g3_l4_fb2", lessonId = "g3_l4",
            sentenceWithBlank = "進別人的房間以前，要先敲□。",
            answerChar = "門", answerZhuyin = "ㄇㄣˊ", answerMeaningVi = "Cửa",
            distractors = listOf(Triple("桌", "ㄓㄨㄛ", "Bàn"), Triple("床", "ㄔㄨㄤˊ", "Giường"), Triple("椅", "ㄧˇ", "Ghế")),
            hintVi = "Trước khi vào phòng người khác, phải gõ ___ trước.",
            fullSentenceVi = "Trước khi vào phòng người khác, phải gõ cửa trước."
        ),
        FillInBlankItem(
            id = "g3_l5_fb1", lessonId = "g3_l5",
            sentenceWithBlank = "我想去便利商□買一瓶鮮奶。",
            answerChar = "店", answerZhuyin = "ㄉㄧㄢˋ", answerMeaningVi = "Cửa hàng",
            distractors = listOf(Triple("船", "ㄔㄨㄢˊ", "Thuyền"), Triple("門", "ㄇㄣˊ", "Cửa"), Triple("路", "ㄌㄨˋ", "Đường")),
            hintVi = "Tôi muốn đến cửa ___ tiện lợi mua một chai sữa tươi.",
            fullSentenceVi = "Tôi muốn đến cửa hàng tiện lợi mua một chai sữa tươi."
        ),
        FillInBlankItem(
            id = "g3_l5_fb2", lessonId = "g3_l5",
            sentenceWithBlank = "請問這碗牛肉麵要多少□？",
            answerChar = "錢", answerZhuyin = "ㄑㄧㄢˊ", answerMeaningVi = "Tiền",
            distractors = listOf(Triple("店", "ㄉㄧㄢˋ", "Cửa hàng"), Triple("書", "ㄕㄨ", "Sách"), Triple("水", "ㄕㄨㄟˇ", "Nước")),
            hintVi = "Xin hỏi tô mì bò này bao nhiêu ___?",
            fullSentenceVi = "Xin hỏi tô mì bò này bao nhiêu tiền?"
        ),
        FillInBlankItem(
            id = "g3_l6_fb1", lessonId = "g3_l6",
            sentenceWithBlank = "這件外套要五千元，我覺得太□了。",
            answerChar = "貴", answerZhuyin = "ㄍㄨㄟˋ", answerMeaningVi = "Đắt",
            distractors = listOf(Triple("甜", "ㄊㄧㄢˊ", "Ngọt"), Triple("藍", "ㄌㄢˊ", "Xanh dương"), Triple("早", "ㄗㄠˇ", "Sớm")),
            hintVi = "Chiếc áo khoác này giá 5000 Đài tệ, tôi thấy ___ quá.",
            fullSentenceVi = "Chiếc áo khoác này giá 5000 Đài tệ, tôi thấy đắt quá."
        ),
        FillInBlankItem(
            id = "g3_l6_fb2", lessonId = "g3_l6",
            sentenceWithBlank = "這杯紅茶只要二十五□錢。",
            answerChar = "塊", answerZhuyin = "ㄎㄨㄞˋ", answerMeaningVi = "Đồng / tệ (lượng từ tiền)",
            distractors = listOf(Triple("天", "ㄊㄧㄢ", "Ngày"), Triple("週", "ㄓㄡ", "Tuần"), Triple("年", "ㄋㄧㄢˊ", "Năm")),
            hintVi = "Ly hồng trà này chỉ có hai mươi lăm ___.",
            fullSentenceVi = "Ly hồng trà này chỉ có hai mươi lăm đồng."
        ),
        FillInBlankItem(
            id = "g3_l7_fb1", lessonId = "g3_l7",
            sentenceWithBlank = "□天天氣最冷，要穿厚外套。",
            answerChar = "冬", answerZhuyin = "ㄉㄨㄥ", answerMeaningVi = "Mùa đông",
            distractors = listOf(Triple("夏", "ㄒㄧㄚˋ", "Mùa hè"), Triple("春", "ㄔㄨㄣ", "Mùa xuân"), Triple("秋", "ㄑㄧㄡ", "Mùa thu")),
            hintVi = "Mùa ___ trời lạnh nhất, cần mặc áo khoác dày.",
            fullSentenceVi = "Mùa đông trời lạnh nhất, cần mặc áo khoác dày."
        ),
        FillInBlankItem(
            id = "g3_l7_fb2", lessonId = "g3_l7",
            sentenceWithBlank = "□天天氣很熱，大家都喜歡去游泳。",
            answerChar = "夏", answerZhuyin = "ㄒㄧㄚˋ", answerMeaningVi = "Mùa hè",
            distractors = listOf(Triple("冬", "ㄉㄨㄥ", "Mùa đông"), Triple("秋", "ㄑㄧㄡ", "Mùa thu"), Triple("春", "ㄔㄨㄣ", "Mùa xuân")),
            hintVi = "Mùa ___ trời rất nóng, ai cũng thích đi bơi.",
            fullSentenceVi = "Mùa hè trời rất nóng, ai cũng thích đi bơi."
        ),
        FillInBlankItem(
            id = "g3_l8_fb1", lessonId = "g3_l8",
            sentenceWithBlank = "在台灣騎機車時，一定要戴安全□。",
            answerChar = "帽", answerZhuyin = "ㄇㄠˋ", answerMeaningVi = "Mũ",
            distractors = listOf(Triple("鞋", "ㄒㄧㄝˊ", "Giày"), Triple("衣", "ㄧ", "Áo"), Triple("褲", "ㄎㄨˋ", "Quần")),
            hintVi = "Khi chạy xe máy ở Đài Loan, nhất định phải đội ___ bảo hiểm.",
            fullSentenceVi = "Khi chạy xe máy ở Đài Loan, nhất định phải đội mũ bảo hiểm."
        ),
        FillInBlankItem(
            id = "g3_l8_fb2", lessonId = "g3_l8",
            sentenceWithBlank = "去跑步之前，要穿好運動□。",
            answerChar = "鞋", answerZhuyin = "ㄒㄧㄝˊ", answerMeaningVi = "Giày",
            distractors = listOf(Triple("帽", "ㄇㄠˋ", "Mũ"), Triple("書", "ㄕㄨ", "Sách"), Triple("筆", "ㄅㄧˇ", "Bút")),
            hintVi = "Trước khi đi chạy bộ, cần mang ___ thể thao vào.",
            fullSentenceVi = "Trước khi đi chạy bộ, cần mang giày thể thao vào."
        ),
        FillInBlankItem(
            id = "g3_l9_fb1", lessonId = "g3_l9",
            sentenceWithBlank = "聽到這個好笑的故事，大家都□了起來。",
            answerChar = "笑", answerZhuyin = "ㄒㄧㄠˋ", answerMeaningVi = "Cười",
            distractors = listOf(Triple("哭", "ㄎㄨ", "Khóc"), Triple("睡", "ㄕㄨㄟˋ", "Ngủ"), Triple("怒", "ㄋㄨˋ", "Tức giận")),
            hintVi = "Nghe câu chuyện hài này xong, mọi người đều bật ___.",
            fullSentenceVi = "Nghe câu chuyện hài này xong, mọi người đều bật cười."
        ),
        FillInBlankItem(
            id = "g3_l9_fb2", lessonId = "g3_l9",
            sentenceWithBlank = "小寶寶找不到媽媽，難過得大□。",
            answerChar = "哭", answerZhuyin = "ㄎㄨ", answerMeaningVi = "Khóc",
            distractors = listOf(Triple("笑", "ㄒㄧㄠˋ", "Cười"), Triple("跑", "ㄆㄠˇ", "Chạy"), Triple("吃", "ㄔ", "Ăn")),
            hintVi = "Em bé không tìm thấy mẹ nên buồn quá oà ___.",
            fullSentenceVi = "Em bé không tìm thấy mẹ nên buồn quá oà khóc."
        ),
        FillInBlankItem(
            id = "g3_l10_fb1", lessonId = "g3_l10",
            sentenceWithBlank = "台灣四面環□，風景非常美麗。",
            answerChar = "海", answerZhuyin = "ㄏㄞˇ", answerMeaningVi = "Biển",
            distractors = listOf(Triple("山", "ㄕㄢ", "Núi"), Triple("火", "ㄏㄨㄛˇ", "Lửa"), Triple("雲", "ㄩㄣˊ", "Mây")),
            hintVi = "Đài Loan bốn mặt giáp ___, phong cảnh vô cùng tươi đẹp.",
            fullSentenceVi = "Đài Loan bốn mặt giáp biển, phong cảnh vô cùng tươi đẹp."
        ),
        FillInBlankItem(
            id = "g3_l10_fb2", lessonId = "g3_l10",
            sentenceWithBlank = "台□是台灣的首都，交通非常方便。",
            answerChar = "北", answerZhuyin = "ㄅㄟˇ", answerMeaningVi = "Bắc (Đài Bắc)",
            distractors = listOf(Triple("南", "ㄋㄢˊ", "Nam"), Triple("東", "ㄉㄨㄥ", "Đông"), Triple("西", "ㄒㄧ", "Tây")),
            hintVi = "Đài ___ là thủ đô của Đài Loan, giao thông rất thuận tiện.",
            fullSentenceVi = "Đài Bắc là thủ đô của Đài Loan, giao thông rất thuận tiện."
        )
    )
}
