package com.example.data

import com.example.model.GrammarExample
import com.example.model.LessonGrammar

/**
 * Curated Taiwan Traditional Chinese grammar explanations for Grades 4–6 (30 lessons),
 * written clearly for Vietnamese learners with MOE Zhuyin (neutral tone dot ˙ precedes syllable).
 */
object LessonGrammarGrade4To6Data {
    val byLessonId: Map<String, LessonGrammar> = mapOf(
        // ==================== GRADE 4 ====================
        "g4_l1" to LessonGrammar(
            titleZh = "「從……到……」與「最」",
            titleVi = "Khoảng cách/thời gian 「從……到……」 & so sánh nhất",
            pattern = "從 + 起點 + 到 + 終點 (+ 時間) ／ 最 + 形容詞",
            explanationVi = "Dùng 「從 A 到 B」 để nêu điểm đi và điểm đến (hoặc thời gian bắt đầu – kết thúc). Phó từ 「最」 (nhất) luôn đặt TRƯỚC tính từ.",
            examples = listOf(
                GrammarExample("從台北到高雄不到兩小時。", "ㄘㄨㄥˊ ㄊㄞˊ ㄅㄟˇ ㄉㄠˋ ㄍㄠ ㄒㄩㄥˊ ㄅㄨˊ ㄉㄠˋ ㄌㄧㄤˇ ㄒㄧㄠˇ ㄕˊ。", "Từ Đài Bắc đến Cao Hùng chưa đến hai tiếng."),
                GrammarExample("這是最棒的旅行回憶。", "ㄓㄜˋ ㄕˋ ㄗㄨㄟˋ ㄅㄤˋ ˙ㄉㄜ ㄌㄩˇ ㄒㄧㄥˊ ㄏㄨㄟˊ ㄧˋ。", "Đây là kỷ niệm du lịch tuyệt vời nhất.")
            ),
            tipVi = "「不到 + số lượng」 có nghĩa là 'chưa đến, ít hơn' (vd: 不到兩小時)."
        ),
        "g4_l2" to LessonGrammar(
            titleZh = "「不只……更能……」與「起來」",
            titleVi = "Mở rộng ý 「不只……更能……」 & trạng thái 「起來」",
            pattern = "動詞 + 起來 ／ 不只 + A，更(能) + B",
            explanationVi = "Đặt 「起來」 sau tính từ/động từ để diễn tả sự việc bắt đầu chuyển sang trạng thái mới (熱鬧起來 = bắt đầu nhộn nhịp lên). 「不只……更能……」 nhấn mạnh giá trị thứ hai cao hơn giá trị thứ nhất.",
            examples = listOf(
                GrammarExample("太陽下山以後，夜市就熱鬧起來。", "ㄊㄞˋ ㄧㄤˊ ㄒㄧㄚˋ ㄕㄢ ㄧˇ ㄏㄡˋ，ㄧㄝˋ ㄕˋ ㄐㄧㄡˋ ㄖㄜˋ ㄋㄠˋ ㄑㄧˇ ㄌㄞˊ。", "Sau khi mặt trời lặn, chợ đêm liền nhộn nhịp lên."),
                GrammarExample("逛夜市不只吃美食，更能體驗熱情。", "ㄍㄨㄤˋ ㄧㄝˋ ㄕˋ ㄅㄨˋ ㄓˇ ㄔ ㄇㄟˇ ㄕˊ，ㄍㄥˋ ㄋㄥˊ ㄊㄧˇ ㄧㄢˋ ㄖㄜˋ ㄑㄧㄥˊ。", "Dạo chợ đêm không chỉ ăn ngon mà còn cảm nhận được sự nhiệt tình.")
            ),
            tipVi = "「……以後」 (sau khi) đặt phía SAU sự việc, ngược với tiếng Việt ('sau khi' đặt trước)."
        ),
        "g4_l3" to LessonGrammar(
            titleZh = "「適合」與「V完後」",
            titleVi = "Cụm từ 「適合」 & hoàn tất hành động 「V完後」",
            pattern = "時間/條件 + 很適合 + 動詞 ／ V完 + 名詞 + 後，……",
            explanationVi = "「適合」 nghĩa là 'thích hợp để làm gì', theo sau thường là cụm động từ. Dùng 「V完……後」 để nối hai hành động theo thứ tự 'sau khi làm xong việc thứ nhất'.",
            examples = listOf(
                GrammarExample("冬天的假日很適合去北投泡溫泉。", "ㄉㄨㄥ ㄊㄧㄢ ˙ㄉㄜ ㄐㄧㄚˋ ㄖˋ ㄏㄣˇ ㄕˋ ㄏㄜˊ ㄑㄩˋ ㄅㄟˇ ㄊㄡˊ ㄆㄠˋ ㄨㄣ ㄑㄩㄢˊ。", "Ngày nghỉ mùa đông rất thích hợp đi Bắc Đầu tắm suối nước nóng."),
                GrammarExample("泡完溫泉後，到附近的圖書館看風景。", "ㄆㄠˋ ㄨㄢˊ ㄨㄣ ㄑㄩㄢˊ ㄏㄡˋ，ㄉㄠˋ ㄈㄨˋ ㄐㄧㄣˋ ˙ㄉㄜ ㄊㄨˊ ㄕㄨ ㄍㄨㄢˇ ㄎㄢˋ ㄈㄥ ㄐㄧㄥˇ。", "Sau khi tắm suối nước nóng xong, đến thư viện gần đó ngắm cảnh.")
            ),
            tipVi = "Dùng động từ 「泡」 (ngâm) cho suối nước nóng (泡溫泉) và pha trà (泡茶)."
        ),
        "g4_l4" to LessonGrammar(
            titleZh = "「剛……時」與「互相」",
            titleVi = "Thời điểm 「剛……時」 & tương tác 「互相」",
            pattern = "剛 + 動詞 + 時，…… ／ 互相 + 動詞",
            explanationVi = "「剛 + V + 時」 chỉ thời điểm vừa mới làm gì ('lúc mới đến…'). Phó từ 「互相」 (lẫn nhau/qua lại) luôn đứng TRƯỚC động từ hai chữ như 幫忙、幫助、學習.",
            examples = listOf(
                GrammarExample("剛來台灣時，我的發音還不太標準。", "ㄍㄤ ㄌㄞˊ ㄊㄞˊ ㄨㄢ ㄕˊ，ㄨㄛˇ ˙ㄉㄜ ㄈㄚ ㄧㄣ ㄏㄞˊ ㄅㄨˊ ㄊㄞˋ ㄅㄧㄠ ㄓㄨㄣˇ。", "Lúc mới sang Đài Loan, phát âm của tôi vẫn chưa chuẩn lắm."),
                GrammarExample("大家同心協力互相幫助。", "ㄉㄚˋ ㄐㄧㄚ ㄊㄨㄥˊ ㄒㄧㄣ ㄒㄧㄝˊ ㄌㄧˋ ㄏㄨˋ ㄒㄧㄤ ㄅㄤ ㄓㄨˋ。", "Mọi người đồng lòng giúp đỡ lẫn nhau.")
            ),
            tipVi = "Cụm 「還不太 + tính từ」 là cách nói giảm nhẹ rất lịch sự ('vẫn chưa… lắm')."
        ),
        "g4_l5" to LessonGrammar(
            titleZh = "「雖然……但只要……一定」",
            titleVi = "Nhượng bộ kết hợp điều kiện 「只要……一定」",
            pattern = "雖然 + 困難，但只要 + 努力，一定會 + 結果",
            explanationVi = "Khi muốn thể hiện sự kiên quyết, kết hợp 「雖然……但……」(tuy… nhưng…) với 「只要……一定會……」(chỉ cần… nhất định sẽ…).",
            examples = listOf(
                GrammarExample("每天練習雖然辛苦，但一定會看見成果。", "ㄇㄟˇ ㄊㄧㄢ ㄌㄧㄢˋ ㄒㄧˊ ㄙㄨㄟ ㄖㄢˊ ㄒㄧㄣ ㄎㄨˇ，ㄉㄢˋ ㄧˊ ㄉㄧㄥˋ ㄏㄨㄟˋ ㄎㄢˋ ㄐㄧㄢˋ ㄔㄥˊ ㄍㄨㄛˇ。", "Luyện tập mỗi ngày tuy vất vả, nhưng nhất định sẽ thấy thành quả."),
                GrammarExample("發揮勤勞的精神，就能勤能補拙。", "ㄈㄚ ㄏㄨㄟ ㄑㄧㄣˊ ㄌㄠˊ ˙ㄉㄜ ㄐㄧㄥ ㄕㄣˊ，ㄐㄧㄡˋ ㄋㄥˊ ㄑㄧㄣˊ ㄋㄥˊ ㄅㄨˇ ㄓㄨㄛˊ。", "Phát huy tinh thần siêng năng là có thể cần cù bù thông minh.")
            ),
            tipVi = "Chữ 「一定」 đứng trước 「會」 để nhấn mạnh sự chắc chắn trong tương lai."
        ),
        "g4_l6" to LessonGrammar(
            titleZh = "「想要……一定要……」與「這樣才能」",
            titleVi = "Mục tiêu 「想要……一定要……」 & kết quả 「才能」",
            pattern = "想要 + 目標，就一定要 + 條件 ／ 這樣才能 + 結果",
            explanationVi = "「想要」 diễn tả mong muốn mục tiêu, đi với 「一定要」 (nhất thiết phải). Dùng 「這樣才能」 mở đầu vế kết luận để giải thích lợi ích của các hành động phía trước.",
            examples = listOf(
                GrammarExample("想要身體健康，作息一定要規律。", "ㄒㄧㄤˇ ㄧㄠˋ ㄕㄣ ㄊㄧˇ ㄐㄧㄢˋ ㄎㄤ，ㄗㄨㄛˋ ㄒㄧˊ ㄧˊ ㄉㄧㄥˋ ㄧㄠˋ ㄍㄨㄟ ㄌㄩˋ。", "Muốn cơ thể khỏe mạnh, sinh hoạt nhất định phải điều độ."),
                GrammarExample("少喝含糖飲料，這樣才能保持健康。", "ㄕㄠˇ ㄏㄜ ㄏㄢˊ ㄊㄤˊ ㄧㄣˇ ㄌㄧㄠˋ，ㄓㄜˋ ㄧㄤˋ ㄘㄞˊ ㄋㄥˊ ㄅㄠˇ ㄔˊ ㄐㄧㄢˋ ㄎㄤ。", "Ít uống đồ ngọt, như vậy mới giữ được sức khỏe.")
            ),
            tipVi = "「多……少……」 là cặp đối lập cực kỳ hữu ích khi nêu thói quen tốt."
        ),
        "g4_l7" to LessonGrammar(
            titleZh = "「讓」使役句與「就像」",
            titleVi = "Câu sai khiến 「讓」 (khiến cho…) & ví von 「就像」",
            pattern = "A + 讓 + B + 心情/動作 ／ A + 就像 + B",
            explanationVi = "Động từ 「讓」 (ràng) diễn tả một sự vật hoặc hành động tác động lên cảm xúc của ai đó (làm cho/khiến cho). Dùng 「就像」 để ví von sinh động hơn.",
            examples = listOf(
                GrammarExample("輕快的節奏讓人心情快樂。", "ㄑㄧㄥ ㄎㄨㄞˋ ˙ㄉㄜ ㄐㄧㄝˊ ㄗㄡˋ ㄖㄤˋ ㄖㄣˊ ㄒㄧㄣ ㄑㄧㄥˊ ㄎㄨㄞˋ ㄌㄜˋ。", "Nhịp điệu vui tươi khiến tâm trạng con người vui vẻ."),
                GrammarExample("音樂就像一座橋，把快樂傳給大家。", "ㄧㄣ ㄩㄝˋ ㄐㄧㄡˋ ㄒㄧㄤˋ ㄧˊ ㄗㄨㄛˋ ㄑㄧㄠˊ，ㄅㄚˇ ㄎㄨㄞˋ ㄌㄜˋ ㄔㄨㄢˊ ㄍㄟˇ ㄉㄚˋ ㄐㄧㄚ。", "Âm nhạc giống như một cây cầu, truyền niềm vui tới mọi người.")
            ),
            tipVi = "Cấu trúc 「把 + tân ngữ + V + 給 + người nhận」 nhấn mạnh việc chuyển giao một vật/cảm xúc."
        ),
        "g4_l8" to LessonGrammar(
            titleZh = "「有的……有的……」與「V來V去」",
            titleVi = "Phân nhóm 「有的……有的……」 & lặp hướng 「來/去」",
            pattern = "有的 + 動作1，有的 + 動作2 ／ 動詞 + 來 + 動詞 + 去",
            explanationVi = "Dùng 「有的……有的……」(có người…, có người…) để mô tả nhiều hoạt động cùng lúc. Ghép 「V來V去」 (跑來跑去 = chạy tới chạy lui) tạo hình ảnh lặp đi lặp lại rất sống động.",
            examples = listOf(
                GrammarExample("有人在步道跑步，有人在草地上跳繩。", "ㄧㄡˇ ㄖㄣˊ ㄗㄞˋ ㄅㄨˋ ㄉㄠˋ ㄆㄠˇ ㄅㄨˋ，ㄧㄡˇ ㄖㄣˊ ㄗㄞˋ ㄘㄠˇ ㄉㄧˋ ㄕㄤˋ ㄊㄧㄠˋ ㄕㄥˊ。", "Có người chạy bộ trên đường đi bộ, có người nhảy dây trên bãi cỏ."),
                GrammarExample("小朋友開心地跑來跑去。", "ㄒㄧㄠˇ ㄆㄥˊ ㄧㄡˇ ㄎㄞ ㄒㄧㄣ ˙ㄉㄜ ㄆㄠˇ ㄌㄞˊ ㄆㄠˇ ㄑㄩˋ。", "Các bạn nhỏ vui vẻ chạy qua chạy lại.")
            ),
            tipVi = "Phân biệt 「地」 (trạng từ: 開心地跑, trước động từ) với 「的」 (định ngữ: 開心的小朋友, trước danh từ)."
        ),
        "g4_l9" to LessonGrammar(
            titleZh = "「把」字句基礎",
            titleVi = "Câu chữ 「把」 (đưa đối tượng ra trước động từ)",
            pattern = "主語 + 把 + 受詞 + 動詞 + (在/到 + 地點)",
            explanationVi = "Khi muốn nhấn mạnh kết quả hoặc vị trí mới của một đồ vật cụ thể, tiếng Hoa đưa đồ vật đó lên TRƯỚC động từ với chữ 「把」 (bǎ).",
            examples = listOf(
                GrammarExample("大家會把自己的願望寫在天燈上。", "ㄉㄚˋ ㄐㄧㄚ ㄏㄨㄟˋ ㄅㄚˇ ㄗˋ ㄐㄧˇ ˙ㄉㄜ ㄩㄢˋ ㄨㄤˋ ㄒㄧㄝˇ ㄗㄞˋ ㄊㄧㄢ ㄉㄥ ㄕㄤˋ。", "Mọi người sẽ viết điều ước của mình lên đèn trời."),
                GrammarExample("我看著一盞盞天燈飛向夜空。", "ㄨㄛˇ ㄎㄢˋ ˙ㄓㄜ ㄧˋ ㄓㄢˇ ㄓㄢˇ ㄊㄧㄢ ㄉㄥ ㄈㄟ ㄒㄧㄤˋ ㄧㄝˋ ㄎㄨㄥ。", "Tôi ngắm nhìn từng chiếc đèn trời bay lên bầu trời đêm.")
            ),
            tipVi = "Lặp lượng từ 「一盞盞」 mang nghĩa 'từng chiếc một, rất nhiều chiếc'."
        ),
        "g4_l10" to LessonGrammar(
            titleZh = "「當……時」與禮貌回應",
            titleVi = "Mệnh đề thời gian 「當……時」 & đáp lời cảm ơn",
            pattern = "當 + 情境 + 時，主語 + 會/就 + 動作",
            explanationVi = "Cặp 「當……時」 bao quanh một hoàn cảnh để nhấn mạnh 'mỗi khi gặp tình huống này thì…'. Trong giao tiếp lịch sự Đài Loan, dùng 「向 + người + 動詞」 (hướng về ai làm gì).",
            examples = listOf(
                GrammarExample("當別人向你道謝時，微笑回答「不會」。", "ㄉㄤ ㄅㄧㄝˊ ㄖㄣˊ ㄒㄧㄤˋ ㄋㄧˇ ㄉㄠˋ ㄒㄧㄝˋ ㄕˊ，ㄨㄟˊ ㄒㄧㄠˋ ㄏㄨㄟˊ ㄉㄚˊ「ㄅㄨˊ ㄏㄨㄟˋ」。", "Khi người khác cảm ơn bạn, hãy mỉm cười đáp 'không có gì'."),
                GrammarExample("台灣人常常會說「不好意思」。", "ㄊㄞˊ ㄨㄢ ㄖㄣˊ ㄔㄤˊ ㄔㄤˊ ㄏㄨㄟˋ ㄕㄨㄛ「ㄅㄨˋ ㄏㄠˇ ㄧˋ ㄙ」。", "Người Đài Loan thường hay nói 'ngại quá / xin lỗi chút'.")
            ),
            tipVi = "「不要客氣」 và 「不會」 đều dùng được khi đáp lại lời cảm ơn ở Đài Loan; 「不會」 thân thiện và đời thường hơn."
        ),

        // ==================== GRADE 5 ====================
        "g5_l1" to LessonGrammar(
            titleZh = "因果句「因為……所以……」與「透過」",
            titleVi = "Nguyên nhân với 「因為」 & phương thức 「透過」",
            pattern = "……，因為 + 原因 ／ 透過 + 方式，才 + 結果",
            explanationVi = "Khi giải thích lý do ở vế sau, dùng 「因為」 mở đầu nguyên nhân. Để nói 'thông qua cách nào đó mà đạt được kết quả', dùng giới từ 「透過」 (tòu guò).",
            examples = listOf(
                GrammarExample("不要害怕問問題，因為發問是進步的起點。", "ㄅㄨˊ ㄧㄠˋ ㄏㄞˋ ㄆㄚˋ ㄨㄣˋ ㄨㄣˋ ㄊㄧˊ，ㄧㄣ ㄨㄟˋ ㄈㄚ ㄨㄣˋ ㄕˋ ㄐㄧㄣˋ ㄅㄨˋ ˙ㄉㄜ ㄑㄧˇ ㄉㄧㄢˇ。", "Đừng sợ hỏi bài, vì đặt câu hỏi là điểm khởi đầu của tiến bộ."),
                GrammarExample("透過不斷思考，知識才會屬於自己。", "ㄊㄡˋ ㄍㄨㄛˋ ㄅㄨˊ ㄉㄨㄢˋ ㄙ ㄎㄠˇ，ㄓ ㄕˋ ㄘㄞˊ ㄏㄨㄟˋ ㄕㄨˇ ㄩˊ ㄗˋ ㄐㄧˇ。", "Thông qua việc suy nghĩ liên tục, kiến thức mới thực sự thuộc về mình.")
            ),
            tipVi = "「透過」 thường đi với cụm danh từ hoặc cụm động từ ngắn (透過練習、透過閱讀)."
        ),
        "g5_l2" to LessonGrammar(
            titleZh = "必要條件「唯有……才能……」",
            titleVi = "Điều kiện duy nhất 「唯有……才能……」",
            pattern = "唯有 + 關鍵條件，才能 + 結果",
            explanationVi = "「唯有……才能……」(chỉ có duy nhất… mới có thể…) mang sắc thái trang trọng hơn 「只有……才……」. Trong câu 「不是……，要……」(không phải…, mà cần…), nhấn mạnh hướng hành động đúng.",
            examples = listOf(
                GrammarExample("唯有獨立思考，才能看清事情的究竟。", "ㄨㄟˊ ㄧㄡˇ ㄉㄨˊ ㄌㄧˋ ㄙ ㄎㄠˇ，ㄘㄞˊ ㄋㄥˊ ㄎㄢˋ ㄑㄧㄥ ㄕˋ ㄑㄧㄥˊ ˙ㄉㄜ ㄐㄧㄡˋ ㄐㄧㄥˋ。", "Chỉ có tư duy độc lập mới có thể nhìn rõ ngọn ngành sự việc."),
                GrammarExample("準備考試不能只靠死背，要理解道理。", "ㄓㄨㄣˇ ㄅㄟˋ ㄎㄠˇ ㄕˋ ㄅㄨˋ ㄋㄥˊ ㄓˇ ㄎㄠˋ ㄙˇ ㄅㄟˋ，ㄧㄠˋ ㄌㄧˇ ㄐㄧㄝˇ ㄉㄠˋ ㄌㄧˇ。", "Ôn thi không thể chỉ học vẹt, phải hiểu rõ nguyên lý.")
            ),
            tipVi = "「如何 + 動詞」 (như 「如何思考」) nghĩa là 'làm thế nào để…', hay dùng trong văn viết."
        ),
        "g5_l3" to LessonGrammar(
            titleZh = "「反而」轉折與「把……拆成……」",
            titleVi = "Trái mong đợi 「反而」 & chuyển đổi 「把……拆成」",
            pattern = "A + 沒有 + B，反而 + C ／ 把 + 大物 + 拆成 + 小部分",
            explanationVi = "「反而」 (trái lại/ngược lại) chỉ kết quả ngược hẳn với mong đợi ban đầu. Mẫu 「把 X 拆成 Y」 diễn tả việc tách/chia nhỏ một việc lớn thành nhiều phần dễ làm.",
            examples = listOf(
                GrammarExample("慌張沒有辦法解決問題，反而讓人失去方向。", "ㄏㄨㄤ ㄓㄤ ㄇㄟˊ ㄧㄡˇ ㄅㄢˋ ㄈㄚˇ ㄐㄧㄝˇ ㄐㄩㄝˊ ㄨㄣˋ ㄊㄧˊ，ㄈㄢˇ ㄦˊ ㄖㄤˋ ㄖㄣˊ ㄕ ㄑㄩˋ ㄈㄤ ㄒㄧㄤˋ。", "Hoảng loạn không giải quyết được vấn đề, trái lại khiến ta mất phương hướng."),
                GrammarExample("把大難題拆成幾個小步驟。", "ㄅㄚˇ ㄉㄚˋ ㄋㄢˊ ㄊㄧˊ ㄔㄞ ㄔㄥˊ ㄐㄧˇ ˙ㄍㄜ ㄒㄧㄠˇ ㄅㄨˋ ㄗㄡˋ。", "Hãy chia nhỏ bài toán khó thành vài bước nhỏ.")
            ),
            tipVi = "「沒有辦法」 (không có cách nào) có thể rút ngắn trong khẩu ngữ thành 「沒辦法」."
        ),
        "g5_l4" to LessonGrammar(
            titleZh = "趨勢變化「越來越……」",
            titleVi = "Xu hướng tăng dần 「越來越……」",
            pattern = "主語 + 越來越 + 形容詞 / 心理動詞",
            explanationVi = "Dùng 「越來越」(ngày càng…) để diễn tả sự thay đổi tăng dần theo thời gian. Lưu ý không thêm 「很」 sau 「越來越」 (không nói 越來越多很).",
            examples = listOf(
                GrammarExample("在台灣，越來越多人出門自備環保杯。", "ㄗㄞˋ ㄊㄞˊ ㄨㄢ，ㄩㄝˋ ㄌㄞˊ ㄩㄝˋ ㄉㄨㄛ ㄖㄣˊ ㄔㄨ ㄇㄣˊ ㄗˋ ㄅㄟˋ ㄏㄨㄢˊ ㄅㄠˇ ㄅㄟ。", "Ở Đài Loan, ngày càng nhiều người tự mang bình giữ nhiệt khi ra ngoài."),
                GrammarExample("少用塑膠製品，能大大減少污染。", "ㄕㄠˇ ㄩㄥˋ ㄙㄨˋ ㄐㄧㄠ ㄓˋ ㄆㄧㄣˇ，ㄋㄥˊ ㄉㄚˋ ㄉㄚˋ ㄐㄧㄢˇ ㄕㄠˇ ㄨ ㄖㄢˇ。", "Ít dùng đồ nhựa sẽ giúp giảm thiểu ô nhiễm đáng kể.")
            ),
            tipVi = "Đặt 「大大」 trước động từ (大大減少、大大增加) để nhấn mạnh mức độ thay đổi lớn."
        ),
        "g5_l5" to LessonGrammar(
            titleZh = "被動／過程「經過……」與「重新」",
            titleVi = "Quá trình 「經過……」 & làm lại 「重新」",
            pattern = "名詞 + 經過 + 處理，就能重新 + 動詞",
            explanationVi = "「經過」(trải qua) nêu quá trình biến đổi hoặc thời gian cần thiết. Phó từ 「重新」(chóng xīn - làm lại từ đầu/mới lại) đặt ngay trước động từ.",
            examples = listOf(
                GrammarExample("資源經過再生處理，就能重新變成用品。", "ㄗ ㄩㄢˊ ㄐㄧㄥ ㄍㄨㄛˋ ㄗㄞˋ ㄕㄥ ㄔㄨˇ ㄌㄧˇ，ㄐㄧㄡˋ ㄋㄥˊ ㄔㄨㄥˊ ㄒㄧㄣ ㄅㄧㄢˋ ㄔㄥˊ ㄩㄥˋ ㄆㄧㄣˇ。", "Tài nguyên qua xử lý tái chế sẽ lại trở thành vật dụng hữu ích."),
                GrammarExample("居民把紙類和塑膠瓶分開回收。", "ㄐㄩ ㄇㄧㄣˊ ㄅㄚˇ ㄓˇ ㄌㄟˋ ㄏㄢˋ ㄙㄨˋ ㄐㄧㄠ ㄆㄧㄥˊ ㄈㄣ ㄎㄞ ㄏㄨㄟˊ ㄕㄡ。", "Người dân phân loại giấy và chai nhựa riêng để tái chế.")
            ),
            tipVi = "Chú ý từ đa âm 「重」: đọc là 「ㄔㄨㄥˊ」 khi mang nghĩa 'làm lại' (重新、重複)."
        ),
        "g5_l6" to LessonGrammar(
            titleZh = "「為……付出」與「充滿」",
            titleVi = "Cống hiến 「為……付出」 & tràn đầy 「充滿」",
            pattern = "主語 + 為 + 對象 + 付出 + 時間/心力 ／ 充滿 + 抽象名詞",
            explanationVi = "Giới từ 「為」 (vì/cho) chỉ đối tượng hưởng lợi, đi kèm động từ 「付出」 (bỏ ra công sức). 「充滿」 theo sau là danh từ trừu tượng (tình yêu, sức sống, niềm tin).",
            examples = listOf(
                GrammarExample("他們默默為鄰居付出時間和心力。", "ㄊㄚ ˙ㄇㄣ ㄇㄛˋ ㄇㄛˋ ㄨㄟˋ ㄌㄧㄣˊ ㄐㄩ ㄈㄨˋ ㄔㄨ ㄕˊ ㄐㄧㄢ ㄏㄢˋ ㄒㄧㄣ ㄌㄧˋ。", "Họ âm thầm dành thời gian và tâm sức cho hàng xóm."),
                GrammarExample("這些行動讓城市變得更有愛。", "ㄓㄜˋ ㄒㄧㄝ ㄒㄧㄥˊ ㄉㄨㄥˋ ㄖㄤˋ ㄔㄥˊ ㄕˋ ㄅㄧㄢˋ ˙ㄉㄜ ㄍㄥˋ ㄧㄡˇ ㄞˋ。", "Những hành động này khiến thành phố trở nên đầy yêu thương hơn.")
            ),
            tipVi = "「變得 + tính từ」 (trở nên…) diễn tả sự chuyển biến về chất lượng hoặc trạng thái."
        ),
        "g5_l7" to LessonGrammar(
            titleZh = "「對待……」與「離……不遠了」",
            titleVi = "Thái độ 「對待……」 & khoảng cách 「離……不遠了」",
            pattern = "對待 + 人/事 + 要 + 態度 ／ A + 離 + B + 不遠了",
            explanationVi = "Dùng 「對待」 để nói về thái độ cư xử với ai hoặc đối với công việc nào. Cấu trúc 「離 + mục tiêu + 不遠了」 nghĩa là 'cách mục tiêu không còn xa nữa'.",
            examples = listOf(
                GrammarExample("對待每一件小事都認真負責。", "ㄉㄨㄟˋ ㄉㄞˋ ㄇㄟˇ ㄧˊ ㄐㄧㄢˋ ㄒㄧㄠˇ ㄕˋ ㄉㄡ ㄖㄣˋ ㄓㄣ ㄈㄨˋ ㄗㄜˊ。", "Đối với mỗi việc nhỏ đều nghiêm túc và có trách nhiệm."),
                GrammarExample("專心致志，離成功就不遠了。", "ㄓㄨㄢ ㄒㄧㄣ ㄓˋ ㄓˋ，ㄌㄧˊ ㄔㄥˊ ㄍㄨㄥ ㄐㄧㄡˋ ㄅㄨˋ ㄩㄢˇ ˙ㄌㄜ。", "Chuyên tâm hết mình thì thành công sẽ không còn xa nữa.")
            ),
            tipVi = "Lượng từ cho sự việc (事情、小事) là 「件」 (jiàn)."
        ),
        "g5_l8" to LessonGrammar(
            titleZh = "「必須」與「總有一天」",
            titleVi = "Bắt buộc 「必須」 & kỳ vọng 「總有一天」",
            pattern = "主語 + 必須 + 動詞 ／ 只要……，總有一天……",
            explanationVi = "「必須」 (bắt buộc phải) mạnh hơn 「要」 và mang tính khách quan, trách nhiệm. Cụm 「總有一天」 diễn tả niềm tin rằng điều tốt đẹp rồi sẽ đến một ngày nào đó.",
            examples = listOf(
                GrammarExample("離開家鄉後，必須學會獨立生活。", "ㄌㄧˊ ㄎㄞ ㄐㄧㄚ ㄒㄧㄤ ㄏㄡˋ，ㄅㄧˋ ㄒㄩ ㄒㄩㄝˊ ㄏㄨㄟˋ ㄉㄨˊ ㄌㄧˋ ㄕㄥ ㄏㄨㄛˊ。", "Sau khi rời quê hương, phải học cách sống tự lập."),
                GrammarExample("只要堅持不懈，總有一天能獨當一面。", "ㄓˇ ㄧㄠˋ ㄐㄧㄢ ㄔˊ ㄅㄨˊ ㄒㄧㄝˋ，ㄗㄨㄥˇ ㄧㄡˇ ㄧˋ ㄊㄧㄢ ㄋㄥˊ ㄉㄨˊ ㄉㄤ ㄧˊ ㄇㄧㄢˋ。", "Chỉ cần kiên trì không bỏ cuộc, sẽ có ngày tự mình gánh vác mọi việc.")
            ),
            tipVi = "「學會」 (học được/nắm vững) nhấn mạnh kết quả học thành công, khác với 「學習」 (đang học)."
        ),
        "g5_l9" to LessonGrammar(
            titleZh = "「試著……」與「並」連接動作",
            titleVi = "Thử làm 「試著……」 & liên kết trang trọng 「並」",
            pattern = "試著 + 動詞 ／ 動詞片語1，並 + 動詞片語2",
            explanationVi = "「試著」 khuyến khích thử trải nghiệm một phương pháp mới. Chữ 「並」 (bìng) nối hai hành động liên tiếp của cùng chủ ngữ, mang sắc thái mạch lạc, chuyên nghiệp.",
            examples = listOf(
                GrammarExample("寫文章時試著生動描述人物的心情。", "ㄒㄧㄝˇ ㄨㄣˊ ㄓㄤ ㄕˊ ㄕˋ ˙ㄓㄜ ㄕㄥ ㄉㄨㄥˋ ㄇㄧㄠˊ ㄕㄨˋ ㄖㄣˊ ㄨˋ ˙ㄉㄜ ㄒㄧㄣ ㄑㄧㄥˊ。", "Khi viết văn hãy thử miêu tả sinh động tâm trạng nhân vật."),
                GrammarExample("我記下句子，並用清楚的語言和朋友分享。", "ㄨㄛˇ ㄐㄧˋ ㄒㄧㄚˋ ㄐㄩˋ ˙ㄗ，ㄅㄧㄥˋ ㄩㄥˋ ㄑㄧㄥ ㄔㄨˇ ˙ㄉㄜ ㄩˇ ㄧㄢˊ ㄏㄢˋ ㄆㄥˊ ㄧㄡˇ ㄈㄣ ㄒㄧㄤˇ。", "Tôi ghi lại câu hay, đồng thời dùng lời lẽ rõ ràng chia sẻ với bạn.")
            ),
            tipVi = "Trong câu trên 「˙ㄗ」 luôn đọc nhẹ ở 「句子」 (ㄐㄩˋ ˙ㄗ) — nhớ đặt dấu chấm thanh nhẹ ở phía trước."
        ),
        "g5_l10" to LessonGrammar(
            titleZh = "「除了……還……」與「無論……都……」",
            titleVi = "Bao hàm 「除了……還……」 & bất kể 「無論……都」",
            pattern = "除了 + A，(還/也) + B ／ 無論 + 選擇，都 + 結論",
            explanationVi = "Dùng 「除了……還……」 (ngoài… ra còn…) để bổ sung ý. Cặp 「無論 A 還是 B，都……」 (dù là A hay B thì đều…) nhấn mạnh kết quả luôn đúng trong mọi lựa chọn.",
            examples = listOf(
                GrammarExample("除了課本知識，社團也帶來精彩體驗。", "ㄔㄨˊ ˙ㄌㄜ ㄎㄜˋ ㄅㄣˇ ㄓ ㄕˋ，ㄕㄜˋ ㄊㄨㄢˊ ㄧㄝˇ ㄉㄞˋ ㄌㄞˊ ㄐㄧㄥ ㄘㄞˇ ㄊㄧˇ ㄧㄢˋ。", "Ngoài kiến thức sách giáo khoa, câu lạc bộ cũng mang lại trải nghiệm thú vị."),
                GrammarExample("無論畫畫還是會話，都應精益求精。", "ㄨˊ ㄌㄨㄣˋ ㄏㄨㄚˋ ㄏㄨㄚˋ ㄏㄞˊ ㄕˋ ㄏㄨㄟˋ ㄏㄨㄚˋ，ㄉㄡ ㄧㄥ ㄐㄧㄥ ㄧˋ ㄑㄧㄡˊ ㄐㄧㄥ。", "Dù học vẽ hay hội thoại, đều nên không ngừng hoàn thiện.")
            ),
            tipVi = "Trong câu 「無論……還是……都……」 tuyệt đối không được quên chữ 「都」 ở vế sau."
        ),

        // ==================== GRADE 6 ====================
        "g6_l1" to LessonGrammar(
            titleZh = "「光……還不夠，更需要……」",
            titleVi = "Nhấn mạnh thiếu đủ 「光……還不夠，更需要……」",
            pattern = "光有 + A + 還不夠，更需要 + B",
            explanationVi = "「光」(guāng) trong cấu trúc này mang nghĩa 'chỉ mỗi… thôi'. Ghép với 「還不夠，更需要」 tạo lập luận thuyết phục: chỉ có ước mơ thôi chưa đủ, còn cần kế hoạch thực tế.",
            examples = listOf(
                GrammarExample("光有美夢還不夠，更需要訂定計畫。", "ㄍㄨㄤ ㄧㄡˇ ㄇㄟˇ ㄇㄥˋ ㄏㄞˊ ㄅㄨˊ ㄍㄡˋ，ㄍㄥˋ ㄒㄩ ㄧㄠˋ ㄉㄧㄥˋ ㄉㄧㄥˋ ㄐㄧˋ ㄏㄨㄚˋ。", "Chỉ có giấc mơ đẹp thôi chưa đủ, còn cần lập ra kế hoạch."),
                GrammarExample("每天朝著目標前進一點點。", "ㄇㄟˇ ㄊㄧㄢ ㄔㄠˊ ˙ㄓㄜ ㄇㄨˋ ㄅㄧㄠ ㄑㄧㄢˊ ㄐㄧㄣˋ ㄧˋ ㄉㄧㄢˇ ㄉㄧㄢˇ。", "Mỗi ngày tiến về phía mục tiêu thêm một chút.")
            ),
            tipVi = "「朝著 + mục tiêu + động từ」 có nghĩa là 'hướng về phía mục tiêu mà…'."
        ),
        "g6_l2" to LessonGrammar(
            titleZh = "雙重否定與文言「之・為」",
            titleVi = "Phủ định mạnh 「很少有……從來沒……」 & 「為・之」",
            pattern = "很少有人從來沒有 + V過 ／ A 為 B 之 C",
            explanationVi = "Ở trình độ lớp 6 bắt đầu gặp cấu trúc bán văn ngôn trong thành ngữ: 「為」 (wéi = là) và 「之」 (zhī = của). Cách nói 「很少有人從來沒有…」 nhấn mạnh ai cũng từng trải qua.",
            examples = listOf(
                GrammarExample("很少有人從來沒有失敗過。", "ㄏㄣˇ ㄕㄠˇ ㄧㄡˇ ㄖㄣˊ ㄘㄨㄥˊ ㄌㄞˊ ㄇㄟˊ ㄧㄡˇ ㄕ ㄅㄞˋ ㄍㄨㄛˋ。", "Rất ít người chưa từng thất bại bao giờ."),
                GrammarExample("失敗為成功之母。", "ㄕ ㄅㄞˋ ㄨㄟˊ ㄔㄥˊ ㄍㄨㄥ ㄓ ㄇㄨˇ。", "Thất bại là mẹ của thành công.")
            ),
            tipVi = "Trợ từ 「過」 (guò) đặt sau động từ để nói về kinh nghiệm từng trải trong quá khứ."
        ),
        "g6_l3" to LessonGrammar(
            titleZh = "對比定義「不是……，而是……」",
            titleVi = "Đính chính & nhấn mạnh 「不是……，而是……」",
            pattern = "真正的 X 不是 + A，而是 + B",
            explanationVi = "Cấu trúc 「不是 A，而是 B」 (không phải là A, mà là B) là công cụ cực kỳ sắc bén trong văn nghị luận và thuyết trình để làm rõ bản chất sự việc.",
            examples = listOf(
                GrammarExample("真正的勇敢不是不害怕，而是繼續嘗試。", "ㄓㄣ ㄓㄥˋ ˙ㄉㄜ ㄩㄥˇ ㄍㄢˇ ㄅㄨˊ ㄕˋ ㄅㄨˊ ㄏㄞˋ ㄆㄚˋ，ㄦˊ ㄕˋ ㄐㄧˋ ㄒㄩˋ ㄔㄤˊ ㄕˋ。", "Sự dũng cảm thật sự không phải là không sợ, mà là tiếp tục thử sức."),
                GrammarExample("面對未知的挑戰，感到緊張很自然。", "ㄇㄧㄢˋ ㄉㄨㄟˋ ㄨㄟˋ ㄓ ˙ㄉㄜ ㄊㄧㄠˇ ㄓㄢˋ，ㄍㄢˇ ㄉㄠˋ ㄐㄧㄣˇ ㄓㄤ ㄏㄣˇ ㄗˋ ㄖㄢˊ。", "Đối diện thử thách chưa biết, cảm thấy hồi hộp là rất tự nhiên.")
            ),
            tipVi = "Trong câu 「不是不害怕」 có phủ định kép mang nghĩa 'không phải là không sợ hãi'."
        ),
        "g6_l4" to LessonGrammar(
            titleZh = "連動對比「多一分……就能少一分……」",
            titleVi = "Tương quan 「多一分……少一分……」",
            pattern = "多一分 + 積極態度，就能少一分 + 問題",
            explanationVi = "Cặp đối xứng 「多一分 A，少一分 B」 (thêm một phần A thì bớt đi một phần B) tạo nhịp điệu hài hòa, rất thích hợp khi khuyên giải hoặc viết bài luận.",
            examples = listOf(
                GrammarExample("多一分包容，就能少一分誤會與衝突。", "ㄉㄨㄛ ㄧˋ ㄈㄣ ㄅㄠ ㄖㄨㄥˊ，ㄐㄧㄡˋ ㄋㄥˊ ㄕㄠˇ ㄧˋ ㄈㄣ ㄨˋ ㄏㄨㄟˋ ㄩˇ ㄔㄨㄥ ㄊㄨˊ。", "Thêm một phần bao dung thì sẽ bớt đi một phần hiểu lầm và xung đột."),
                GrammarExample("面對意見不同的人，要學會傾聽。", "ㄇㄧㄢˋ ㄉㄨㄟˋ ㄧˋ ㄐㄧㄢˋ ㄅㄨˋ ㄊㄨㄥˊ ˙ㄉㄜ ㄖㄣˊ，ㄧㄠˋ ㄒㄩㄝˊ ㄏㄨㄟˋ ㄑㄧㄥ ㄊㄧㄥ。", "Trước người có ý kiến khác biệt, cần học cách lắng nghe.")
            ),
            tipVi = "「與」 (yǔ) có nghĩa giống 「和」 (và), nhưng mang sắc thái văn viết trang trọng hơn."
        ),
        "g6_l5" to LessonGrammar(
            titleZh = "排比否定「不……、不……」",
            titleVi = "Liệt kê song song 「不……、不……」 & 「才」",
            pattern = "不 + 動詞1、不 + 動詞2，才是 + 結論",
            explanationVi = "Lặp lại cấu trúc 「不 + V1、不 + V2」 rồi chốt bằng 「才是…」 tạo sự dứt khoát và nhấn mạnh tiêu chuẩn đạo đức hoặc yêu cầu công việc.",
            examples = listOf(
                GrammarExample("不隱瞞錯誤、不誇大成果，才是有擔當的人。", "ㄅㄨˋ ㄧㄣˇ ㄇㄢˊ ㄘㄨㄛˋ ㄨˋ、ㄅㄨˋ ㄎㄨㄚ ㄉㄚˋ ㄔㄥˊ ㄍㄨㄛˇ，ㄘㄞˊ ㄕˋ ㄧㄡˇ ㄉㄢ ㄉㄤ ˙ㄉㄜ ㄖㄣˊ。", "Không giấu lỗi, không phóng đại thành quả mới là người có trách nhiệm."),
                GrammarExample("答應別人的事一定要做到。", "ㄉㄚ ㄧㄥˋ ㄅㄧㄝˊ ㄖㄣˊ ˙ㄉㄜ ㄕˋ ㄧˊ ㄉㄧㄥˋ ㄧㄠˋ ㄗㄨㄛˋ ㄉㄠˋ。", "Việc đã hứa với người khác nhất định phải làm được.")
            ),
            tipVi = "「做到」 nhấn mạnh hoàn thành đến kết quả thực tế (làm được), khác với chỉ 「做」 (làm)."
        ),
        "g6_l6" to LessonGrammar(
            titleZh = "「其中……也……」與「正是」",
            titleVi = "Nêu ví dụ 「其中」 & khẳng định mạnh 「正是」",
            pattern = "整體描述。其中 + 例子，也 + 補充 ／ A 正是 B",
            explanationVi = "Dùng 「其中」 (trong đó) để dẫn vào một ví dụ tiêu biểu thuộc nhóm lớn vừa nói ở câu trước. 「正是」 (chính là) giúp khẳng định chắc nịch hơn 「是」.",
            examples = listOf(
                GrammarExample("其中來自越南的美食，也成為常見風景。", "ㄑㄧˊ ㄓㄨㄥ ㄌㄞˊ ㄗˋ ㄩㄝˋ ㄋㄢˊ ˙ㄉㄜ ㄇㄟˇ ㄕˊ，ㄧㄝˇ ㄔㄥˊ ㄨㄟˊ ㄔㄤˊ ㄐㄧㄢˋ ㄈㄥ ㄐㄧㄥˇ。", "Trong đó ẩm thực đến từ Việt Nam cũng trở thành hình ảnh quen thuộc."),
                GrammarExample("我們正是連結台灣與世界的小小橋樑。", "ㄨㄛˇ ˙ㄇㄣ ㄓㄥˋ ㄕˋ ㄌㄧㄢˊ ㄐㄧㄝˊ ㄊㄞˊ ㄨㄢ ㄩˇ ㄕˋ ㄐㄧㄝˋ ˙ㄉㄜ ㄒㄧㄠˇ ㄒㄧㄠˇ ㄑㄧㄠˊ ㄌㄧㄤˊ。", "Chúng ta chính là những nhịp cầu nhỏ kết nối Đài Loan và thế giới.")
            ),
            tipVi = "「來自」 (lái zì - đến từ) dùng được cho cả người, văn hóa, món ăn lẫn sản phẩm."
        ),
        "g6_l7" to LessonGrammar(
            titleZh = "「透過……才有了……」與「佔有地位」",
            titleVi = "Quá trình dẫn tới kết quả 「透過……才……」",
            pattern = "A + 透過 + 過程，才有了 + 成果",
            explanationVi = "「才」 nhấn mạnh thành quả chỉ đạt được nhờ nỗ lực phía trước (không dễ dàng). Cụm 「佔有重要地位」 là cách diễn đạt học thuật chuẩn khi nói về tầm ảnh hưởng.",
            examples = listOf(
                GrammarExample("科學家透過實驗，才有了重大發現。", "ㄎㄜ ㄒㄩㄝˊ ㄐㄧㄚ ㄊㄡˋ ㄍㄨㄛˋ ㄕˊ ㄧㄢˋ，ㄘㄞˊ ㄧㄡˇ ˙ㄌㄜ ㄓㄨㄥˋ ㄉㄚˋ ㄈㄚ ㄒㄧㄢˋ。", "Nhà khoa học nhờ thực nghiệm mới có được phát hiện trọng đại."),
                GrammarExample("台灣半導體在世界上佔有重要地位。", "ㄊㄞˊ ㄨㄢ ㄅㄢˋ ㄉㄠˇ ㄊㄧˇ ㄗㄞˋ ㄕˋ ㄐㄧㄝˋ ㄕㄤˋ ㄓㄢˋ ㄧㄡˇ ㄓㄨㄥˋ ㄧㄠˋ ㄉㄧˋ ㄨㄟˋ。", "Ngành bán dẫn Đài Loan giữ vị trí quan trọng trên thế giới.")
            ),
            tipVi = "Chữ 「也許」 (có lẽ/biết đâu) đặt trước vế suy đoán để giọng điệu khiêm tốn, cởi mở."
        ),
        "g6_l8" to LessonGrammar(
            titleZh = "「……背後有……」與「把……傳遞下去」",
            titleVi = "Bổ ngữ tiếp diễn 「傳遞下去」 (lan tỏa tiếp)",
            pattern = "把 + 價值/物品 + 動詞 + 下去",
            explanationVi = "Đặt 「下去」 (xià qù) sau động từ diễn tả hành động được duy trì, tiếp nối về tương lai (傳遞下去 = truyền lại tiếp, 學下去 = học tiếp).",
            examples = listOf(
                GrammarExample("把這份善意傳遞下去。", "ㄅㄚˇ ㄓㄜˋ ㄈㄣˋ ㄕㄢˋ ㄧˋ ㄔㄨㄢˊ ㄉㄧˋ ㄒㄧㄚˋ ㄑㄩˋ。", "Hãy truyền đi tấm lòng thiện ý này mãi về sau."),
                GrammarExample("做人一定要懂得飲水思源。", "ㄗㄨㄛˋ ㄖㄣˊ ㄧˊ ㄉㄧㄥˋ ㄧㄠˋ ㄉㄨㄥˇ ˙ㄉㄜ ㄧㄣˇ ㄕㄨㄟˇ ㄙ ㄩㄢˊ。", "Làm người nhất định phải biết uống nước nhớ nguồn.")
            ),
            tipVi = "Lượng từ 「份」 (fèn) dùng cho phần ăn, tài liệu, và cả tình cảm/cảm xúc (一份善意、一份愛心)."
        ),
        "g6_l9" to LessonGrammar(
            titleZh = "「即將……」與「雖然……但永遠不會……」",
            titleVi = "Sắp xảy ra 「即將」 & khẳng định bền vững",
            pattern = "主語 + 即將 + 動詞 ／ 雖然即將……，但永遠不會……",
            explanationVi = "「即將」 (sắp sửa, mang sắc thái trang trọng hơn 快要) báo hiệu một mốc chuyển giao sắp đến. Kết hợp 「雖然……但永遠不會……」 tạo điểm nhấn cảm xúc sâu lắng.",
            examples = listOf(
                GrammarExample("學習旅程即將畫下圓滿的句點。", "ㄒㄩㄝˊ ㄒㄧˊ ㄌㄩˇ ㄔㄥˊ ㄐㄧˊ ㄐㄧㄤ ㄏㄨㄚˋ ㄒㄧㄚˋ ㄩㄢˊ ㄇㄢˇ ˙ㄉㄜ ㄐㄩˋ ㄉㄧㄢˇ。", "Hành trình học tập sắp khép lại bằng một dấu chấm tròn vẹn."),
                GrammarExample("雖然即將分別，但友誼永遠不會改變。", "ㄙㄨㄟ ㄖㄢˊ ㄐㄧˊ ㄐㄧㄤ ㄈㄣ ㄅㄧㄝˊ，ㄉㄢˋ ㄧㄡˇ ㄧˋ ㄩㄥˇ ㄩㄢˇ ㄅㄨˊ ㄏㄨㄟˋ ㄍㄞˇ ㄅㄧㄢˋ。", "Dù sắp chia xa, nhưng tình bạn mãi mãi không thay đổi.")
            ),
            tipVi = "Cụm 「畫下句點」 (vẽ dấu chấm kết thúc) là cách nói văn vẻ rất đẹp khi nói về tốt nghiệp hoặc hoàn thành hành trình."
        ),
        "g6_l10" to LessonGrammar(
            titleZh = "「連……都……」與「從……到……」總結",
            titleVi = "Nhấn mạnh cực điểm 「連……都……」 & tổng kết",
            pattern = "連 + 最小/最意外的例子 + 都 + 結果",
            explanationVi = "Cấu trúc 「連……都……」(ngay cả… cũng…) nhấn mạnh ngay cả điều cơ bản nhất hoặc khó tin nhất cũng đúng. Kết hợp 「從……到……」(từ… đến…) để khái quát cả chặng đường.",
            examples = listOf(
                GrammarExample("一開始學注音時，連聲調都分不清楚。", "ㄧˋ ㄎㄞ ㄕˇ ㄒㄩㄝˊ ㄓㄨˋ ㄧㄣ ㄕˊ，ㄌㄧㄢˊ ㄕㄥ ㄉㄧㄠˋ ㄉㄡ ㄈㄣ ㄅㄨˋ ㄑㄧㄥ ㄔㄨˇ。", "Lúc mới học Chú Âm, ngay cả thanh điệu cũng không phân biệt rõ."),
                GrammarExample("從簡單部首到六年級，一步步循序漸進。", "ㄘㄨㄥˊ ㄐㄧㄢˇ ㄉㄢ ㄅㄨˋ ㄕㄡˇ ㄉㄠˋ ㄌㄧㄡˋ ㄋㄧㄢˊ ㄐㄧˊ，ㄧˊ ㄅㄨˋ ㄅㄨˋ ㄒㄩㄣˊ ㄒㄩˋ ㄐㄧㄢˋ ㄐㄧㄣˋ。", "Từ bộ thủ đơn giản đến lớp 6, từng bước tiến lên vững vàng.")
            ),
            tipVi = "Xin chúc mừng bạn đã nắm trọn 60 điểm ngữ pháp từ cơ bản đến nâng cao — hãy áp dụng ngay trong hội thoại đời sống Đài Loan!"
        )
    )
}
