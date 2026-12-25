package com.example.data

import com.example.model.GrammarExample
import com.example.model.LessonGrammar

/**
 * Curated Taiwan Traditional Chinese grammar explanations for Grades 1–3 (30 lessons),
 * written clearly for Vietnamese learners with MOE Zhuyin (neutral tone dot ˙ precedes syllable).
 */
object LessonGrammarGrade1To3Data {
    val byLessonId: Map<String, LessonGrammar> = mapOf(
        // ==================== GRADE 1 ====================
        "g1_l1" to LessonGrammar(
            titleZh = "數量詞與「個」",
            titleVi = "Số đếm & lượng từ phổ biến 「個」",
            pattern = "數字 + 個 + 名詞",
            explanationVi = "Trong tiếng Hoa, giữa số đếm và danh từ bắt buộc phải có lượng từ (tương tự 'cái/con/người' trong tiếng Việt). Khi chưa biết lượng từ riêng của đồ vật hoặc khi đếm người, hãy dùng 「個」 (˙ㄍㄜ).",
            examples = listOf(
                GrammarExample("教室裡面有五個人。", "ㄐㄧㄠˋ ㄕˋ ㄌㄧˇ ㄇㄧㄢˋ ㄧㄡˇ ㄨˇ ˙ㄍㄜ ㄖㄣˊ。", "Bên trong lớp học có năm người."),
                GrammarExample("我有一個好朋友。", "ㄨㄛˇ ㄧㄡˇ ㄧˊ ˙ㄍㄜ ㄏㄠˇ ㄆㄥˊ ㄧㄡˇ。", "Tôi có một người bạn tốt.")
            ),
            tipVi = "Không nói 「五人」 trong giao tiếp hằng ngày mà hãy nói 「五個人」. Chú ý 「一」 đứng trước thanh 4 hoặc 「˙ㄍㄜ」 thường đọc là 「ㄧˊ」."
        ),
        "g1_l2" to LessonGrammar(
            titleZh = "日期表達法（月・日）",
            titleVi = "Cách nói ngày tháng & tiền tệ (元)",
            pattern = "數字 + 月 + 數字 + 日（號）",
            explanationVi = "Ngược với tiếng Việt (ngày trước, tháng sau), tiếng Hoa luôn xếp từ đơn vị lớn đến nhỏ: Năm → Tháng (月) → Ngày (日/號). Khi nói chuyện ở Đài Loan, người dân hay dùng 「號」 hơn 「日」, còn giá tiền nói là 「元」 (văn viết) hoặc 「塊」 (khẩu ngữ).",
            examples = listOf(
                GrammarExample("今天是六月八日。", "ㄐㄧㄣ ㄊㄧㄢ ㄕˋ ㄌㄧㄡˋ ㄩㄝˋ ㄅㄚ ㄖˋ。", "Hôm nay là ngày 8 tháng 6."),
                GrammarExample("這杯紅茶三十元。", "ㄓㄜˋ ㄅㄟ ㄏㄨㄥˊ ㄔㄚˊ ㄙㄢ ㄕˊ ㄩㄢˊ。", "Ly hồng trà này giá 30 Đài tệ.")
            ),
            tipVi = "Ở Đài Loan nói 「十塊錢」 rất tự nhiên khi mua đồ ăn vặt hoặc trà sữa."
        ),
        "g1_l3" to LessonGrammar(
            titleZh = "「的」的所有關係",
            titleVi = "Sở hữu & bổ nghĩa với 「的」",
            pattern = "擁有者 / 形容詞 + 的 + 名詞",
            explanationVi = "Chữ 「的」 (˙ㄉㄜ) nối chủ sở hữu hoặc tính từ với danh từ đứng SAU nó. Đây là khác biệt lớn nhất so với tiếng Việt (tiếng Việt đặt danh từ trước, tính từ/sở hữu sau).",
            examples = listOf(
                GrammarExample("大人牽著小孩的手。", "ㄉㄚˋ ㄖㄣˊ ㄑㄧㄢ ˙ㄓㄜ ㄒㄧㄠˇ ㄏㄞˊ ˙ㄉㄜ ㄕㄡˇ。", "Người lớn nắm tay trẻ nhỏ."),
                GrammarExample("大樹下有很多人。", "ㄉㄚˋ ㄕㄨˋ ㄒㄧㄚˋ ㄧㄡˇ ㄏㄣˇ ㄉㄨㄛ ㄖㄣˊ。", "Dưới gốc cây lớn có rất nhiều người.")
            ),
            tipVi = "Hãy nhớ mẹo đảo ngược: 「tay của trẻ nhỏ」 → 「小孩的手」, 「cây lớn」 → 「大樹」."
        ),
        "g1_l4" to LessonGrammar(
            titleZh = "存在句「有」與「也」",
            titleVi = "Câu tồn tại 「有」 & phó từ 「也」",
            pattern = "地點 + 有 + A，也有 + B",
            explanationVi = "Dùng 「有」 để nói ở đâu có cái gì hoặc ai có cái gì. Phó từ 「也」 (cũng) luôn đứng TRƯỚC động từ (有、是、愛、去…), tuyệt đối không đặt ở cuối câu.",
            examples = listOf(
                GrammarExample("家裡有爸爸，也有媽媽。", "ㄐㄧㄚ ㄌㄧˇ ㄧㄡˇ ㄅㄚˋ ˙ㄅㄚ，ㄧㄝˇ ㄧㄡˇ ㄇㄚ ˙ㄇㄚ。", "Trong nhà có bố, cũng có mẹ."),
                GrammarExample("我也愛爸爸媽媽。", "ㄨㄛˇ ㄧㄝˇ ㄞˋ ㄅㄚˋ ˙ㄅㄚ ㄇㄚ ˙ㄇㄚ。", "Con cũng yêu bố mẹ.")
            ),
            tipVi = "Với người thân thân thiết (爸爸、媽媽、我家), tiếng Hoa thường lược bỏ 「的」."
        ),
        "g1_l5" to LessonGrammar(
            titleZh = "疑問助詞「嗎」",
            titleVi = "Câu hỏi Có/Không với 「嗎」",
            pattern = "陳述句 + 嗎？",
            explanationVi = "Để biến bất kỳ câu khẳng định nào thành câu hỏi Có/Không, chỉ cần thêm trợ từ 「嗎」 (˙ㄇㄚ) vào cuối câu và giữ nguyên trật tự từ, không cần đảo ngữ.",
            examples = listOf(
                GrammarExample("你好嗎？我很好，謝謝你。", "ㄋㄧˇ ㄏㄠˇ ˙ㄇㄚ？ㄨㄛˇ ㄏㄣˇ ㄏㄠˇ，ㄒㄧㄝˋ ˙ㄒㄧㄝ ㄋㄧˇ。", "Bạn khỏe không? Tôi rất khỏe, cảm ơn bạn."),
                GrammarExample("這是你的書嗎？", "ㄓㄜˋ ㄕˋ ㄋㄧˇ ˙ㄉㄜ ㄕㄨ ˙ㄇㄚ？", "Đây là sách của bạn phải không?")
            ),
            tipVi = "Ở Đài Loan khi ai nói 「謝謝」, người bản xứ thường đáp 「不會！」 (không có gì) thay cho 「不客氣」."
        ),
        "g1_l6" to LessonGrammar(
            titleZh = "「是」與「叫」自我介紹",
            titleVi = "Giới thiệu bản thân với 「是」 & 「叫」",
            pattern = "我 + 是 + 國籍/身分 ／ 我 + 叫 + 名字",
            explanationVi = "Dùng 「是」 (là) cho quốc tịch, nghề nghiệp hoặc danh từ chung; dùng 「叫」 (tên là) khi giới thiệu tên riêng. Hỏi tên người khác dùng 「你叫什麼名字？」.",
            examples = listOf(
                GrammarExample("我是越南人，我叫阿明。", "ㄨㄛˇ ㄕˋ ㄩㄝˋ ㄋㄢˊ ㄖㄣˊ，ㄨㄛˇ ㄐㄧㄠˋ ㄚ ㄇㄧㄥˊ。", "Tôi là người Việt Nam, tôi tên là A Minh."),
                GrammarExample("你叫什麼名字呢？", "ㄋㄧˇ ㄐㄧㄠˋ ㄕㄣˊ ˙ㄇㄜ ㄇㄧㄥˊ ˙ㄗ ˙ㄋㄜ？", "Bạn tên là gì thế?")
            ),
            tipVi = "Phủ định của 「是」 là 「不是」; thêm 「呢」 ở cuối câu hỏi giúp giọng điệu thân thiện, mềm mại hơn."
        ),
        "g1_l7" to LessonGrammar(
            titleZh = "疊字形容詞與「很／好」",
            titleVi = "Tính từ láy & nhấn mạnh với 「很／好多」",
            pattern = "疊字形容詞 + 的 + 名詞 ／ 好多 + 名詞",
            explanationVi = "Tiếng Hoa rất thích lặp lại tính từ ngắn để tạo cảm giác dễ thương, sinh động: 「亮亮的」 (sáng lấp lánh). Khi nói 'rất nhiều', dùng 「很多」 hoặc khẩu ngữ Đài Loan 「好多」.",
            examples = listOf(
                GrammarExample("天上有亮亮的太陽。", "ㄊㄧㄢ ㄕㄤˋ ㄧㄡˇ ㄌㄧㄤˋ ㄌㄧㄤˋ ˙ㄉㄜ ㄊㄞˋ ㄧㄤˊ。", "Trên trời có ông mặt trời sáng rực."),
                GrammarExample("晚上有好多小星星。", "ㄨㄢˇ ㄕㄤˋ ㄧㄡˇ ㄏㄠˇ ㄉㄨㄛ ㄒㄧㄠˇ ㄒㄧㄥ ㄒㄧㄥ。", "Buổi tối có rất nhiều ngôi sao nhỏ.")
            ),
            tipVi = "Nhớ đặt cụm mô tả + 「的」 trước danh từ: 「星星」 nhỏ → 「小星星」."
        ),
        "g1_l8" to LessonGrammar(
            titleZh = "「搭」交通工具與「真」",
            titleVi = "Đi phương tiện 「搭」 & cảm thán 「真」",
            pattern = "搭 + 交通工具 + 去 + 地點 ／ 主語 + 真 + 形容詞",
            explanationVi = "Ở Đài Loan dùng động từ 「搭」 (dā) cho mọi phương tiện công cộng (火車、高鐵、捷運、公車). Phó từ 「真」 (thật là) dùng để cảm thán khen ngợi.",
            examples = listOf(
                GrammarExample("我們搭火車去看風景。", "ㄨㄛˇ ˙ㄇㄣ ㄉㄚ ㄏㄨㄛˇ ㄔㄜ ㄑㄩˋ ㄎㄢˋ ㄈㄥ ㄐㄧㄥˇ。", "Chúng tôi đi tàu hỏa để ngắm cảnh."),
                GrammarExample("台灣的山水真美。", "ㄊㄞˊ ㄨㄢ ˙ㄉㄜ ㄕㄢ ㄕㄨㄟˇ ㄓㄣ ㄇㄟˇ。", "Núi sông Đài Loan thật đẹp.")
            ),
            tipVi = "Trong cấu trúc liên động 「搭火車去看風景」, hành động phương tiện luôn đặt TRƯỚC hành động mục đích."
        ),
        "g1_l9" to LessonGrammar(
            titleZh = "「了」表變化與「喜歡」",
            titleVi = "Trợ từ 「了」 chỉ sự thay đổi & động từ 「喜歡」",
            pattern = "情況 + 了 ／ 主語 + 喜歡 + (在地點) + 動詞",
            explanationVi = "Chữ 「了」 (˙ㄌㄜ) ở cuối câu diễn tả một trạng thái mới vừa xảy ra (Mùa xuân đến rồi!). Khi nói thích làm gì ở đâu, đặt cụm 「在 + địa điểm」 TRƯỚC động từ chính.",
            examples = listOf(
                GrammarExample("春天來了，花園好熱鬧。", "ㄔㄨㄣ ㄊㄧㄢ ㄌㄞˊ ˙ㄌㄜ，ㄏㄨㄚ ㄩㄢˊ ㄏㄠˇ ㄖㄜˋ ㄋㄠˋ。", "Mùa xuân đến rồi, vườn hoa thật nhộn nhịp."),
                GrammarExample("大家喜歡在樹下看書。", "ㄉㄚˋ ㄐㄧㄚ ㄒㄧˇ ㄏㄨㄢ ㄗㄞˋ ㄕㄨˋ ㄒㄧㄚˋ ㄎㄢˋ ㄕㄨ。", "Mọi người thích đọc sách dưới gốc cây.")
            ),
            tipVi = "Người Việt hay nói nhầm 「看書在樹下」; trật tự đúng của tiếng Hoa là 「在樹下看書」."
        ),
        "g1_l10" to LessonGrammar(
            titleZh = "動物量詞「隻・匹」與「在」",
            titleVi = "Lượng từ động vật (隻/匹) & đang làm gì 「在」",
            pattern = "數量 + 隻/匹 + 動物 ／ 主語 + 在 + 動詞",
            explanationVi = "Đa số động vật nhỏ dùng lượng từ 「隻」 (zhī: con mèo, con chim), riêng ngựa dùng 「匹」 (pǐ). Thêm 「在」 ngay trước động từ để diễn tả hành động đang diễn ra.",
            examples = listOf(
                GrammarExample("水裡有紅色的金魚在游泳。", "ㄕㄨㄟˇ ㄌㄧˇ ㄧㄡˇ ㄏㄨㄥˊ ㄙㄜˋ ˙ㄉㄜ ㄐㄧㄣ ㄩˊ ㄗㄞˋ ㄧㄡˊ ㄩㄥˇ。", "Dưới nước có con cá vàng màu đỏ đang bơi."),
                GrammarExample("樹上有一隻藍色的小鳥。", "ㄕㄨˋ ㄕㄤˋ ㄧㄡˇ ㄧˋ ㄓ ㄌㄢˊ ㄙㄜˋ ˙ㄉㄜ ㄒㄧㄠˇ ㄋㄧㄠˇ。", "Trên cây có một chú chim nhỏ màu xanh lam.")
            ),
            tipVi = "Đừng quên phân biệt 「在 + 地點 + 動詞」 (ở đâu làm gì) và 「在 + 動詞」 (đang làm gì)."
        ),

        // ==================== GRADE 2 ====================
        "g2_l1" to LessonGrammar(
            titleZh = "時間副詞的位置",
            titleVi = "Vị trí từ chỉ thời gian trong câu",
            pattern = "主語 + 時間 + 去/做什麼 (hoặc 時間 + 主語 + 動詞)",
            explanationVi = "Trong tiếng Hoa, từ chỉ thời gian (早上七點半、今天…) KHÔNG BAO GIỜ đứng ở cuối câu như tiếng Việt. Nó luôn đứng ngay trước hoặc ngay sau chủ ngữ.",
            examples = listOf(
                GrammarExample("早上七點半，我去學校。", "ㄗㄠˇ ㄕㄤˋ ㄑㄧ ㄉㄧㄢˇ ㄅㄢˋ，ㄨㄛˇ ㄑㄩˋ ㄒㄩㄝˊ ㄒㄧㄠˋ。", "7 giờ rưỡi sáng, tôi đi đến trường."),
                GrammarExample("我們一起念注音、學國字。", "ㄨㄛˇ ˙ㄇㄣ ㄧˋ ㄑㄧˇ ㄋㄧㄢˋ ㄓㄨˋ ㄧㄣ、ㄒㄩㄝˊ ㄍㄨㄛˊ ㄗˋ。", "Chúng tôi cùng nhau đọc Chú Âm, học chữ Hán.")
            ),
            tipVi = "「一起」 (cùng nhau) cũng luôn đứng TRƯỚC động từ: 「一起學中文」."
        ),
        "g2_l2" to LessonGrammar(
            titleZh = "「把／用」與「得」補語",
            titleVi = "Bổ ngữ trạng thái 「動詞 + 得 + 形容詞」",
            pattern = "主語 + 動詞 + 得 + 程度副詞/形容詞",
            explanationVi = "Muốn đánh giá một hành động làm như thế nào (viết đẹp, đọc nhanh, hát hay), đặt chữ 「得」 (˙ㄉㄜ) ngay sau động từ rồi mới tới tính từ nhận xét.",
            examples = listOf(
                GrammarExample("他寫國字寫得很整齊。", "ㄊㄚ ㄒㄧㄝˇ ㄍㄨㄛˊ ㄗˋ ㄒㄧㄝˇ ˙ㄉㄜ ㄏㄣˇ ㄓㄥˇ ㄑㄧˊ。", "Bạn ấy viết chữ Hán rất ngay ngắn."),
                GrammarExample("我打開書包拿出鉛筆。", "ㄨㄛˇ ㄉㄚˇ ㄎㄞ ㄕㄨ ㄅㄠ ㄋㄚˊ ㄔㄨ ㄑㄧㄢ ㄅㄧˇ。", "Tôi mở cặp sách lấy bút chì ra.")
            ),
            tipVi = "Lưu ý khi có tân ngữ (寫國字), ta thường lặp lại động từ trước 「得」: 「寫國字寫得很好看」."
        ),
        "g2_l3" to LessonGrammar(
            titleZh = "比喻句「好像……一樣」",
            titleVi = "So sánh ví von 「好像……一樣」",
            pattern = "A + 好像 + B + 一樣 (+ 形容詞)",
            explanationVi = "Dùng mẫu câu 「好像……一樣」 để ví von hai sự vật giống hệt nhau (giống như… vậy). Giữa 「好像」 và 「一樣」 là hình ảnh bạn muốn so sánh.",
            examples = listOf(
                GrammarExample("黑板上的圖畫好像彩虹一樣漂亮。", "ㄏㄟ ㄅㄢˇ ㄕㄤˋ ˙ㄉㄜ ㄊㄨˊ ㄏㄨㄚˋ ㄏㄠˇ ㄒㄧㄤˋ ㄘㄞˇ ㄏㄨㄥˊ ㄧˊ ㄧㄤˋ ㄆㄧㄠˋ ˙ㄌㄧㄤ。", "Bức tranh trên bảng đen đẹp như cầu vồng vậy."),
                GrammarExample("老師用紅筆寫生詞。", "ㄌㄠˇ ㄕ ㄩㄥˋ ㄏㄨㄥˊ ㄅㄧˇ ㄒㄧㄝˇ ㄕㄥ ㄘˊ。", "Cô giáo dùng bút đỏ viết từ mới.")
            ),
            tipVi = "Mẫu 「用 + dụng cụ + động từ」 có nghĩa là 'dùng cái gì để làm gì'."
        ),
        "g2_l4" to LessonGrammar(
            titleZh = "提議助詞「吧」與「再」",
            titleVi = "Câu rủ rê với 「吧」 & hành động tiếp theo 「再」",
            pattern = "我們去 + 動詞 + 吧！ ／ 動詞1 + 完 + 再 + 動詞2",
            explanationVi = "Đặt trợ từ 「吧」 (˙ㄅㄚ) cuối câu để rủ rê, đề xuất một cách thân thiện ('nhé/nha'). Chữ 「再」 dùng để nối hai hành động xảy ra tuần tự (làm A xong rồi mới làm B).",
            examples = listOf(
                GrammarExample("肚子好餓，我們去吃午飯吧！", "ㄉㄨˋ ˙ㄗ ㄏㄠˇ ㄜˋ，ㄨㄛˇ ˙ㄇㄣ ㄑㄩˋ ㄔ ㄨˇ ㄈㄢˋ ˙ㄅㄚ！", "Đói bụng quá, tụi mình đi ăn trưa nhé!"),
                GrammarExample("吃完飯再喝一杯熱茶。", "ㄔ ㄨㄢˊ ㄈㄢˋ ㄗㄞˋ ㄏㄜ ㄧˋ ㄅㄟ ㄖㄜˋ ㄔㄚˊ。", "Ăn cơm xong rồi uống thêm một ly trà nóng.")
            ),
            tipVi = "Ở Đài Loan, chữ 「魯」 trong 「魯肉飯」 cũng thường được viết là 「滷肉飯」 và đều đọc là 「ㄌㄨˇ ㄖㄡˋ ㄈㄢˋ」."
        ),
        "g2_l5" to LessonGrammar(
            titleZh = "轉折詞「不過」與「才不會」",
            titleVi = "Chuyển ý nhẹ 「不過」 & mục đích 「才不會」",
            pattern = "A，不過 + B ／ 不能……，才不會……",
            explanationVi = "「不過」 (tuy nhiên/nhưng mà) nối câu chuyển ý nhẹ nhàng trong giao tiếp Đài Loan (mềm hơn 但是). 「才不會」 nghĩa là 'mới không bị…', chỉ kết quả tránh điều không mong muốn.",
            examples = listOf(
                GrammarExample("我喜歡微糖少冰，不過不能喝太多。", "ㄨㄛˇ ㄒㄧˇ ㄏㄨㄢ ㄨㄟˊ ㄊㄤˊ ㄕㄠˇ ㄅㄧㄥ，ㄅㄨˊ ㄍㄨㄛˋ ㄅㄨˋ ㄋㄥˊ ㄏㄜ ㄊㄞˋ ㄉㄨㄛ。", "Tôi thích ít đường ít đá, nhưng không được uống quá nhiều."),
                GrammarExample("甜點少吃，才不會蛀牙。", "ㄊㄧㄢˊ ㄉㄧㄢˇ ㄕㄠˇ ㄔ，ㄘㄞˊ ㄅㄨˊ ㄏㄨㄟˋ ㄓㄨˋ ㄧㄚˊ。", "Ăn ít đồ ngọt mới không bị sâu răng.")
            ),
            tipVi = "Phó từ 「太 + 形容詞」 (quá mức) khi đi với 「不能/不要」 thường diễn tả lời khuyên đừng làm quá nhiều."
        ),
        "g2_l6" to LessonGrammar(
            titleZh = "「多/少 + 動詞」與「才會」",
            titleVi = "Khuyên nhủ 「多/少 + V」 & điều kiện 「才會」",
            pattern = "多 + 動詞 + 名詞，……才會……",
            explanationVi = "Đặt 「多」 (nhiều) hoặc 「少」 (ít) ngay trước động từ để khuyên ai đó làm gì nhiều hơn hoặc ít đi. Cụm 「才會」 biểu thị điều kiện cần có để đạt kết quả tốt.",
            examples = listOf(
                GrammarExample("多吃蔬菜水果，身體才會健康。", "ㄉㄨㄛ ㄔ ㄕㄨ ㄘㄞˋ ㄕㄨㄟˇ ㄍㄨㄛˇ，ㄕㄣ ㄊㄧˇ ㄘㄞˊ ㄏㄨㄟˋ ㄐㄧㄢˋ ㄎㄤ。", "Ăn nhiều rau củ trái cây, cơ thể mới khỏe mạnh được."),
                GrammarExample("夏天的西瓜多汁又甜。", "ㄒㄧㄚˋ ㄊㄧㄢ ˙ㄉㄜ ㄒㄧ ㄍㄨㄚ ㄉㄨㄛ ㄓ ㄧㄡˋ ㄊㄧㄢˊ。", "Dưa hấu mùa hè vừa nhiều nước vừa ngọt.")
            ),
            tipVi = "Trong câu 「少喝飲料、多喝水」, không đặt 「多/少」 sau động từ."
        ),
        "g2_l7" to LessonGrammar(
            titleZh = "「和／跟」連接與時間順序",
            titleVi = "Liên từ 「和/跟」 & chuỗi thời gian",
            pattern = "A + 和/跟 + B + 去 + 地點 + 動詞",
            explanationVi = "Để nối hai người hoặc hai danh từ ('và/cùng'), dùng 「和」 (ở Đài Loan đọc là hàn ㄏㄢˋ) hoặc 「跟」 (gēn, rất phổ biến khi nói). Các trạng từ thời gian 「昨天、今天、明天」 đứng ở đầu câu.",
            examples = listOf(
                GrammarExample("昨天下午，我和同學去圖書館看書。", "ㄗㄨㄛˊ ㄊㄧㄢ ㄒㄧㄚˋ ㄨˇ，ㄨㄛˇ ㄏㄢˋ ㄊㄨㄥˊ ㄒㄩㄝˊ ㄑㄩˋ ㄊㄨˊ ㄕㄨ ㄍㄨㄢˇ ㄎㄢˋ ㄕㄨ。", "Chiều hôm qua, tôi và bạn cùng lớp đến thư viện đọc sách."),
                GrammarExample("明天爸爸要帶我去爬山。", "ㄇㄧㄥˊ ㄊㄧㄢ ㄅㄚˋ ˙ㄅㄚ ㄧㄠˋ ㄉㄞˋ ㄨㄛˇ ㄑㄩˋ ㄆㄚˊ ㄕㄢ。", "Ngày mai bố sẽ dẫn tôi đi leo núi.")
            ),
            tipVi = "Chữ 「和」 ở Đài Loan phát âm chuẩn là ㄏㄢˋ (hàn), còn khi nói chuyện với bạn bè dùng 「跟」 càng tự nhiên hơn."
        ),
        "g2_l8" to LessonGrammar(
            titleZh = "時間問句「幾點幾分」",
            titleVi = "Cách hỏi & trả lời giờ giấc",
            pattern = "現在幾點幾分？ → 現在 + 時段 + X點Y分",
            explanationVi = "Dùng 「幾點」 (mấy giờ), 「幾分」 (mấy phút), 「半」 (rưỡi = 30 phút) để nói giờ. Buổi trong ngày (早上、下午、晚上) luôn đứng TRƯỚC con số giờ.",
            examples = listOf(
                GrammarExample("請問現在幾點幾分？", "ㄑㄧㄥˇ ㄨㄣˋ ㄒㄧㄢˋ ㄗㄞˋ ㄐㄧˇ ㄉㄧㄢˇ ㄐㄧˇ ㄈㄣ？", "Xin hỏi bây giờ là mấy giờ mấy phút ạ?"),
                GrammarExample("現在是早上八點十分。", "ㄒㄧㄢˋ ㄗㄞˋ ㄕˋ ㄗㄠˇ ㄕㄤˋ ㄅㄚ ㄉㄧㄢˇ ㄕˊ ㄈㄣ。", "Bây giờ là 8 giờ 10 phút sáng.")
            ),
            tipVi = "Nhớ dùng 「兩點」 (liǎng diǎn) cho 2 giờ, không nói 「二點」!"
        ),
        "g2_l9" to LessonGrammar(
            titleZh = "「一……就……」連鎖句",
            titleVi = "Câu liên tiếp tức thời 「一……就……」",
            pattern = "A 一 + 動詞，就 + 結果",
            explanationVi = "Cấu trúc 「一……就……」 diễn tả hai sự việc xảy ra sát nhau: hễ điều thứ nhất vừa diễn ra thì kết quả thứ hai lập tức ập tới.",
            examples = listOf(
                GrammarExample("大風一吹，就開始下大雨了。", "ㄉㄚˋ ㄈㄥ ㄧˋ ㄔㄨㄟ，ㄐㄧㄡˋ ㄎㄞ ㄕˇ ㄒㄧㄚˋ ㄉㄚˋ ㄩˇ ˙ㄌㄜ。", "Gió lớn vừa thổi là trời bắt đầu mưa to ngay."),
                GrammarExample("出門最好帶著雨傘。", "ㄔㄨ ㄇㄣˊ ㄗㄨㄟˋ ㄏㄠˇ ㄉㄞˋ ˙ㄓㄜ ㄩˇ ㄙㄢˇ。", "Ra ngoài tốt nhất là mang theo ô (dù).")
            ),
            tipVi = "「最好」 (tốt nhất nên) rất hay dùng để đưa ra lời khuyên nhẹ nhàng."
        ),
        "g2_l10" to LessonGrammar(
            titleZh = "可能補語「V得懂／V不懂」",
            titleVi = "Bổ ngữ khả năng 「聽得懂 / 看得懂」",
            pattern = "動詞 + 得 + 結果（肯定） ／ 動詞 + 不 + 結果（否定）",
            explanationVi = "Thêm 「得」 giữa động từ và kết quả để nói 'có khả năng làm được'; thay bằng 「不」 để nói 'không làm được'. Ví dụ: 聽得懂 (nghe hiểu), 聽不懂 (nghe không hiểu).",
            examples = listOf(
                GrammarExample("我很快就能聽得懂了。", "ㄨㄛˇ ㄏㄣˇ ㄎㄨㄞˋ ㄐㄧㄡˋ ㄋㄥˊ ㄊㄧㄥ ˙ㄉㄜ ㄉㄨㄥˇ ˙ㄌㄜ。", "Tôi sẽ nhanh chóng nghe hiểu được thôi."),
                GrammarExample("這個字我看不懂，請教我。", "ㄓㄜˋ ˙ㄍㄜ ㄗˋ ㄨㄛˇ ㄎㄢˋ ㄅㄨˋ ㄉㄨㄥˇ，ㄑㄧㄥˇ ㄐㄧㄠ ㄨㄛˇ。", "Chữ này tôi đọc không hiểu, xin chỉ giúp tôi.")
            ),
            tipVi = "Cũng có thể lặp động từ 「看一看」 (nhìn một chút) để giọng điệu nhẹ nhàng, tự nhiên."
        ),

        // ==================== GRADE 3 ====================
        "g3_l1" to LessonGrammar(
            titleZh = "「只要……就……」條件句",
            titleVi = "Câu điều kiện đủ 「只要……就……」",
            pattern = "只要 + 條件，就 + 結果",
            explanationVi = "Dùng 「只要……就……」 (chỉ cần… là có thể…) để nêu một điều kiện rất đơn giản nhưng đủ mang lại kết quả mong muốn.",
            examples = listOf(
                GrammarExample("只要刷一張悠遊卡就能輕鬆搭車。", "ㄓˇ ㄧㄠˋ ㄕㄨㄚ ㄧˋ ㄓㄤ ㄧㄡ ㄧㄡˊ ㄎㄚˇ ㄐㄧㄡˋ ㄋㄥˊ ㄑㄧㄥ ㄙㄨㄥ ㄉㄚ ㄔㄜ。", "Chỉ cần quẹt một thẻ EasyCard là có thể đi xe dễ dàng."),
                GrammarExample("在台灣出門搭車非常方便。", "ㄗㄞˋ ㄊㄞˊ ㄨㄢ ㄔㄨ ㄇㄣˊ ㄉㄚ ㄔㄜ ㄈㄟ ㄔㄤˊ ㄈㄤ ㄅㄧㄢˋ。", "Ở Đài Loan ra ngoài đi xe rất tiện lợi.")
            ),
            tipVi = "Lượng từ cho thẻ, giấy, ảnh phẳng như 悠遊卡 là 「張」 (zhāng)."
        ),
        "g3_l2" to LessonGrammar(
            titleZh = "「從……往……」指路句",
            titleVi = "Hỏi đường & chỉ hướng 「從……往……」",
            pattern = "從 + 起點 + 往 + 方向 + 走／轉",
            explanationVi = "Khi chỉ đường, dùng 「從」 (từ) nêu điểm xuất phát và 「往」 (về phía) nêu phương hướng di chuyển (往前走 đi thẳng, 往左轉 rẽ trái, 往右轉 rẽ phải).",
            examples = listOf(
                GrammarExample("你從這條馬路往前走，再往左轉。", "ㄋㄧˇ ㄘㄨㄥˊ ㄓㄜˋ ㄊㄧㄠˊ ㄇㄚˇ ㄌㄨˋ ㄨㄤˇ ㄑㄧㄢˊ ㄗㄡˇ，ㄗㄞˋ ㄨㄤˇ ㄗㄨㄛˇ ㄓㄨㄢˇ。", "Bạn đi thẳng theo con đường này, rồi rẽ trái."),
                GrammarExample("車站就在麵包店後面。", "ㄔㄜ ㄓㄢˋ ㄐㄧㄡˋ ㄗㄞˋ ㄇㄧㄢˋ ㄅㄠ ㄉㄧㄢˋ ㄏㄡˋ ㄇㄧㄢˋ。", "Nhà ga nằm ngay phía sau tiệm bánh mì.")
            ),
            tipVi = "Ở Đài Loan luôn mở lời hỏi đường bằng 「不好意思，請問……」 để thể hiện phép lịch sự."
        ),
        "g3_l3" to LessonGrammar(
            titleZh = "方位詞「在／放著」",
            titleVi = "Vị trí không gian 上・下・裡・外",
            pattern = "A + 在 + B + 方位詞 ／ B + 方位詞 + 放著 + A",
            explanationVi = "Trong tiếng Hoa, từ chỉ vị trí (上面、下面、裡面、外面) luôn đặt SAU danh từ mốc (như 「桌子下面」 = dưới bàn, ngược với tiếng Việt). Dùng 「放著」 để miêu tả đồ vật đang được đặt yên ở đó.",
            examples = listOf(
                GrammarExample("書桌上面放著課本。", "ㄕㄨ ㄓㄨㄛ ㄕㄤˋ ㄇㄧㄢˋ ㄈㄤˋ ˙ㄓㄜ ㄎㄜˋ ㄅㄣˇ。", "Trên mặt bàn học có đặt sách giáo khoa."),
                GrammarExample("上下車的時候，記得先下後上。", "ㄕㄤˋ ㄒㄧㄚˋ ㄔㄜ ˙ㄉㄜ ㄕˊ ㄏㄡˋ，ㄐㄧˋ ˙ㄉㄜ ㄒㄧㄢ ㄒㄧㄚˋ ㄏㄡˋ ㄕㄤˋ。", "Khi lên xuống xe, nhớ xuống trước lên sau.")
            ),
            tipVi = "Mẫu 「……的時候」 (khi/lúc…) luôn đặt ngay sau hành động hoặc danh từ thời gian."
        ),
        "g3_l4" to LessonGrammar(
            titleZh = "「……就會……」與空間描寫",
            titleVi = "Mô tả không gian & kết quả 「……就會……」",
            pattern = "動作1，就會 + 結果",
            explanationVi = "Cấu trúc 「就會」 diễn tả kết quả tự nhiên sẽ xảy ra ngay sau một hành động (cứ mở cửa sổ ra là nắng sẽ chiếu vào).",
            examples = listOf(
                GrammarExample("走進大門，就會看見寬敞的客廳。", "ㄗㄡˇ ㄐㄧㄣˋ ㄉㄚˋ ㄇㄣˊ，ㄐㄧㄡˋ ㄏㄨㄟˋ ㄎㄢˋ ㄐㄧㄢˋ ㄎㄨㄢ ㄔㄤˇ ˙ㄉㄜ ㄎㄜˋ ㄊㄧㄥ。", "Bước vào cửa lớn là sẽ nhìn thấy phòng khách rộng rãi."),
                GrammarExample("我的房間有一扇明亮的窗戶。", "ㄨㄛˇ ˙ㄉㄜ ㄈㄤˊ ㄐㄧㄢ ㄧㄡˇ ㄧˊ ㄕㄢˋ ㄇㄧㄥˊ ㄌㄧㄤˋ ˙ㄉㄜ ㄔㄨㄤ ㄏㄨˋ。", "Phòng của tôi có một khung cửa sổ sáng sủa.")
            ),
            tipVi = "Lượng từ cho cửa sổ, cửa lớn là 「扇」 (shàn)."
        ),
        "g3_l5" to LessonGrammar(
            titleZh = "遞進句「不但……還……」",
            titleVi = "Câu tăng tiến 「不但……還……」",
            pattern = "主語 + 不但可以 + A，還可以 + B",
            explanationVi = "Dùng 「不但……還（而且）……」 để nối hai ý bổ sung theo chiều tăng dần ('không những… mà còn…'). Nếu cùng một chủ ngữ, đặt 「不但」 sau chủ ngữ.",
            examples = listOf(
                GrammarExample("店裡不但可以買飲料，還可以寄包裹。", "ㄉㄧㄢˋ ㄌㄧˇ ㄅㄨˊ ㄉㄢˋ ㄎㄜˇ ㄧˇ ㄇㄞˇ ㄧㄣˇ ㄌㄧㄠˋ，ㄏㄞˊ ㄎㄜˇ ㄧˇ ㄐㄧˋ ㄅㄠ ㄍㄨㄛˇ。", "Trong tiệm không những mua được đồ uống, mà còn gửi được bưu kiện."),
                GrammarExample("走幾步路就有一家便利商店。", "ㄗㄡˇ ㄐㄧˇ ㄅㄨˋ ㄌㄨˋ ㄐㄧㄡˋ ㄧㄡˇ ㄧˋ ㄐㄧㄚ ㄅㄧㄢˋ ㄌㄧˋ ㄕㄤ ㄉㄧㄢˋ。", "Đi vài bước là đã có một cửa hàng tiện lợi.")
            ),
            tipVi = "Lượng từ cho cửa hàng, nhà hàng, công ty là 「家」 (jiā)."
        ),
        "g3_l6" to LessonGrammar(
            titleZh = "「又……又……」與詢問價格",
            titleVi = "Kết hợp tính chất 「又……又……」 & hỏi giá",
            pattern = "又 + 形容詞1 + 又 + 形容詞2 ／ ……多少錢？",
            explanationVi = "Mẫu 「又 A 又 B」 diễn tả một sự vật đồng thời có cả hai tính chất (vừa rẻ vừa ngon). Dùng 「多少錢」 ở cuối câu để hỏi giá tiền.",
            examples = listOf(
                GrammarExample("這家店的水果又便宜又好。", "ㄓㄜˋ ㄐㄧㄚ ㄉㄧㄢˋ ˙ㄉㄜ ㄕㄨㄟˇ ㄍㄨㄛˇ ㄧㄡˋ ㄆㄧㄢˊ ㄧˊ ㄧㄡˋ ㄏㄠˇ。", "Trái cây của tiệm này vừa rẻ vừa ngon."),
                GrammarExample("老闆，請問這個芒果多少錢？", "ㄌㄠˇ ㄅㄢˇ，ㄑㄧㄥˇ ㄨㄣˋ ㄓㄜˋ ˙ㄍㄜ ㄇㄤˊ ㄍㄨㄛˇ ㄉㄨㄛ ㄕㄠˇ ㄑㄧㄢˊ？", "Ông chủ ơi, xin hỏi quả xoài này bao nhiêu tiền ạ?")
            ),
            tipVi = "Ở Đài Loan từ 「便宜」 đọc là 「ㄆㄧㄢˊ ㄧˊ」 (pián yí), thanh 2 ở cả hai chữ!"
        ),
        "g3_l7" to LessonGrammar(
            titleZh = "轉折句「雖然……卻……」",
            titleVi = "Nhượng bộ 「雖然……卻……」 (mặc dù… nhưng…)",
            pattern = "雖然 + 讓步，卻（但是）+ 轉折",
            explanationVi = "Cặp liên từ 「雖然……卻……」 (hoặc 「但是」) nối hai vế đối lập nhau. Chữ 「卻」 (què) nghe văn viết và giàu sắc thái hơn 「但是」, luôn đứng trước động từ/tính từ.",
            examples = listOf(
                GrammarExample("冬天雖然比較冷，卻適合喝熱湯。", "ㄉㄨㄥ ㄊㄧㄢ ㄙㄨㄟ ㄖㄢˊ ㄅㄧˇ ㄐㄧㄠˋ ㄌㄥˇ，ㄑㄩㄝˋ ㄕˋ ㄏㄜˊ ㄏㄜ ㄖㄜˋ ㄊㄤ。", "Mùa đông tuy hơi lạnh, nhưng lại thích hợp uống canh nóng."),
                GrammarExample("山上的楓葉會慢慢變紅。", "ㄕㄢ ㄕㄤˋ ˙ㄉㄜ ㄈㄥ ㄧㄝˋ ㄏㄨㄟˋ ㄇㄢˋ ㄇㄢˋ ㄅㄧㄢˋ ㄏㄨㄥˊ。", "Lá phong trên núi sẽ dần dần chuyển đỏ.")
            ),
            tipVi = "Chữ 「比較」 (khá/hơi/tương đối) làm dịu tính từ đi, rất hay dùng trong tiếng Hoa Đài Loan."
        ),
        "g3_l8" to LessonGrammar(
            titleZh = "假設句「如果……千萬要……」",
            titleVi = "Giả thiết 「如果……」 & dặn dò 「千萬要」",
            pattern = "如果 + 條件，千萬要 / 千萬別 + 動詞",
            explanationVi = "Dùng 「如果」 để nêu tình huống giả định ('nếu như…'). Theo sau bằng 「千萬要」 (nhất định phải…) hoặc 「千萬別」 (tuyệt đối đừng…) để nhấn mạnh lời khuyên an toàn.",
            examples = listOf(
                GrammarExample("如果騎機車，千萬要戴上安全帽。", "ㄖㄨˊ ㄍㄨㄛˇ ㄑㄧˊ ㄐㄧ ㄔㄜ，ㄑㄧㄢ ㄨㄢˋ ㄧㄠˋ ㄉㄞˋ ㄕㄤˋ ㄢ ㄑㄩㄢˊ ㄇㄠˋ。", "Nếu đi xe máy, nhất định phải đội mũ bảo hiểm."),
                GrammarExample("出門前要看天氣穿衣服。", "ㄔㄨ ㄇㄣˊ ㄑㄧㄢˊ ㄧㄠˋ ㄎㄢˋ ㄊㄧㄢ ㄑㄧˋ ㄔㄨㄢ ㄧ ˙ㄈㄨ。", "Trước khi ra ngoài cần xem thời tiết để mặc áo quần.")
            ),
            tipVi = "Động từ mặc/đội khác nhau: 「穿」 (quần áo/giày), 「戴」 (mũ bảo hiểm/kính/khẩu trang)."
        ),
        "g3_l9" to LessonGrammar(
            titleZh = "程度補語「……得快……了」",
            titleVi = "Mức độ cảm xúc 「形容詞 + 得 + ……」",
            pattern = "主語 + 形容詞/動詞 + 得 + 程度描述",
            explanationVi = "Khi muốn miêu tả cảm xúc mạnh đến mức nào (buồn đến sắp khóc), đặt 「得」 sau tính từ rồi nối với biểu hiện hoặc mức độ kết quả.",
            examples = listOf(
                GrammarExample("考試考不好時，她難過得快哭出來了。", "ㄎㄠˇ ㄕˋ ㄎㄠˇ ㄅㄨˋ ㄏㄠˇ ㄕˊ，ㄊㄚ ㄋㄢˊ ㄍㄨㄛˋ ˙ㄉㄜ ㄎㄨㄞˋ ㄎㄨ ㄔㄨ ㄌㄞˊ ˙ㄌㄜ。", "Khi thi không tốt, cô ấy buồn đến mức sắp bật khóc."),
                GrammarExample("聽到鼓勵，她立刻破涕為笑。", "ㄊㄧㄥ ㄉㄠˋ ㄍㄨˇ ㄌㄧˋ，ㄊㄚ ㄌㄧˋ ㄎㄜˋ ㄆㄛˋ ㄊㄧˋ ㄨㄟˊ ㄒㄧㄠˋ。", "Nghe thấy lời động viên, cô ấy lập tức nín khóc mỉm cười.")
            ),
            tipVi = "Phó từ 「立刻」 (ngay lập tức) luôn đặt trước động từ hoặc thành ngữ miêu tả hành động."
        ),
        "g3_l10" to LessonGrammar(
            titleZh = "並列結構「……和……各有特色」",
            titleVi = "So sánh đối chiếu 「各」 & 「更」",
            pattern = "A 和 B + 各有 + 名詞 ／ ……更讓人 + 動詞",
            explanationVi = "Dùng 「各」 (gè - mỗi bên) để tổng hợp nét riêng của từng vùng miền. Chữ 「更」 (gèng - càng/hơn nữa) đẩy cảm xúc lên một bậc cao hơn.",
            examples = listOf(
                GrammarExample("台灣的北部和南部各有特色。", "ㄊㄞˊ ㄨㄢ ˙ㄉㄜ ㄅㄟˇ ㄅㄨˋ ㄏㄢˋ ㄋㄢˊ ㄅㄨˋ ㄍㄜˋ ㄧㄡˇ ㄊㄜˋ ㄙㄜˋ。", "Miền Bắc và miền Nam Đài Loan mỗi nơi đều có nét đặc sắc riêng."),
                GrammarExample("東部的海岸更讓人流連忘返。", "ㄉㄨㄥ ㄅㄨˋ ˙ㄉㄜ ㄏㄞˇ ㄢˋ ㄍㄥˋ ㄖㄤˋ ㄖㄣˊ ㄌㄧㄡˊ ㄌㄧㄢˊ ㄨㄤˋ ㄈㄢˇ。", "Bờ biển miền Đông càng khiến người ta quyến luyến không muốn rời.")
            ),
            tipVi = "Cụm 「讓人 + 動/形」 nghĩa là 'khiến người ta cảm thấy…', rất tự nhiên trong văn tả cảnh."
        )
    )
}
