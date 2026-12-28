package com.example.data

/**
 * Curated Taiwan Traditional Chinese fill-in-the-blank questions for Grades 4–6 (30 lessons × 2 = 60 items).
 * Each target character belongs to its lesson, and distractors share the same grammatical category.
 */
object FillInBlankGrade4To6Data {
    val items: List<FillInBlankItem> = listOf(
        // Grade 4
        FillInBlankItem(
            id = "g4_l1_fb1", lessonId = "g4_l1",
            sentenceWithBlank = "週末我們全家搭高鐵去高雄□行。",
            answerChar = "旅", answerZhuyin = "ㄌㄩˇ", answerMeaningVi = "Du lịch",
            distractors = listOf(Triple("吃", "ㄔ", "Ăn"), Triple("寫", "ㄒㄧㄝˇ", "Viết"), Triple("哭", "ㄎㄨ", "Khóc")),
            hintVi = "Cuối tuần cả nhà tôi đi tàu cao tốc xuống Cao Hùng du ___.",
            fullSentenceVi = "Cuối tuần cả nhà tôi đi tàu cao tốc xuống Cao Hùng du lịch."
        ),
        FillInBlankItem(
            id = "g4_l1_fb2", lessonId = "g4_l1",
            sentenceWithBlank = "小朋友最喜歡在公園裡□溜滑梯。",
            answerChar = "玩", answerZhuyin = "ㄨㄢˊ", answerMeaningVi = "Chơi",
            distractors = listOf(Triple("吃", "ㄔ", "Ăn"), Triple("喝", "ㄏㄜ", "Uống"), Triple("睡", "ㄕㄨㄟˋ", "Ngủ")),
            hintVi = "Trẻ nhỏ thích nhất là ___ cầu trượt trong công viên.",
            fullSentenceVi = "Trẻ nhỏ thích nhất là chơi cầu trượt trong công viên."
        ),
        FillInBlankItem(
            id = "g4_l2_fb1", lessonId = "g4_l2",
            sentenceWithBlank = "晚上我們要去逛熱鬧的□市吃小吃。",
            answerChar = "夜", answerZhuyin = "ㄧㄝˋ", answerMeaningVi = "Đêm",
            distractors = listOf(Triple("早", "ㄗㄠˇ", "Sáng"), Triple("午", "ㄨˇ", "Trưa"), Triple("春", "ㄔㄨㄣ", "Xuân")),
            hintVi = "Buổi tối chúng tôi đi dạo chợ ___ náo nhiệt ăn đồ ăn vặt.",
            fullSentenceVi = "Buổi tối chúng tôi đi dạo chợ đêm náo nhiệt ăn đồ ăn vặt."
        ),
        FillInBlankItem(
            id = "g4_l2_fb2", lessonId = "g4_l2",
            sentenceWithBlank = "這碗麵放了很多辣椒，吃起來非常□。",
            answerChar = "辣", answerZhuyin = "ㄌㄚˋ", answerMeaningVi = "Cay",
            distractors = listOf(Triple("甜", "ㄊㄧㄢˊ", "Ngọt"), Triple("冰", "ㄅㄧㄥ", "Lạnh"), Triple("藍", "ㄌㄢˊ", "Xanh dương")),
            hintVi = "Tô mì này cho rất nhiều ớt, ăn vào vô cùng ___.",
            fullSentenceVi = "Tô mì này cho rất nhiều ớt, ăn vào vô cùng cay."
        ),
        FillInBlankItem(
            id = "g4_l3_fb1", lessonId = "g4_l3",
            sentenceWithBlank = "日月潭的風□如畫，吸引很多遊客。",
            answerChar = "景", answerZhuyin = "ㄐㄧㄥˇ", answerMeaningVi = "Phong cảnh",
            distractors = listOf(Triple("菜", "ㄘㄞˋ", "Rau"), Triple("鞋", "ㄒㄧㄝˊ", "Giày"), Triple("錢", "ㄑㄧㄢˊ", "Tiền")),
            hintVi = "Phong ___ hồ Nhật Nguyệt đẹp như tranh, thu hút nhiều du khách.",
            fullSentenceVi = "Phong cảnh hồ Nhật Nguyệt đẹp như tranh, thu hút nhiều du khách."
        ),
        FillInBlankItem(
            id = "g4_l3_fb2", lessonId = "g4_l3",
            sentenceWithBlank = "冬天去北投泡溫□，感覺非常舒服。",
            answerChar = "泉", answerZhuyin = "ㄑㄩㄢˊ", answerMeaningVi = "Suối (nước nóng)",
            distractors = listOf(Triple("茶", "ㄔㄚˊ", "Trà"), Triple("麵", "ㄇㄧㄢˋ", "Mì"), Triple("海", "ㄏㄞˇ", "Biển")),
            hintVi = "Mùa đông đi Bắc Đầu ngâm ___ nước nóng rất dễ chịu.",
            fullSentenceVi = "Mùa đông đi Bắc Đầu ngâm suối nước nóng rất dễ chịu."
        ),
        FillInBlankItem(
            id = "g4_l4_fb1", lessonId = "g4_l4",
            sentenceWithBlank = "好朋□遇到困難時，應該互相幫忙。",
            answerChar = "友", answerZhuyin = "ㄧㄡˇ", answerMeaningVi = "Bạn bè",
            distractors = listOf(Triple("山", "ㄕㄢ", "Núi"), Triple("書", "ㄕㄨ", "Sách"), Triple("雲", "ㄩㄣˊ", "Mây")),
            hintVi = "Khi bạn ___ thân gặp khó khăn, nên giúp đỡ lẫn nhau.",
            fullSentenceVi = "Khi bạn thân gặp khó khăn, nên giúp đỡ lẫn nhau."
        ),
        FillInBlankItem(
            id = "g4_l4_fb2", lessonId = "g4_l4",
            sentenceWithBlank = "謝謝你□我把這箱重書搬進教室。",
            answerChar = "幫", answerZhuyin = "ㄅㄤ", answerMeaningVi = "Giúp",
            distractors = listOf(Triple("喝", "ㄏㄜ", "Uống"), Triple("哭", "ㄎㄨ", "Khóc"), Triple("睡", "ㄕㄨㄟˋ", "Ngủ")),
            hintVi = "Cảm ơn bạn đã ___ tôi khiêng thùng sách nặng vào lớp.",
            fullSentenceVi = "Cảm ơn bạn đã giúp tôi khiêng thùng sách nặng vào lớp."
        ),
        FillInBlankItem(
            id = "g4_l5_fb1", lessonId = "g4_l5",
            sentenceWithBlank = "只要□力學習，中文一定會進步。",
            answerChar = "努", answerZhuyin = "ㄋㄨˇ", answerMeaningVi = "Nỗ (nỗ lực)",
            distractors = listOf(Triple("慢", "ㄇㄢˋ", "Chậm"), Triple("辣", "ㄌㄚˋ", "Cay"), Triple("貴", "ㄍㄨㄟˋ", "Đắt")),
            hintVi = "Chỉ cần ___ lực học tập, tiếng Trung chắc chắn sẽ tiến bộ.",
            fullSentenceVi = "Chỉ cần nỗ lực học tập, tiếng Trung chắc chắn sẽ tiến bộ."
        ),
        FillInBlankItem(
            id = "g4_l5_fb2", lessonId = "g4_l5",
            sentenceWithBlank = "這杯黑咖啡沒有加糖，喝起來有點□。",
            answerChar = "苦", answerZhuyin = "ㄎㄨˇ", answerMeaningVi = "Đắng",
            distractors = listOf(Triple("甜", "ㄊㄧㄢˊ", "Ngọt"), Triple("高", "ㄍㄠ", "Cao"), Triple("快", "ㄎㄨㄞˋ", "Nhanh")),
            hintVi = "Ly cà phê đen này không đường, uống vào hơi ___.",
            fullSentenceVi = "Ly cà phê đen này không đường, uống vào hơi đắng."
        ),
        FillInBlankItem(
            id = "g4_l6_fb1", lessonId = "g4_l6",
            sentenceWithBlank = "跑完步以後，要坐下來好好休□。",
            answerChar = "息", answerZhuyin = "ㄒㄧˊ", answerMeaningVi = "Nghỉ ngơi",
            distractors = listOf(Triple("玩", "ㄨㄢˊ", "Chơi"), Triple("唱", "ㄔㄤˋ", "Hát"), Triple("寫", "ㄒㄧㄝˇ", "Viết")),
            hintVi = "Sau khi chạy bộ xong, cần ngồi xuống nghỉ ___ cho khỏe.",
            fullSentenceVi = "Sau khi chạy bộ xong, cần ngồi xuống nghỉ ngơi cho khỏe."
        ),
        FillInBlankItem(
            id = "g4_l6_fb2", lessonId = "g4_l6",
            sentenceWithBlank = "多吃蔬菜水果，身體才會更□康。",
            answerChar = "健", answerZhuyin = "ㄐㄧㄢˋ", answerMeaningVi = "Khỏe mạnh",
            distractors = listOf(Triple("貴", "ㄍㄨㄟˋ", "Đắt"), Triple("辣", "ㄌㄚˋ", "Cay"), Triple("黑", "ㄏㄟ", "Đen")),
            hintVi = "Ăn nhiều rau xanh trái cây, cơ thể mới ___ mạnh.",
            fullSentenceVi = "Ăn nhiều rau xanh trái cây, cơ thể mới khỏe mạnh."
        ),
        FillInBlankItem(
            id = "g4_l7_fb1", lessonId = "g4_l7",
            sentenceWithBlank = "她很喜歡唱中文□，聲音很好聽。",
            answerChar = "歌", answerZhuyin = "ㄍㄜ", answerMeaningVi = "Bài hát",
            distractors = listOf(Triple("飯", "ㄈㄢˋ", "Cơm"), Triple("路", "ㄌㄨˋ", "Đường"), Triple("帽", "ㄇㄠˋ", "Mũ")),
            hintVi = "Cô ấy rất thích hát bài ___ tiếng Trung, giọng rất hay.",
            fullSentenceVi = "Cô ấy rất thích hát bài hát tiếng Trung, giọng rất hay."
        ),
        FillInBlankItem(
            id = "g4_l7_fb2", lessonId = "g4_l7",
            sentenceWithBlank = "讀書累了，可以聽一點輕□樂放鬆。",
            answerChar = "音", answerZhuyin = "ㄧㄣ", answerMeaningVi = "Âm (âm nhạc)",
            distractors = listOf(Triple("水", "ㄕㄨㄟˇ", "Nước"), Triple("花", "ㄏㄨㄚ", "Hoa"), Triple("魚", "ㄩˊ", "Cá")),
            hintVi = "Học mệt rồi, có thể nghe chút ___ nhạc nhẹ để thư giãn.",
            fullSentenceVi = "Học mệt rồi, có thể nghe chút âm nhạc nhẹ để thư giãn."
        ),
        FillInBlankItem(
            id = "g4_l8_fb1", lessonId = "g4_l8",
            sentenceWithBlank = "操場上有很多同學正在□步。",
            answerChar = "跑", answerZhuyin = "ㄆㄠˇ", answerMeaningVi = "Chạy",
            distractors = listOf(Triple("喝", "ㄏㄜ", "Uống"), Triple("寫", "ㄒㄧㄝˇ", "Viết"), Triple("買", "ㄇㄞˇ", "Mua")),
            hintVi = "Trên sân vận động có rất nhiều bạn học đang ___ bộ.",
            fullSentenceVi = "Trên sân vận động có rất nhiều bạn học đang chạy bộ."
        ),
        FillInBlankItem(
            id = "g4_l8_fb2", lessonId = "g4_l8",
            sentenceWithBlank = "青蛙最會在水池邊□來跳去。",
            answerChar = "跳", answerZhuyin = "ㄊㄧㄠˋ", answerMeaningVi = "Nhảy",
            distractors = listOf(Triple("寫", "ㄒㄧㄝˇ", "Viết"), Triple("讀", "ㄉㄨˊ", "Đọc"), Triple("買", "ㄇㄞˇ", "Mua")),
            hintVi = "Ếch giỏi nhất là ___ tới nhảy lui bên bờ ao.",
            fullSentenceVi = "Ếch giỏi nhất là nhảy tới nhảy lui bên bờ ao."
        ),
        FillInBlankItem(
            id = "g4_l9_fb1", lessonId = "g4_l9",
            sentenceWithBlank = "元宵節大家喜歡去平溪放天□祈福。",
            answerChar = "燈", answerZhuyin = "ㄉㄥ", answerMeaningVi = "Đèn",
            distractors = listOf(Triple("鞋", "ㄒㄧㄝˊ", "Giày"), Triple("菜", "ㄘㄞˋ", "Rau"), Triple("魚", "ㄩˊ", "Cá")),
            hintVi = "Tết Nguyên tiêu mọi người thích đi Bình Khê thả ___ trời cầu bình an.",
            fullSentenceVi = "Tết Nguyên tiêu mọi người thích đi Bình Khê thả đèn trời cầu bình an."
        ),
        FillInBlankItem(
            id = "g4_l9_fb2", lessonId = "g4_l9",
            sentenceWithBlank = "過年的時候，大家會互相□祝新年快樂。",
            answerChar = "慶", answerZhuyin = "ㄑㄧㄥˋ", answerMeaningVi = "Ăn mừng",
            distractors = listOf(Triple("哭", "ㄎㄨ", "Khóc"), Triple("睡", "ㄕㄨㄟˋ", "Ngủ"), Triple("爬", "ㄆㄚˊ", "Leo")),
            hintVi = "Vào dịp Tết, mọi người cùng chúc mừng ___ năm mới.",
            fullSentenceVi = "Vào dịp Tết, mọi người cùng ăn mừng chúc năm mới vui vẻ."
        ),
        FillInBlankItem(
            id = "g4_l10_fb1", lessonId = "g4_l10",
            sentenceWithBlank = "我們喜歡一邊喝茶，一邊□天。",
            answerChar = "聊", answerZhuyin = "ㄌㄧㄠˊ", answerMeaningVi = "Trò chuyện",
            distractors = listOf(Triple("跑", "ㄆㄠˇ", "Chạy"), Triple("跳", "ㄊㄧㄠˋ", "Nhảy"), Triple("哭", "ㄎㄨ", "Khóc")),
            hintVi = "Chúng tôi thích vừa uống trà vừa ___ chuyện.",
            fullSentenceVi = "Chúng tôi thích vừa uống trà vừa trò chuyện."
        ),
        FillInBlankItem(
            id = "g4_l10_fb2", lessonId = "g4_l10",
            sentenceWithBlank = "不用□氣，把這裡當成自己家吧。",
            answerChar = "客", answerZhuyin = "ㄎㄜˋ", answerMeaningVi = "Khách (khách sáo)",
            distractors = listOf(Triple("甜", "ㄊㄧㄢˊ", "Ngọt"), Triple("冷", "ㄌㄥˇ", "Lạnh"), Triple("藍", "ㄌㄢˊ", "Xanh dương")),
            hintVi = "Đừng ___ sáo nhé, cứ xem đây như nhà của mình đi.",
            fullSentenceVi = "Đừng khách sáo nhé, cứ xem đây như nhà của mình đi."
        ),

        // Grade 5
        FillInBlankItem(
            id = "g5_l1_fb1", lessonId = "g5_l1",
            sentenceWithBlank = "不懂的地方可以舉手發□老師。",
            answerChar = "問", answerZhuyin = "ㄨㄣˋ", answerMeaningVi = "Hỏi",
            distractors = listOf(Triple("吃", "ㄔ", "Ăn"), Triple("跑", "ㄆㄠˇ", "Chạy"), Triple("睡", "ㄕㄨㄟˋ", "Ngủ")),
            hintVi = "Chỗ nào chưa hiểu có thể giơ tay ___ thầy cô.",
            fullSentenceVi = "Chỗ nào chưa hiểu có thể giơ tay hỏi thầy cô."
        ),
        FillInBlankItem(
            id = "g5_l1_fb2", lessonId = "g5_l1",
            sentenceWithBlank = "他很快就算出了這道數學題的答□。",
            answerChar = "案", answerZhuyin = "ㄢˋ", answerMeaningVi = "Đáp án",
            distractors = listOf(Triple("雨", "ㄩˇ", "Mưa"), Triple("貓", "ㄇㄠ", "Mèo"), Triple("茶", "ㄔㄚˊ", "Trà")),
            hintVi = "Cậu ấy đã nhanh chóng tính ra đáp ___ của bài toán này.",
            fullSentenceVi = "Cậu ấy đã nhanh chóng tính ra đáp án của bài toán này."
        ),
        FillInBlankItem(
            id = "g5_l2_fb1", lessonId = "g5_l2",
            sentenceWithBlank = "做決定以前，我們應該先仔細思□。",
            answerChar = "考", answerZhuyin = "ㄎㄠˇ", answerMeaningVi = "Suy nghĩ / xét",
            distractors = listOf(Triple("跑", "ㄆㄠˇ", "Chạy"), Triple("喝", "ㄏㄜ", "Uống"), Triple("哭", "ㄎㄨ", "Khóc")),
            hintVi = "Trước khi quyết định, chúng ta nên suy ___ kỹ lưỡng.",
            fullSentenceVi = "Trước khi quyết định, chúng ta nên suy nghĩ kỹ lưỡng."
        ),
        FillInBlankItem(
            id = "g5_l2_fb2", lessonId = "g5_l2",
            sentenceWithBlank = "科學家每天都在實驗室裡做□究。",
            answerChar = "研", answerZhuyin = "ㄧㄢˊ", answerMeaningVi = "Nghiên (nghiên cứu)",
            distractors = listOf(Triple("玩", "ㄨㄢˊ", "Chơi"), Triple("歌", "ㄍㄜ", "Bài hát"), Triple("帽", "ㄇㄠˋ", "Mũ")),
            hintVi = "Các nhà khoa học mỗi ngày đều làm nghiên ___ trong phòng thí nghiệm.",
            fullSentenceVi = "Các nhà khoa học mỗi ngày đều làm nghiên cứu trong phòng thí nghiệm."
        ),
        FillInBlankItem(
            id = "g5_l3_fb1", lessonId = "g5_l3",
            sentenceWithBlank = "大家一起合作，就能解□這個問題。",
            answerChar = "決", answerZhuyin = "ㄐㄩㄝˊ", answerMeaningVi = "Giải quyết",
            distractors = listOf(Triple("喝", "ㄏㄜ", "Uống"), Triple("哭", "ㄎㄨ", "Khóc"), Triple("唱", "ㄔㄤˋ", "Hát")),
            hintVi = "Mọi người cùng hợp tác sẽ giải ___ được vấn đề này.",
            fullSentenceVi = "Mọi người cùng hợp tác sẽ giải quyết được vấn đề này."
        ),
        FillInBlankItem(
            id = "g5_l3_fb2", lessonId = "g5_l3",
            sentenceWithBlank = "只要不放棄，我們一定能克服困□。",
            answerChar = "難", answerZhuyin = "ㄋㄢˊ", answerMeaningVi = "Khó khăn",
            distractors = listOf(Triple("甜", "ㄊㄧㄢˊ", "Ngọt"), Triple("晴", "ㄑㄧㄥˊ", "Nắng"), Triple("花", "ㄏㄨㄚ", "Hoa")),
            hintVi = "Chỉ cần không bỏ cuộc, chúng ta nhất định vượt qua khó ___.",
            fullSentenceVi = "Chỉ cần không bỏ cuộc, chúng ta nhất định vượt qua khó khăn."
        ),
        FillInBlankItem(
            id = "g5_l4_fb1", lessonId = "g5_l4",
            sentenceWithBlank = "我們每個人都要一起保□地球。",
            answerChar = "護", answerZhuyin = "ㄏㄨˋ", answerMeaningVi = "Bảo vệ",
            distractors = listOf(Triple("吃", "ㄔ", "Ăn"), Triple("寫", "ㄒㄧㄝˇ", "Viết"), Triple("買", "ㄇㄞˇ", "Mua")),
            hintVi = "Mỗi người chúng ta đều phải cùng bảo ___ Trái Đất.",
            fullSentenceVi = "Mỗi người chúng ta đều phải cùng bảo vệ Trái Đất."
        ),
        FillInBlankItem(
            id = "g5_l4_fb2", lessonId = "g5_l4",
            sentenceWithBlank = "不亂丟垃圾，才能讓環□保持乾淨。",
            answerChar = "境", answerZhuyin = "ㄐㄧㄥˋ", answerMeaningVi = "Môi trường",
            distractors = listOf(Triple("鞋", "ㄒㄧㄝˊ", "Giày"), Triple("麵", "ㄇㄧㄢˋ", "Mì"), Triple("魚", "ㄩˊ", "Cá")),
            hintVi = "Không xả rác bừa bãi mới giúp môi ___ luôn sạch sẽ.",
            fullSentenceVi = "Không xả rác bừa bãi mới giúp môi trường luôn sạch sẽ."
        ),
        FillInBlankItem(
            id = "g5_l5_fb1", lessonId = "g5_l5",
            sentenceWithBlank = "出門自備環保袋，可以□少塑膠垃圾。",
            answerChar = "減", answerZhuyin = "ㄐㄧㄢˇ", answerMeaningVi = "Giảm bớt",
            distractors = listOf(Triple("喝", "ㄏㄜ", "Uống"), Triple("哭", "ㄎㄨ", "Khóc"), Triple("睡", "ㄕㄨㄟˋ", "Ngủ")),
            hintVi = "Ra ngoài tự mang túi vải có thể ___ bớt rác thải nhựa.",
            fullSentenceVi = "Ra ngoài tự mang túi vải có thể giảm bớt rác thải nhựa."
        ),
        FillInBlankItem(
            id = "g5_l5_fb2", lessonId = "g5_l5",
            sentenceWithBlank = "寶特瓶喝完後要洗乾淨再回□。",
            answerChar = "收", answerZhuyin = "ㄕㄡ", answerMeaningVi = "Thu gom",
            distractors = listOf(Triple("唱", "ㄔㄤˋ", "Hát"), Triple("跑", "ㄆㄠˇ", "Chạy"), Triple("跳", "ㄊㄧㄠˋ", "Nhảy")),
            hintVi = "Chai nhựa uống xong cần rửa sạch rồi mới tái chế thu ___.",
            fullSentenceVi = "Chai nhựa uống xong cần rửa sạch rồi mới thu gom tái chế."
        ),
        FillInBlankItem(
            id = "g5_l6_fb1", lessonId = "g5_l6",
            sentenceWithBlank = "週末他常去當志工，熱心參與公□活動。",
            answerChar = "益", answerZhuyin = "ㄧˋ", answerMeaningVi = "Lợi ích (công ích)",
            distractors = listOf(Triple("水", "ㄕㄨㄟˇ", "Nước"), Triple("花", "ㄏㄨㄚ", "Hoa"), Triple("魚", "ㄩˊ", "Cá")),
            hintVi = "Cuối tuần cậu ấy hay làm tình nguyện viên tham gia hoạt động công ___.",
            fullSentenceVi = "Cuối tuần cậu ấy hay làm tình nguyện viên tham gia hoạt động công ích."
        ),
        FillInBlankItem(
            id = "g5_l6_fb2", lessonId = "g5_l6",
            sentenceWithBlank = "大家一起守護社區，讓□會更溫暖。",
            answerChar = "社", answerZhuyin = "ㄕㄜˋ", answerMeaningVi = "Xã hội",
            distractors = listOf(Triple("茶", "ㄔㄚˊ", "Trà"), Triple("船", "ㄔㄨㄢˊ", "Thuyền"), Triple("帽", "ㄇㄠˋ", "Mũ")),
            hintVi = "Mọi người cùng gìn giữ khu phố để xã ___ thêm ấm áp.",
            fullSentenceVi = "Mọi người cùng gìn giữ khu phố để xã hội thêm ấm áp."
        ),
        FillInBlankItem(
            id = "g5_l7_fb1", lessonId = "g5_l7",
            sentenceWithBlank = "他寫功課的時候非常認□，很少寫錯。",
            answerChar = "真", answerZhuyin = "ㄓㄣ", answerMeaningVi = "Chăm chỉ / nghiêm túc",
            distractors = listOf(Triple("甜", "ㄊㄧㄢˊ", "Ngọt"), Triple("冷", "ㄌㄥˇ", "Lạnh"), Triple("貴", "ㄍㄨㄟˋ", "Đắt")),
            hintVi = "Cậu ấy làm bài tập rất nghiêm ___, ít khi viết sai.",
            fullSentenceVi = "Cậu ấy làm bài tập rất nghiêm túc, ít khi viết sai."
        ),
        FillInBlankItem(
            id = "g5_l7_fb2", lessonId = "g5_l7",
            sentenceWithBlank = "上課時要□心聽講，不要一直看窗外。",
            answerChar = "專", answerZhuyin = "ㄓㄨㄢ", answerMeaningVi = "Chuyên tâm",
            distractors = listOf(Triple("辣", "ㄌㄚˋ", "Cay"), Triple("黑", "ㄏㄟ", "Đen"), Triple("藍", "ㄌㄢˊ", "Xanh dương")),
            hintVi = "Khi học cần ___ tâm nghe giảng, đừng nhìn mãi ra cửa sổ.",
            fullSentenceVi = "Khi học cần chuyên tâm nghe giảng, đừng nhìn mãi ra cửa sổ."
        ),
        FillInBlankItem(
            id = "g5_l8_fb1", lessonId = "g5_l8",
            sentenceWithBlank = "學語言需要每天練習，堅□下去一定成功。",
            answerChar = "持", answerZhuyin = "ㄔˊ", answerMeaningVi = "Kiên trì",
            distractors = listOf(Triple("喝", "ㄏㄜ", "Uống"), Triple("哭", "ㄎㄨ", "Khóc"), Triple("買", "ㄇㄞˇ", "Mua")),
            hintVi = "Học ngoại ngữ cần luyện mỗi ngày, kiên ___ sẽ thành công.",
            fullSentenceVi = "Học ngoại ngữ cần luyện mỗi ngày, kiên trì sẽ thành công."
        ),
        FillInBlankItem(
            id = "g5_l8_fb2", lessonId = "g5_l8",
            sentenceWithBlank = "長大以後，我要學會獨□照顧自己。",
            answerChar = "立", answerZhuyin = "ㄌㄧˋ", answerMeaningVi = "Độc lập",
            distractors = listOf(Triple("快", "ㄎㄨㄞˋ", "Nhanh"), Triple("慢", "ㄇㄢˋ", "Chậm"), Triple("早", "ㄗㄠˇ", "Sớm")),
            hintVi = "Lớn lên, tôi muốn học cách tự ___ chăm sóc bản thân.",
            fullSentenceVi = "Lớn lên, tôi muốn học cách độc lập chăm sóc bản thân."
        ),
        FillInBlankItem(
            id = "g5_l9_fb1", lessonId = "g5_l9",
            sentenceWithBlank = "我喜歡把重要的句子□在筆記本裡。",
            answerChar = "記", answerZhuyin = "ㄐㄧˋ", answerMeaningVi = "Ghi chép",
            distractors = listOf(Triple("吃", "ㄔ", "Ăn"), Triple("喝", "ㄏㄜ", "Uống"), Triple("跑", "ㄆㄠˇ", "Chạy")),
            hintVi = "Tôi thích ___ những câu quan trọng vào sổ tay.",
            fullSentenceVi = "Tôi thích ghi những câu quan trọng vào sổ tay."
        ),
        FillInBlankItem(
            id = "g5_l9_fb2", lessonId = "g5_l9",
            sentenceWithBlank = "每天花十五分鐘閱□，知識會更豐富。",
            answerChar = "讀", answerZhuyin = "ㄉㄨˊ", answerMeaningVi = "Đọc",
            distractors = listOf(Triple("睡", "ㄕㄨㄟˋ", "Ngủ"), Triple("哭", "ㄎㄨ", "Khóc"), Triple("爬", "ㄆㄚˊ", "Leo")),
            hintVi = "Mỗi ngày dành 15 phút ___ sách, kiến thức sẽ phong phú hơn.",
            fullSentenceVi = "Mỗi ngày dành 15 phút đọc sách, kiến thức sẽ phong phú hơn."
        ),
        FillInBlankItem(
            id = "g5_l10_fb1", lessonId = "g5_l10",
            sentenceWithBlank = "這場表演非常精□，全場都鼓掌。",
            answerChar = "彩", answerZhuyin = "ㄘㄞˇ", answerMeaningVi = "Đặc sắc",
            distractors = listOf(Triple("辣", "ㄌㄚˋ", "Cay"), Triple("貴", "ㄍㄨㄟˋ", "Đắt"), Triple("苦", "ㄎㄨˇ", "Đắng")),
            hintVi = "Buổi biểu diễn này rất đặc ___, cả khán phòng đều vỗ tay.",
            fullSentenceVi = "Buổi biểu diễn này rất đặc sắc, cả khán phòng đều vỗ tay."
        ),
        FillInBlankItem(
            id = "g5_l10_fb2", lessonId = "g5_l10",
            sentenceWithBlank = "這本圖書的內容很豐□，有很多圖片。",
            answerChar = "富", answerZhuyin = "ㄈㄨˋ", answerMeaningVi = "Phong phú",
            distractors = listOf(Triple("冷", "ㄌㄥˇ", "Lạnh"), Triple("酸", "ㄙㄨㄢ", "Chua"), Triple("舊", "ㄐㄧㄡˋ", "Cũ")),
            hintVi = "Nội dung cuốn sách này rất phong ___, có nhiều hình ảnh.",
            fullSentenceVi = "Nội dung cuốn sách này rất phong phú, có nhiều hình ảnh."
        ),

        // Grade 6
        FillInBlankItem(
            id = "g6_l1_fb1", lessonId = "g6_l1",
            sentenceWithBlank = "他一直努力，希望有一天能實現□想。",
            answerChar = "夢", answerZhuyin = "ㄇㄥˋ", answerMeaningVi = "Ước mơ",
            distractors = listOf(Triple("菜", "ㄘㄞˋ", "Rau"), Triple("鞋", "ㄒㄧㄝˊ", "Giày"), Triple("雨", "ㄩˇ", "Mưa")),
            hintVi = "Cậu ấy luôn nỗ lực, mong một ngày thực hiện được ước ___.",
            fullSentenceVi = "Cậu ấy luôn nỗ lực, mong một ngày thực hiện được ước mơ."
        ),
        FillInBlankItem(
            id = "g6_l1_fb2", lessonId = "g6_l1",
            sentenceWithBlank = "我們對未來充滿希□，每天都保持微笑。",
            answerChar = "望", answerZhuyin = "ㄨㄤˋ", answerMeaningVi = "Hy vọng",
            distractors = listOf(Triple("魚", "ㄩˊ", "Cá"), Triple("木", "ㄇㄨˋ", "Gỗ"), Triple("筆", "ㄅㄧˇ", "Bút")),
            hintVi = "Chúng ta tràn đầy hy ___ về tương lai và luôn mỉm cười mỗi ngày.",
            fullSentenceVi = "Chúng ta tràn đầy hy vọng về tương lai và luôn mỉm cười mỗi ngày."
        ),
        FillInBlankItem(
            id = "g6_l2_fb1", lessonId = "g6_l2",
            sentenceWithBlank = "不要害怕失□，它是成功之母。",
            answerChar = "敗", answerZhuyin = "ㄅㄞˋ", answerMeaningVi = "Thất bại",
            distractors = listOf(Triple("飯", "ㄈㄢˋ", "Cơm"), Triple("茶", "ㄔㄚˊ", "Trà"), Triple("花", "ㄏㄨㄚ", "Hoa")),
            hintVi = "Đừng sợ thất ___, vì đó là mẹ của thành công.",
            fullSentenceVi = "Đừng sợ thất bại, vì đó là mẹ của thành công."
        ),
        FillInBlankItem(
            id = "g6_l2_fb2", lessonId = "g6_l2",
            sentenceWithBlank = "團隊一起努力，終於成□完成了比賽。",
            answerChar = "功", answerZhuyin = "ㄍㄨㄥ", answerMeaningVi = "Thành công",
            distractors = listOf(Triple("甜", "ㄊㄧㄢˊ", "Ngọt"), Triple("黑", "ㄏㄟ", "Đen"), Triple("冷", "ㄌㄥˇ", "Lạnh")),
            hintVi = "Cả đội cùng nỗ lực, cuối cùng đã thành ___ hoàn tất cuộc thi.",
            fullSentenceVi = "Cả đội cùng nỗ lực, cuối cùng đã thành công hoàn tất cuộc thi."
        ),
        FillInBlankItem(
            id = "g6_l3_fb1", lessonId = "g6_l3",
            sentenceWithBlank = "她很勇□，敢一個人站上台演講。",
            answerChar = "敢", answerZhuyin = "ㄍㄢˇ", answerMeaningVi = "Dũng cảm",
            distractors = listOf(Triple("辣", "ㄌㄚˋ", "Cay"), Triple("貴", "ㄍㄨㄟˋ", "Đắt"), Triple("濕", "ㄕ", "Ẩm ướt")),
            hintVi = "Cô ấy rất dũng ___, dám đứng một mình trên sân khấu diễn thuyết.",
            fullSentenceVi = "Cô ấy rất dũng cảm, dám đứng một mình trên sân khấu diễn thuyết."
        ),
        FillInBlankItem(
            id = "g6_l3_fb2", lessonId = "g6_l3",
            sentenceWithBlank = "面對新的挑□，我們要充滿信心。",
            answerChar = "戰", answerZhuyin = "ㄓㄢˋ", answerMeaningVi = "Thử thách",
            distractors = listOf(Triple("麵", "ㄇㄧㄢˋ", "Mì"), Triple("帽", "ㄇㄠˋ", "Mũ"), Triple("雲", "ㄩㄣˊ", "Mây")),
            hintVi = "Đối mặt với thử ___ mới, chúng ta cần tràn đầy tự tin.",
            fullSentenceVi = "Đối mặt với thử thách mới, chúng ta cần tràn đầy tự tin."
        ),
        FillInBlankItem(
            id = "g6_l4_fb1", lessonId = "g6_l4",
            sentenceWithBlank = "我們應該尊□每個人的想法和習慣。",
            answerChar = "重", answerZhuyin = "ㄓㄨㄥˋ", answerMeaningVi = "Tôn trọng",
            distractors = listOf(Triple("吃", "ㄔ", "Ăn"), Triple("喝", "ㄏㄜ", "Uống"), Triple("睡", "ㄕㄨㄟˋ", "Ngủ")),
            hintVi = "Chúng ta nên tôn ___ suy nghĩ và thói quen của mỗi người.",
            fullSentenceVi = "Chúng ta nên tôn trọng suy nghĩ và thói quen của mỗi người."
        ),
        FillInBlankItem(
            id = "g6_l4_fb2", lessonId = "g6_l4",
            sentenceWithBlank = "好朋友之間要互相包□，原諒小錯誤。",
            answerChar = "容", answerZhuyin = "ㄖㄨㄥˊ", answerMeaningVi = "Bao dung",
            distractors = listOf(Triple("跑", "ㄆㄠˇ", "Chạy"), Triple("跳", "ㄊㄧㄠˋ", "Nhảy"), Triple("哭", "ㄎㄨ", "Khóc")),
            hintVi = "Giữa bạn thân cần bao ___ cho nhau, tha thứ những lỗi nhỏ.",
            fullSentenceVi = "Giữa bạn thân cần bao dung cho nhau, tha thứ những lỗi nhỏ."
        ),
        FillInBlankItem(
            id = "g6_l5_fb1", lessonId = "g6_l5",
            sentenceWithBlank = "做人要誠□，說過的話一定要做到。",
            answerChar = "實", answerZhuyin = "ㄕˊ", answerMeaningVi = "Thành thật",
            distractors = listOf(Triple("辣", "ㄌㄚˋ", "Cay"), Triple("紅", "ㄏㄨㄥˊ", "Đỏ"), Triple("貴", "ㄍㄨㄟˋ", "Đắt")),
            hintVi = "Làm người phải trung ___, lời đã nói nhất định phải làm.",
            fullSentenceVi = "Làm người phải trung thực, lời đã nói nhất định phải làm."
        ),
        FillInBlankItem(
            id = "g6_l5_fb2", lessonId = "g6_l5",
            sentenceWithBlank = "他很講□氣，總是願意幫助朋友。",
            answerChar = "義", answerZhuyin = "ㄧˋ", answerMeaningVi = "Nghĩa khí",
            distractors = listOf(Triple("水", "ㄕㄨㄟˇ", "Nước"), Triple("風", "ㄈㄥ", "Gió"), Triple("花", "ㄏㄨㄚ", "Hoa")),
            hintVi = "Cậu ấy rất trọng ___ khí, luôn sẵn lòng giúp đỡ bạn bè.",
            fullSentenceVi = "Cậu ấy rất trọng nghĩa khí, luôn sẵn lòng giúp đỡ bạn bè."
        ),
        FillInBlankItem(
            id = "g6_l6_fb1", lessonId = "g6_l6",
            sentenceWithBlank = "台灣是一個融合多元□化的地方。",
            answerChar = "文", answerZhuyin = "ㄨㄣˊ", answerMeaningVi = "Văn hóa",
            distractors = listOf(Triple("雨", "ㄩˇ", "Mưa"), Triple("菜", "ㄘㄞˋ", "Rau"), Triple("鞋", "ㄒㄧㄝˊ", "Giày")),
            hintVi = "Đài Loan là nơi hội tụ đa dạng ___ hóa.",
            fullSentenceVi = "Đài Loan là nơi hội tụ đa dạng văn hóa."
        ),
        FillInBlankItem(
            id = "g6_l6_fb2", lessonId = "g6_l6",
            sentenceWithBlank = "學習外語可以幫助我們和不同國家交□。",
            answerChar = "流", answerZhuyin = "ㄌㄧㄡˊ", answerMeaningVi = "Giao lưu",
            distractors = listOf(Triple("吃", "ㄔ", "Ăn"), Triple("睡", "ㄕㄨㄟˋ", "Ngủ"), Triple("哭", "ㄎㄨ", "Khóc")),
            hintVi = "Học ngoại ngữ giúp chúng ta giao ___ với nhiều quốc gia.",
            fullSentenceVi = "Học ngoại ngữ giúp chúng ta giao lưu với nhiều quốc gia."
        ),
        FillInBlankItem(
            id = "g6_l7_fb1", lessonId = "g6_l7",
            sentenceWithBlank = "現代科□非常發達，手機就能查資料。",
            answerChar = "技", answerZhuyin = "ㄐㄧˋ", answerMeaningVi = "Công nghệ",
            distractors = listOf(Triple("茶", "ㄔㄚˊ", "Trà"), Triple("草", "ㄘㄠˇ", "Cỏ"), Triple("魚", "ㄩˊ", "Cá")),
            hintVi = "Khoa học công ___ hiện đại rất phát triển, điện thoại có thể tra cứu.",
            fullSentenceVi = "Khoa học công nghệ hiện đại rất phát triển, điện thoại có thể tra cứu."
        ),
        FillInBlankItem(
            id = "g6_l7_fb2", lessonId = "g6_l7",
            sentenceWithBlank = "科學家在海底有了一項重大的發□。",
            answerChar = "現", answerZhuyin = "ㄒㄧㄢˋ", answerMeaningVi = "Phát hiện",
            distractors = listOf(Triple("門", "ㄇㄣˊ", "Cửa"), Triple("麵", "ㄇㄧㄢˋ", "Mì"), Triple("帽", "ㄇㄠˋ", "Mũ")),
            hintVi = "Các nhà khoa học có một phát ___ quan trọng dưới đáy biển.",
            fullSentenceVi = "Các nhà khoa học có một phát hiện quan trọng dưới đáy biển."
        ),
        FillInBlankItem(
            id = "g6_l8_fb1", lessonId = "g6_l8",
            sentenceWithBlank = "我們要珍□和家人一起相處的時光。",
            answerChar = "惜", answerZhuyin = "ㄒㄧˊ", answerMeaningVi = "Trân trọng",
            distractors = listOf(Triple("跑", "ㄆㄠˇ", "Chạy"), Triple("喝", "ㄏㄜ", "Uống"), Triple("哭", "ㄎㄨ", "Khóc")),
            hintVi = "Chúng ta phải trân ___ khoảng thời gian bên cạnh gia đình.",
            fullSentenceVi = "Chúng ta phải trân trọng khoảng thời gian bên cạnh gia đình."
        ),
        FillInBlankItem(
            id = "g6_l8_fb2", lessonId = "g6_l8",
            sentenceWithBlank = "心中懷抱□恩，會覺得生活更快樂。",
            answerChar = "感", answerZhuyin = "ㄍㄢˇ", answerMeaningVi = "Biết ơn",
            distractors = listOf(Triple("吃", "ㄔ", "Ăn"), Triple("寫", "ㄒㄧㄝˇ", "Viết"), Triple("睡", "ㄕㄨㄟˋ", "Ngủ")),
            hintVi = "Trong lòng biết ___ sẽ thấy cuộc sống vui vẻ hơn.",
            fullSentenceVi = "Trong lòng biết ơn sẽ thấy cuộc sống vui vẻ hơn."
        ),
        FillInBlankItem(
            id = "g6_l9_fb1", lessonId = "g6_l9",
            sentenceWithBlank = "六月到了，六年級同學準備參加畢□典禮。",
            answerChar = "業", answerZhuyin = "ㄧㄝˋ", answerMeaningVi = "Tốt nghiệp",
            distractors = listOf(Triple("菜", "ㄘㄞˋ", "Rau"), Triple("鞋", "ㄒㄧㄝˊ", "Giày"), Triple("雲", "ㄩㄣˊ", "Mây")),
            hintVi = "Tháng Sáu đến rồi, học sinh lớp 6 chuẩn bị dự lễ tốt ___.",
            fullSentenceVi = "Tháng Sáu đến rồi, học sinh lớp 6 chuẩn bị dự lễ tốt nghiệp."
        ),
        FillInBlankItem(
            id = "g6_l9_fb2", lessonId = "g6_l9",
            sentenceWithBlank = "雖然要和同學離□，但我們會保持聯絡。",
            answerChar = "別", answerZhuyin = "ㄅㄧㄝˊ", answerMeaningVi = "Chia tay",
            distractors = listOf(Triple("喝", "ㄏㄜ", "Uống"), Triple("買", "ㄇㄞˇ", "Mua"), Triple("玩", "ㄨㄢˊ", "Chơi")),
            hintVi = "Tuy phải chia ___ bạn bè nhưng chúng tôi vẫn giữ liên lạc.",
            fullSentenceVi = "Tuy phải chia tay bạn bè nhưng chúng tôi vẫn giữ liên lạc."
        ),
        FillInBlankItem(
            id = "g6_l10_fb1", lessonId = "g6_l10",
            sentenceWithBlank = "只要每天多練習，你的中文一定會□步。",
            answerChar = "進", answerZhuyin = "ㄐㄧㄣˋ", answerMeaningVi = "Tiến bộ",
            distractors = listOf(Triple("哭", "ㄎㄨ", "Khóc"), Triple("睡", "ㄕㄨㄟˋ", "Ngủ"), Triple("玩", "ㄨㄢˊ", "Chơi")),
            hintVi = "Chỉ cần luyện mỗi ngày, tiếng Trung của bạn nhất định sẽ ___ bộ.",
            fullSentenceVi = "Chỉ cần luyện mỗi ngày, tiếng Trung của bạn nhất định sẽ tiến bộ."
        ),
        FillInBlankItem(
            id = "g6_l10_fb2", lessonId = "g6_l10",
            sentenceWithBlank = "學習要循□漸進，一步一步打好基礎。",
            answerChar = "序", answerZhuyin = "ㄒㄩˋ", answerMeaningVi = "Thứ tự",
            distractors = listOf(Triple("魚", "ㄩˊ", "Cá"), Triple("帽", "ㄇㄠˋ", "Mũ"), Triple("茶", "ㄔㄚˊ", "Trà")),
            hintVi = "Học tập cần theo trình ___, từng bước xây nền tảng vững chắc.",
            fullSentenceVi = "Học tập cần theo trình tự, từng bước xây nền tảng vững chắc."
        )
    )
}
