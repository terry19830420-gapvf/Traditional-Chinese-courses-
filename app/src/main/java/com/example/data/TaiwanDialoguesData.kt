package com.example.data

import com.example.model.DialogueLine
import com.example.model.DialoguePhrase
import com.example.model.DialogueScenario

/**
 * 8 authentic real-life Taiwan Traditional Chinese dialogue scenarios tailored for
 * Vietnamese learners living, studying, or traveling in Taiwan.
 * All Zhuyin annotations follow Taiwan MOE rules (neutral tone dot ˙ precedes syllable).
 */
object TaiwanDialoguesData {
    val scenarios: List<DialogueScenario> = listOf(
        // 1. Bubble Tea Ordering
        DialogueScenario(
            id = "dlg_bubble_tea",
            number = 1,
            titleZh = "手搖飲點餐",
            titleVi = "Gọi trà sữa trân châu",
            subtitleVi = "Điều chỉnh độ ngọt, đá & topping chuẩn Đài Loan",
            levelLabel = "Cơ bản",
            lines = listOf(
                DialogueLine(
                    id = "dlg1_l1", speakerZh = "店員", speakerVi = "Nhân viên", isUserSide = false,
                    textZh = "你好，請問今天想喝什麼？",
                    zhuyin = "ㄋㄧˇ ㄏㄠˇ，ㄑㄧㄥˇ ㄨㄣˋ ㄐㄧㄣ ㄊㄧㄢ ㄒㄧㄤˇ ㄏㄜ ㄕㄣˊ ˙ㄇㄜ？",
                    pinyin = "nǐ hǎo, qǐng wèn jīn tiān xiǎng hē shén me?",
                    meaningVi = "Xin chào, hôm nay bạn muốn uống gì ạ?"
                ),
                DialogueLine(
                    id = "dlg1_l2", speakerZh = "你", speakerVi = "Bạn", isUserSide = true,
                    textZh = "我要一杯大杯珍珠奶茶。",
                    zhuyin = "ㄨㄛˇ ㄧㄠˋ ㄧˋ ㄅㄟ ㄉㄚˋ ㄅㄟ ㄓㄣ ㄓㄨ ㄋㄞˇ ㄔㄚˊ。",
                    pinyin = "wǒ yào yì bēi dà bēi zhēn zhū nǎi chá.",
                    meaningVi = "Cho tôi một ly trà sữa trân châu cỡ lớn."
                ),
                DialogueLine(
                    id = "dlg1_l3", speakerZh = "店員", speakerVi = "Nhân viên", isUserSide = false,
                    textZh = "好的，甜度跟冰塊要怎麼調整？",
                    zhuyin = "ㄏㄠˇ ˙ㄉㄜ，ㄊㄧㄢˊ ㄉㄨˋ ㄍㄣ ㄅㄧㄥ ㄎㄨㄞˋ ㄧㄠˋ ㄗㄣˇ ˙ㄇㄜ ㄊㄧㄠˊ ㄓㄥˇ？",
                    pinyin = "hǎo de, tián dù gēn bīng kuài yào zěn me tiáo zhěng?",
                    meaningVi = "Vâng, độ ngọt và lượng đá bạn muốn điều chỉnh thế nào ạ?"
                ),
                DialogueLine(
                    id = "dlg1_l4", speakerZh = "你", speakerVi = "Bạn", isUserSide = true,
                    textZh = "微糖去冰，謝謝！",
                    zhuyin = "ㄨㄟˊ ㄊㄤˊ ㄑㄩˋ ㄅㄧㄥ，ㄒㄧㄝˋ ˙ㄒㄧㄝ！",
                    pinyin = "wéi táng qù bīng, xiè xie!",
                    meaningVi = "Ít đường (30%) không đá, cảm ơn!"
                ),
                DialogueLine(
                    id = "dlg1_l5", speakerZh = "店員", speakerVi = "Nhân viên", isUserSide = false,
                    textZh = "一共六十元，需要載具嗎？",
                    zhuyin = "ㄧˊ ㄍㄨㄥˋ ㄌㄧㄡˋ ㄕˊ ㄩㄢˊ，ㄒㄩ ㄧㄠˋ ㄗㄞˋ ㄐㄩˋ ˙ㄇㄚ？",
                    pinyin = "yí gòng liù shí yuán, xū yào zài jù ma?",
                    meaningVi = "Tổng cộng 60 Đài tệ, bạn có cần lưu hóa đơn vào mã vạch không?"
                ),
                DialogueLine(
                    id = "dlg1_l6", speakerZh = "你", speakerVi = "Bạn", isUserSide = true,
                    textZh = "不用，我拿紙本發票就好，謝謝。",
                    zhuyin = "ㄅㄨˊ ㄩㄥˋ，ㄨㄛˇ ㄋㄚˊ ㄓˇ ㄅㄣˇ ㄈㄚ ㄆㄧㄠˋ ㄐㄧㄡˋ ㄏㄠˇ，ㄒㄧㄝˋ ˙ㄒㄧㄝ。",
                    pinyin = "bú yòng, wǒ ná zhǐ běn fā piào jiù hǎo, xiè xie.",
                    meaningVi = "Không cần, tôi lấy hóa đơn giấy là được, cảm ơn."
                )
            ),
            keyPhrases = listOf(
                DialoguePhrase("dlg1_p1", "半糖少冰", "ㄅㄢˋ ㄊㄤˊ ㄕㄠˇ ㄅㄧㄥ", "Nửa đường (50%), ít đá"),
                DialoguePhrase("dlg1_p2", "無糖微冰", "ㄨˊ ㄊㄤˊ ㄨㄟˊ ㄅㄧㄥ", "Không đường, rất ít đá"),
                DialoguePhrase("dlg1_p3", "我要加椰果", "ㄨㄛˇ ㄧㄠˋ ㄐㄧㄚ ㄧㄝˊ ㄍㄨㄛˇ", "Tôi muốn thêm thạch dừa"),
                DialoguePhrase("dlg1_p4", "不用袋子", "ㄅㄨˊ ㄩㄥˋ ㄉㄞˋ ˙ㄗ", "Không cần túi ni-lông")
            ),
            cultureTipVi = "Ở Đài Loan, nhân viên rất hay hỏi 「載具嗎？」(lưu hóa đơn điện tử統一發票 để quay số trúng thưởng mỗi 2 tháng). Người chưa đăng ký chỉ cần nói 「不用，謝謝」hoặc đưa 統一發票 vào hòm từ thiện!"
        ),

        // 2. Convenience Store (7-11 / FamilyMart)
        DialogueScenario(
            id = "dlg_convenience_store",
            number = 2,
            titleZh = "超商結帳與取貨",
            titleVi = "Cửa hàng tiện lợi & nhận hàng",
            subtitleVi = "Thanh toán thẻ EasyCard, hâm nóng đồ ăn & lấy bưu kiện",
            levelLabel = "Cơ bản",
            lines = listOf(
                DialogueLine(
                    id = "dlg2_l1", speakerZh = "你", speakerVi = "Bạn", isUserSide = true,
                    textZh = "你好，我要取貨，手機末三碼是四五六。",
                    zhuyin = "ㄋㄧˇ ㄏㄠˇ，ㄨㄛˇ ㄧㄠˋ ㄑㄩˇ ㄏㄨㄛˋ，ㄕㄡˇ ㄐㄧ ㄇㄛˋ ㄙㄢ ㄇㄚˇ ㄕˋ ㄙˋ ㄨˇ ㄌㄧㄡˋ。",
                    pinyin = "nǐ hǎo, wǒ yào qǔ huò, shǒu jī mò sān mǎ shì sì wǔ liù.",
                    meaningVi = "Xin chào, tôi muốn lấy hàng, 3 số cuối điện thoại là 456."
                ),
                DialogueLine(
                    id = "dlg2_l2", speakerZh = "店員", speakerVi = "Nhân viên", isUserSide = false,
                    textZh = "請問大名？可以看一下證件嗎？",
                    zhuyin = "ㄑㄧㄥˇ ㄨㄣˋ ㄉㄚˋ ㄇㄧㄥˊ？ㄎㄜˇ ㄧˇ ㄎㄢˋ ㄧˊ ㄒㄧㄚˋ ㄓㄥˋ ㄐㄧㄢˋ ˙ㄇㄚ？",
                    pinyin = "qǐng wèn dà míng? kě yǐ kàn yí xià zhèng jiàn ma?",
                    meaningVi = "Xin hỏi tên bạn là gì? Cho mình xem giấy tờ tùy thân nhé?"
                ),
                DialogueLine(
                    id = "dlg2_l3", speakerZh = "你", speakerVi = "Bạn", isUserSide = true,
                    textZh = "好的，這是我的居留證。另外這個便當要微波。",
                    zhuyin = "ㄏㄠˇ ˙ㄉㄜ，ㄓㄜˋ ㄕˋ ㄨㄛˇ ˙ㄉㄜ ㄐㄩ ㄌㄧㄡˊ ㄓㄥˋ。ㄌㄧㄥˋ ㄨㄞˋ ㄓㄜˋ ˙ㄍㄜ ㄅㄧㄢˋ ㄉㄤ ㄧㄠˋ ㄨㄟˊ ㄅㄛ。",
                    pinyin = "hǎo de, zhè shì wǒ de jū liú zhèng. lìng wài zhè ge biàn dāng yào wéi bō.",
                    meaningVi = "Vâng, đây là thẻ cư trú của tôi. Ngoài ra hộp cơm này nhờ hâm nóng nhé."
                ),
                DialogueLine(
                    id = "dlg2_l4", speakerZh = "店員", speakerVi = "Nhân viên", isUserSide = false,
                    textZh = "沒問題！請問需要袋子嗎？",
                    zhuyin = "ㄇㄟˊ ㄨㄣˋ ㄊㄧˊ！ㄑㄧㄥˇ ㄨㄣˋ ㄒㄩ ㄧㄠˋ ㄉㄞˋ ˙ㄗ ˙ㄇㄚ？",
                    pinyin = "méi wèn tí! qǐng wèn xū yào dài zi ma?",
                    meaningVi = "Không vấn đề gì! Bạn có cần mua túi không ạ?"
                ),
                DialogueLine(
                    id = "dlg2_l5", speakerZh = "你", speakerVi = "Bạn", isUserSide = true,
                    textZh = "不用，我自己有帶。我刷悠遊卡。",
                    zhuyin = "ㄅㄨˊ ㄩㄥˋ，ㄨㄛˇ ㄗˋ ㄐㄧˇ ㄧㄡˇ ㄉㄞˋ。ㄨㄛˇ ㄕㄨㄚ ㄧㄡ ㄧㄡˊ ㄎㄚˇ。",
                    pinyin = "bú yòng, wǒ zì jǐ yǒu dài. wǒ shuā yōu yóu kǎ.",
                    meaningVi = "Không cần, tôi tự mang túi rồi. Tôi quẹt thẻ EasyCard."
                )
            ),
            keyPhrases = listOf(
                DialoguePhrase("dlg2_p1", "幫我加熱", "ㄅㄤ ㄨㄛˇ ㄐㄧㄚ ㄖㄜˋ", "Nhờ hâm nóng giúp tôi"),
                DialoguePhrase("dlg2_p2", "我要儲值悠遊卡", "ㄨㄛˇ ㄧㄠˋ ㄔㄨˊ ㄓˊ ㄧㄡ ㄧㄡˊ ㄎㄚˇ", "Tôi muốn nạp tiền thẻ EasyCard"),
                DialoguePhrase("dlg2_p3", "我有會員", "ㄨㄛˇ ㄧㄡˇ ㄏㄨㄟˋ ㄩㄢˊ", "Tôi có tài khoản thành viên"),
                DialoguePhrase("dlg2_p4", "不用收據", "ㄅㄨˊ ㄩㄥˋ ㄕㄡ ㄐㄩˋ", "Không cần biên lai")
            ),
            cultureTipVi = "Tại 7-11 hay FamilyMart (全家), túi ni-lông phải mua riêng (1–2 Đài tệ). Khi nhận đơn Shopee/Shop đã trả tiền trước (免付款取貨), bắt buộc phải xuất trình thẻ cư trú (居留證) hoặc hộ chiếu trùng tên người nhận!"
        ),

        // 3. MRT & Bus
        DialogueScenario(
            id = "dlg_mrt_bus",
            number = 3,
            titleZh = "搭捷運與公車",
            titleVi = "Đi tàu điện MRT & xe buýt",
            subtitleVi = "Nạp thẻ EasyCard, chuyển tuyến và hỏi trạm xuống",
            levelLabel = "Cơ bản",
            lines = listOf(
                DialogueLine(
                    id = "dlg3_l1", speakerZh = "你", speakerVi = "Bạn", isUserSide = true,
                    textZh = "不好意思，請問去台北一零一要搭哪一條線？",
                    zhuyin = "ㄅㄨˋ ㄏㄠˇ ㄧˋ ˙ㄙ，ㄑㄧㄥˇ ㄨㄣˋ ㄑㄩˋ ㄊㄞˊ ㄅㄟˇ ㄧ ㄌㄧㄥˊ ㄧ ㄧㄠˋ ㄉㄚ ㄋㄚˇ ㄧˋ ㄊㄧㄠˊ ㄒㄧㄢˋ？",
                    pinyin = "bù hǎo yì si, qǐng wèn qù tái běi yī líng yī yào dā nǎ yì tiáo xiàn?",
                    meaningVi = "Xin lỗi, cho hỏi đi Taipei 101 thì đi tuyến nào ạ?"
                ),
                DialogueLine(
                    id = "dlg3_l2", speakerZh = "站務員", speakerVi = "Nhân viên ga", isUserSide = false,
                    textZh = "你先搭藍線到台北車站，再轉紅線就可以了。",
                    zhuyin = "ㄋㄧˇ ㄒㄧㄢ ㄉㄚ ㄌㄢˊ ㄒㄧㄢˋ ㄉㄠˋ ㄊㄞˊ ㄅㄟˇ ㄔㄜ ㄓㄢˋ，ㄗㄞˋ ㄓㄨㄢˇ ㄏㄨㄥˊ ㄒㄧㄢˋ ㄐㄧㄡˋ ㄎㄜˇ ㄧˇ ˙ㄌㄜ。",
                    pinyin = "nǐ xiān dā lán xiàn dào tái běi chē zhàn, zài zhuǎn hóng xiàn jiù kě yǐ le.",
                    meaningVi = "Bạn đi tuyến Xanh dương tới Ga Đài Bắc trước, rồi chuyển sang tuyến Đỏ là được."
                ),
                DialogueLine(
                    id = "dlg3_l3", speakerZh = "你", speakerVi = "Bạn", isUserSide = true,
                    textZh = "請問悠遊卡餘額不夠，在哪裡加值？",
                    zhuyin = "ㄑㄧㄥˇ ㄨㄣˋ ㄧㄡ ㄧㄡˊ ㄎㄚˇ ㄩˊ ㄜˊ ㄅㄨˊ ㄍㄡˋ，ㄗㄞˋ ㄋㄚˇ ˙ㄌㄧ ㄐㄧㄚ ㄓˊ？",
                    pinyin = "qǐng wèn yōu yóu kǎ yú é bú gòu, zài nǎ li jiā zhí?",
                    meaningVi = "Xin hỏi thẻ EasyCard không đủ tiền thì nạp ở đâu ạ?"
                ),
                DialogueLine(
                    id = "dlg3_l4", speakerZh = "站務員", speakerVi = "Nhân viên ga", isUserSide = false,
                    textZh = "前面那台自動加值機就可以加值了。",
                    zhuyin = "ㄑㄧㄢˊ ㄇㄧㄢˋ ㄋㄚˋ ㄊㄞˊ ㄗˋ ㄉㄨㄥˋ ㄐㄧㄚ ㄓˊ ㄐㄧ ㄐㄧㄡˋ ㄎㄜˇ ㄧˇ ㄐㄧㄚ ㄓˊ ˙ㄌㄜ。",
                    pinyin = "qián miàn nà tái zì dòng jiā zhí jī jiù kě yǐ jiā zhí le.",
                    meaningVi = "Máy nạp tiền tự động ở phía trước là có thể nạp được rồi."
                ),
                DialogueLine(
                    id = "dlg3_l5", speakerZh = "你", speakerVi = "Bạn", isUserSide = true,
                    textZh = "謝謝你，順便問一下，轉公車也有優惠嗎？",
                    zhuyin = "ㄒㄧㄝˋ ˙ㄒㄧㄝ ㄋㄧˇ，ㄕㄨㄣˋ ㄅㄧㄢˋ ㄨㄣˋ ㄧˊ ㄒㄧㄚˋ，ㄓㄨㄢˇ ㄍㄨㄥ ㄔㄜ ㄧㄝˇ ㄧㄡˇ ㄧㄡ ㄏㄨㄟˋ ˙ㄇㄚ？",
                    pinyin = "xiè xie nǐ, shùn biàn wèn yí xià, zhuǎn gōng chē yě yǒu yōu huì ma?",
                    meaningVi = "Cảm ơn bạn, tiện hỏi luôn là chuyển sang xe buýt có được giảm giá không?"
                ),
                DialogueLine(
                    id = "dlg3_l6", speakerZh = "站務員", speakerVi = "Nhân viên ga", isUserSide = false,
                    textZh = "有的，一小時內轉乘會自動折扣。",
                    zhuyin = "ㄧㄡˇ ˙ㄉㄜ，ㄧˋ ㄒㄧㄠˇ ㄕˊ ㄋㄟˋ ㄓㄨㄢˇ ㄔㄥˊ ㄏㄨㄟˋ ㄗˋ ㄉㄨㄥˋ ㄓㄜˊ ㄎㄡˋ。",
                    pinyin = "yǒu de, yì xiǎo shí nèi zhuǎn chéng huì zì dòng zhé kòu.",
                    meaningVi = "Có ạ, chuyển chuyến trong vòng 1 tiếng sẽ tự động giảm giá."
                )
            ),
            keyPhrases = listOf(
                DialoguePhrase("dlg3_p1", "不好意思，我要下車", "ㄅㄨˋ ㄏㄠˇ ㄧˋ ˙ㄙ，ㄨㄛˇ ㄧㄠˋ ㄒㄧㄚˋ ㄔㄜ", "Xin lỗi, cho tôi xuống xe"),
                DialoguePhrase("dlg3_p2", "上下車都要刷卡", "ㄕㄤˋ ㄒㄧㄚˋ ㄔㄜ ㄉㄡ ㄧㄠˋ ㄕㄨㄚ ㄎㄚˇ", "Lên và xuống xe buýt đều phải quẹt thẻ"),
                DialoguePhrase("dlg3_p3", "這一站到哪裡？", "ㄓㄜˋ ㄧˊ ㄓㄢˋ ㄉㄠˋ ㄋㄚˇ ˙ㄌㄧ？", "Trạm này là ở đâu vậy?"),
                DialoguePhrase("dlg3_p4", "請坐博愛座", "ㄑㄧㄥˇ ㄗㄨㄛˋ ㄅㄛˊ ㄞˋ ㄗㄨㄛˋ", "Xin mời ngồi ghế ưu tiên")
            ),
            cultureTipVi = "Trên tàu điện MRT Đài Loan tuyệt đối CẤM ăn uống (kể cả uống nước lọc hay nhai kẹo cao su) sau khi qua cổng soát vé — vi phạm có thể bị phạt từ 1.500 Đài tệ trở lên! Trên xe buýt, hãy vẫy tay khi xe tới và bấm chuông下車鈴 trước khi xuống."
        ),

        // 4. Night Market Food Stall
        DialogueScenario(
            id = "dlg_night_market",
            number = 4,
            titleZh = "夜市小吃攤",
            titleVi = "Mua đồ ăn ở chợ đêm",
            subtitleVi = "Gọi gà rán, chọn độ cay, cắt miếng và tính tiền",
            levelLabel = "Thực dụng",
            lines = listOf(
                DialogueLine(
                    id = "dlg4_l1", speakerZh = "你", speakerVi = "Bạn", isUserSide = true,
                    textZh = "老闆，我要一份雞排和一份臭豆腐。",
                    zhuyin = "ㄌㄠˇ ㄅㄢˇ，ㄨㄛˇ ㄧㄠˋ ㄧˊ ㄈㄣˋ ㄐㄧ ㄆㄞˊ ㄏㄢˋ ㄧˊ ㄈㄣˋ ㄔㄡˋ ㄉㄡˋ ˙ㄈㄨ。",
                    pinyin = "lǎo bǎn, wǒ yào yí fèn jī pái hàn yí fèn chòu dòu fu.",
                    meaningVi = "Chủ quán ơi, cho tôi một phần gà rán lớn và một phần đậu hũ thối."
                ),
                DialogueLine(
                    id = "dlg4_l2", speakerZh = "老闆", speakerVi = "Chủ quán", isUserSide = false,
                    textZh = "雞排要切嗎？要不要加辣？",
                    zhuyin = "ㄐㄧ ㄆㄞˊ ㄧㄠˋ ㄑㄧㄝ ˙ㄇㄚ？ㄧㄠˋ ㄅㄨˊ ㄧㄠˋ ㄐㄧㄚ ㄌㄚˋ？",
                    pinyin = "jī pái yào qiē ma? yào bú yào jiā là?",
                    meaningVi = "Gà rán có cắt miếng không? Có thêm cay không?"
                ),
                DialogueLine(
                    id = "dlg4_l3", speakerZh = "你", speakerVi = "Bạn", isUserSide = true,
                    textZh = "要切，幫我加小辣就好，謝謝。",
                    zhuyin = "ㄧㄠˋ ㄑㄧㄝ，ㄅㄤ ㄨㄛˇ ㄐㄧㄚ ㄒㄧㄠˇ ㄌㄚˋ ㄐㄧㄡˋ ㄏㄠˇ，ㄒㄧㄝˋ ˙ㄒㄧㄝ。",
                    pinyin = "yào qiē, bāng wǒ jiā xiǎo là jiù hǎo, xiè xie.",
                    meaningVi = "Có cắt ạ, cho tôi cay nhẹ thôi, cảm ơn."
                ),
                DialogueLine(
                    id = "dlg4_l4", speakerZh = "老闆", speakerVi = "Chủ quán", isUserSide = false,
                    textZh = "好，臭豆腐要外帶還是內用？",
                    zhuyin = "ㄏㄠˇ，ㄔㄡˋ ㄉㄡˋ ˙ㄈㄨ ㄧㄠˋ ㄨㄞˋ ㄉㄞˋ ㄏㄞˊ ㄕˋ ㄋㄟˋ ㄩㄥˋ？",
                    pinyin = "hǎo, chòu dòu fu yào wài dài hái shì nèi yòng?",
                    meaningVi = "Được rồi, đậu hũ thối mang đi hay ăn tại chỗ?"
                ),
                DialogueLine(
                    id = "dlg4_l5", speakerZh = "你", speakerVi = "Bạn", isUserSide = true,
                    textZh = "全部外帶，請問總共多少錢？",
                    zhuyin = "ㄑㄩㄢˊ ㄅㄨˋ ㄨㄞˋ ㄉㄞˋ，ㄑㄧㄥˇ ㄨㄣˋ ㄗㄨㄥˇ ㄍㄨㄥˋ ㄉㄨㄛ ㄕㄠˇ ㄑㄧㄢˊ？",
                    pinyin = "quán bù wài dài, qǐng wèn zǒng gòng duō shǎo qián?",
                    meaningVi = "Tất cả mang đi ạ, cho hỏi tổng cộng bao nhiêu tiền?"
                ),
                DialogueLine(
                    id = "dlg4_l6", speakerZh = "老闆", speakerVi = "Chủ quán", isUserSide = false,
                    textZh = "總共一百五十元，旁邊等一下喔！",
                    zhuyin = "ㄗㄨㄥˇ ㄍㄨㄥˋ ㄧˋ ㄅㄞˇ ㄨˇ ㄕˊ ㄩㄢˊ，ㄆㄤˊ ㄅㄧㄢ ㄉㄥˇ ㄧˊ ㄒㄧㄚˋ ˙ㄛ！",
                    pinyin = "zǒng gòng yì bǎi wǔ shí yuán, páng biān děng yí xià o!",
                    meaningVi = "Tổng cộng 150 Đài tệ, đợi một chút ở bên cạnh nhé!"
                )
            ),
            keyPhrases = listOf(
                DialoguePhrase("dlg4_p1", "不要香菜", "ㄅㄨˊ ㄧㄠˋ ㄒㄧㄤ ㄘㄞˋ", "Không lấy rau mùi (ngò)"),
                DialoguePhrase("dlg4_p2", "不要切，加胡椒鹽", "ㄅㄨˊ ㄧㄠˋ ㄑㄧㄝ，ㄐㄧㄚ ㄏㄨˊ ㄐㄧㄠ ㄧㄢˊ", "Không cắt, rắc muối tiêu"),
                DialoguePhrase("dlg4_p3", "中辣 / 大辣", "ㄓㄨㄥ ㄌㄚˋ / ㄉㄚˋ ㄌㄚˋ", "Cay vừa / rất cay"),
                DialoguePhrase("dlg4_p4", "我要多一點醬", "ㄨㄛˇ ㄧㄠˋ ㄉㄨㄛ ㄧˋ ㄉㄧㄢˇ ㄐㄧㄤˋ", "Cho tôi thêm chút nước sốt")
            ),
            cultureTipVi = "Ở chợ đêm Đài Loan (夜市), nhiều sạp hàng nhỏ chỉ nhận tiền mặt (現金) nên hãy chuẩn bị sẵn tiền lẻ 100 Đài tệ và tiền xu. Từ 「老闆」(chủ quán) dùng lịch sự cho cả nam lẫn nữ (hoặc gọi 「老闆娘」cho cô chủ)."
        ),

        // 5. Asking Directions
        DialogueScenario(
            id = "dlg_directions",
            number = 5,
            titleZh = "問路與找地點",
            titleVi = "Hỏi đường & tìm địa điểm",
            subtitleVi = "Rẽ trái/phải, đi thẳng, qua đèn đỏ và hỏi khoảng cách",
            levelLabel = "Cơ bản",
            lines = listOf(
                DialogueLine(
                    id = "dlg5_l1", speakerZh = "你", speakerVi = "Bạn", isUserSide = true,
                    textZh = "不好意思，請問這附近有便利商店嗎？",
                    zhuyin = "ㄅㄨˋ ㄏㄠˇ ㄧˋ ˙ㄙ，ㄑㄧㄥˇ ㄨㄣˋ ㄓㄜˋ ㄈㄨˋ ㄐㄧㄣˋ ㄧㄡˇ ㄅㄧㄢˋ ㄌㄧˋ ㄕㄤ ㄉㄧㄢˋ ˙ㄇㄚ？",
                    pinyin = "bù hǎo yì si, qǐng wèn zhè fù jìn yǒu biàn lì shāng diàn ma?",
                    meaningVi = "Xin lỗi, cho hỏi gần đây có cửa hàng tiện lợi không ạ?"
                ),
                DialogueLine(
                    id = "dlg5_l2", speakerZh = "路人", speakerVi = "Người đi đường", isUserSide = false,
                    textZh = "有喔！你往前直走，看到紅綠燈右轉。",
                    zhuyin = "ㄧㄡˇ ˙ㄛ！ㄋㄧˇ ㄨㄤˇ ㄑㄧㄢˊ ㄓˊ ㄗㄡˇ，ㄎㄢˋ ㄉㄠˋ ㄏㄨㄥˊ ㄌㄩˋ ㄉㄥ ㄧㄡˋ ㄓㄨㄢˇ。",
                    pinyin = "yǒu o! nǐ wǎng qián zhí zǒu, kàn dào hóng lǜ dēng yòu zhuǎn.",
                    meaningVi = "Có đó! Bạn đi thẳng về phía trước, thấy đèn giao thông thì rẽ phải."
                ),
                DialogueLine(
                    id = "dlg5_l3", speakerZh = "你", speakerVi = "Bạn", isUserSide = true,
                    textZh = "請問走路大概要多久？",
                    zhuyin = "ㄑㄧㄥˇ ㄨㄣˋ ㄗㄡˇ ㄌㄨˋ ㄉㄚˋ ㄍㄞˋ ㄧㄠˋ ㄉㄨㄛ ㄐㄧㄡˇ？",
                    pinyin = "qǐng wèn zǒu lù dà gài yào duō jiǔ?",
                    meaningVi = "Xin hỏi đi bộ mất khoảng bao lâu ạ?"
                ),
                DialogueLine(
                    id = "dlg5_l4", speakerZh = "路人", speakerVi = "Người đi đường", isUserSide = false,
                    textZh = "很近，大概走五分鐘就在你的左手邊。",
                    zhuyin = "ㄏㄣˇ ㄐㄧㄣˋ，ㄉㄚˋ ㄍㄞˋ ㄗㄡˇ ㄨˇ ㄈㄣ ㄓㄨㄥ ㄐㄧㄡˋ ㄗㄞˋ ㄋㄧˇ ˙ㄉㄜ ㄗㄨㄛˇ ㄕㄡˇ ㄅㄧㄢ。",
                    pinyin = "hěn jìn, dà gài zǒu wǔ fēn zhōng jiù zài nǐ de zuǒ shǒu biān.",
                    meaningVi = "Gần lắm, đi bộ khoảng 5 phút là ở bên tay trái bạn."
                ),
                DialogueLine(
                    id = "dlg5_l5", speakerZh = "你", speakerVi = "Bạn", isUserSide = true,
                    textZh = "太好了，非常謝謝你！",
                    zhuyin = "ㄊㄞˋ ㄏㄠˇ ˙ㄌㄜ，ㄈㄟ ㄔㄤˊ ㄒㄧㄝˋ ˙ㄒㄧㄝ ㄋㄧˇ！",
                    pinyin = "tài hǎo le, fēi cháng xiè xie nǐ!",
                    meaningVi = "Tốt quá, cảm ơn bạn rất nhiều!"
                )
            ),
            keyPhrases = listOf(
                DialoguePhrase("dlg5_p1", "十字路口左轉", "ㄕˊ ㄗˋ ㄌㄨˋ ㄎㄡˇ ㄗㄨㄛˇ ㄓㄨㄢˇ", "Rẽ trái ở ngã tư"),
                DialoguePhrase("dlg5_p2", "對面就是郵局", "ㄉㄨㄟˋ ㄇㄧㄢˋ ㄐㄧㄡˋ ㄕˋ ㄧㄡˊ ㄐㄩˊ", "Đối diện chính là bưu điện"),
                DialoguePhrase("dlg5_p3", "就在旁邊", "ㄐㄧㄡˋ ㄗㄞˋ ㄆㄤˊ ㄅㄧㄢ", "Nằm ngay bên cạnh"),
                DialoguePhrase("dlg5_p4", "這裡離車站遠嗎？", "ㄓㄜˋ ˙ㄌㄧ ㄌㄧˊ ㄔㄜ ㄓㄢˋ ㄩㄢˇ ˙ㄇㄚ？", "Chỗ này cách ga có xa không?")
            ),
            cultureTipVi = "Người Đài Loan rất nhiệt tình chỉ đường! Khi mở đầu câu hỏi, hãy luôn dùng 「不好意思，請問……」 (Xin lỗi, cho hỏi...) để tạo thiện cảm. Chú ý người Đài Loan đọc từ「垃圾」(rác) là ㄌㄜˋ ㄙㄜˋ và 「附近」rất ngắn gọn."
        ),

        // 6. Restaurant Dining
        DialogueScenario(
            id = "dlg_restaurant",
            number = 6,
            titleZh = "餐廳用餐與結帳",
            titleVi = "Ăn uống ở quán & thanh toán",
            subtitleVi = "Báo số người, gọi món, kiêng gia vị & thanh toán",
            levelLabel = "Thực dụng",
            lines = listOf(
                DialogueLine(
                    id = "dlg6_l1", speakerZh = "店員", speakerVi = "Nhân viên", isUserSide = false,
                    textZh = "歡迎光臨，請問幾位？內用還是外帶？",
                    zhuyin = "ㄏㄨㄢ ㄧㄥˊ ㄍㄨㄤ ㄌㄧㄣˊ，ㄑㄧㄥˇ ㄨㄣˋ ㄐㄧˇ ㄨㄟˋ？ㄋㄟˋ ㄩㄥˋ ㄏㄞˊ ㄕˋ ㄨㄞˋ ㄉㄞˋ？",
                    pinyin = "huān yíng guāng lín, qǐng wèn jǐ wèi? nèi yòng hái shì wài dài?",
                    meaningVi = "Chào mừng quý khách, xin hỏi đi mấy người? Ăn tại chỗ hay mang đi ạ?"
                ),
                DialogueLine(
                    id = "dlg6_l2", speakerZh = "你", speakerVi = "Bạn", isUserSide = true,
                    textZh = "兩位內用，請問有中文跟英文菜單嗎？",
                    zhuyin = "ㄌㄧㄤˇ ㄨㄟˋ ㄋㄟˋ ㄩㄥˋ，ㄑㄧㄥˇ ㄨㄣˋ ㄧㄡˇ ㄓㄨㄥ ㄨㄣˊ ㄍㄣ ㄧㄥ ㄨㄣˊ ㄘㄞˋ ㄉㄢ ˙ㄇㄚ？",
                    pinyin = "liǎng wèi nèi yòng, qǐng wèn yǒu zhōng wén gēn yīng wén cài dān ma?",
                    meaningVi = "Hai người ăn tại chỗ, cho hỏi có thực đơn tiếng Trung và tiếng Anh không ạ?"
                ),
                DialogueLine(
                    id = "dlg6_l3", speakerZh = "店員", speakerVi = "Nhân viên", isUserSide = false,
                    textZh = "這邊請，劃好單再拿到櫃檯結帳喔。",
                    zhuyin = "ㄓㄜˋ ㄅㄧㄢ ㄑㄧㄥˇ，ㄏㄨㄚˋ ㄏㄠˇ ㄉㄢ ㄗㄞˋ ㄋㄚˊ ㄉㄠˋ ㄍㄨㄟˋ ㄊㄞˊ ㄐㄧㄝˊ ㄓㄤˋ ˙ㄛ。",
                    pinyin = "zhè biān qǐng, huà hǎo dān zài ná dào guì tái jié zhàng o.",
                    meaningVi = "Mời đi lối này, chọn món xong thì mang phiếu ra quầy thanh toán nhé."
                ),
                DialogueLine(
                    id = "dlg6_l4", speakerZh = "你", speakerVi = "Bạn", isUserSide = true,
                    textZh = "請問這道菜可以不加牛肉嗎？",
                    zhuyin = "ㄑㄧㄥˇ ㄨㄣˋ ㄓㄜˋ ㄉㄠˋ ㄘㄞˋ ㄎㄜˇ ㄧˇ ㄅㄨˋ ㄐㄧㄚ ㄋㄧㄡˊ ㄖㄡˋ ˙ㄇㄚ？",
                    pinyin = "qǐng wèn zhè dào cài kě yǐ bù jiā niú ròu ma?",
                    meaningVi = "Xin hỏi món này có thể không bỏ thịt bò được không ạ?"
                ),
                DialogueLine(
                    id = "dlg6_l5", speakerZh = "店員", speakerVi = "Nhân viên", isUserSide = false,
                    textZh = "可以，我們幫你換成青菜。",
                    zhuyin = "ㄎㄜˇ ㄧˇ，ㄨㄛˇ ˙ㄇㄣ ㄅㄤ ㄋㄧˇ ㄏㄨㄢˋ ㄔㄥˊ ㄑㄧㄥ ㄘㄞˋ。",
                    pinyin = "kě yǐ, wǒ men bāng nǐ huàn chéng qīng cài.",
                    meaningVi = "Được ạ, bên mình đổi sang rau xanh cho bạn nhé."
                ),
                DialogueLine(
                    id = "dlg6_l6", speakerZh = "你", speakerVi = "Bạn", isUserSide = true,
                    textZh = "太好了！請問這裡可以刷卡嗎？",
                    zhuyin = "ㄊㄞˋ ㄏㄠˇ ˙ㄌㄜ！ㄑㄧㄥˇ ㄨㄣˋ ㄓㄜˋ ˙ㄌㄧ ㄎㄜˇ ㄧˇ ㄕㄨㄚ ㄎㄚˇ ˙ㄇㄚ？",
                    pinyin = "tài hǎo le! qǐng wèn zhè li kě yǐ shuā kǎ ma?",
                    meaningVi = "Tốt quá! Cho hỏi ở đây có quẹt thẻ được không ạ?"
                )
            ),
            keyPhrases = listOf(
                DialoguePhrase("dlg6_p1", "麻煩幫我結帳", "ㄇㄚˊ ˙ㄈㄢ ㄅㄤ ㄨㄛˇ ㄐㄧㄝˊ ㄓㄤˋ", "Làm phiền tính tiền giúp tôi"),
                DialoguePhrase("dlg6_p2", "可以打包嗎？", "ㄎㄜˇ ㄧˇ ㄉㄚˇ ㄅㄠ ˙ㄇㄚ？", "Có thể gói mang về được không?"),
                DialoguePhrase("dlg6_p3", "我不吃辣", "ㄨㄛˇ ㄅㄨˋ ㄔ ㄌㄚˋ", "Tôi không ăn cay"),
                DialoguePhrase("dlg6_p4", "碗筷在這裡", "ㄨㄢˇ ㄎㄨㄞˋ ㄗㄞˋ ㄓㄜˋ ˙ㄌㄧ", "Bát đũa ở ngay đây")
            ),
            cultureTipVi = "Tại quán ăn bình dân Đài Loan, khách thường tự đánh dấu món trên phiếu (劃單), mang ra quầy trả tiền trước rồi ngồi đợi món. Không cần để tiền tip (小費) — một số nhà hàng lớn sẽ tính sẵn 10% phí phục vụ (服務費)."
        ),

        // 7. Clinic Visit
        DialogueScenario(
            id = "dlg_clinic",
            number = 7,
            titleZh = "診所看病",
            titleVi = "Đi khám ở phòng khám",
            subtitleVi = "Đăng ký bằng thẻ bảo hiểm, tả triệu chứng & uống thuốc",
            levelLabel = "Thực dụng",
            lines = listOf(
                DialogueLine(
                    id = "dlg7_l1", speakerZh = "你", speakerVi = "Bạn", isUserSide = true,
                    textZh = "你好，我要掛號，這是我的健保卡。",
                    zhuyin = "ㄋㄧˇ ㄏㄠˇ，ㄨㄛˇ ㄧㄠˋ ㄍㄨㄚˋ ㄏㄠˋ，ㄓㄜˋ ㄕˋ ㄨㄛˇ ˙ㄉㄜ ㄐㄧㄢˋ ㄅㄠˇ ㄎㄚˇ。",
                    pinyin = "nǐ hǎo, wǒ yào guà hào, zhè shì wǒ de jiàn bǎo kǎ.",
                    meaningVi = "Xin chào, tôi muốn đăng ký khám bệnh, đây là thẻ bảo hiểm y tế của tôi."
                ),
                DialogueLine(
                    id = "dlg7_l2", speakerZh = "醫生", speakerVi = "Bác sĩ", isUserSide = false,
                    textZh = "你哪裡不舒服？什麼時候開始的？",
                    zhuyin = "ㄋㄧˇ ㄋㄚˇ ˙ㄌㄧ ㄅㄨˋ ㄕㄨ ㄈㄨˊ？ㄕㄣˊ ˙ㄇㄜ ㄕˊ ㄏㄡˋ ㄎㄞ ㄕˇ ˙ㄉㄜ？",
                    pinyin = "nǐ nǎ li bù shū fú? shén me shí hòu kāi shǐ de?",
                    meaningVi = "Bạn khó chịu ở đâu? Bắt đầu từ khi nào?"
                ),
                DialogueLine(
                    id = "dlg7_l3", speakerZh = "你", speakerVi = "Bạn", isUserSide = true,
                    textZh = "我從昨天晚上開始發燒、喉嚨痛。",
                    zhuyin = "ㄨㄛˇ ㄘㄨㄥˊ ㄗㄨㄛˊ ㄊㄧㄢ ㄨㄢˇ ˙ㄕㄤ ㄎㄞ ㄕˇ ㄈㄚ ㄕㄠ、ㄏㄡˊ ㄌㄨㄥˊ ㄊㄨㄥˋ。",
                    pinyin = "wǒ cóng zuó tiān wǎn shang kāi shǐ fā shāo, hóu lóng tòng.",
                    meaningVi = "Tôi bị sốt và đau họng từ tối hôm qua."
                ),
                DialogueLine(
                    id = "dlg7_l4", speakerZh = "醫生", speakerVi = "Bác sĩ", isUserSide = false,
                    textZh = "有點感冒了，我開三天的藥給你。",
                    zhuyin = "ㄧㄡˇ ㄉㄧㄢˇ ㄍㄢˇ ㄇㄠˋ ˙ㄌㄜ，ㄨㄛˇ ㄎㄞ ㄙㄢ ㄊㄧㄢ ˙ㄉㄜ ㄧㄠˋ ㄍㄟˇ ㄋㄧˇ。",
                    pinyin = "yǒu diǎn gǎn mào le, wǒ kāi sān tiān de yào gěi nǐ.",
                    meaningVi = "Bị cảm nhẹ rồi, bác sĩ kê cho bạn 3 ngày thuốc nhé."
                ),
                DialogueLine(
                    id = "dlg7_l5", speakerZh = "醫生", speakerVi = "Bác sĩ", isUserSide = false,
                    textZh = "三餐飯後吃，記得多喝溫水多休息。",
                    zhuyin = "ㄙㄢ ㄘㄢ ㄈㄢˋ ㄏㄡˋ ㄔ，ㄐㄧˋ ˙ㄉㄜ ㄉㄨㄛ ㄏㄜ ㄨㄣ ㄕㄨㄟˇ ㄉㄨㄛ ㄒㄧㄡ ㄒㄧˊ。",
                    pinyin = "sān cān fàn hòu chī, jì de duō hē wēn shuǐ duō xiū xí.",
                    meaningVi = "Uống sau 3 bữa ăn, nhớ uống nhiều nước ấm và nghỉ ngơi nhé."
                ),
                DialogueLine(
                    id = "dlg7_l6", speakerZh = "你", speakerVi = "Bạn", isUserSide = true,
                    textZh = "好的，謝謝醫生！",
                    zhuyin = "ㄏㄠˇ ˙ㄉㄜ，ㄒㄧㄝˋ ˙ㄒㄧㄝ ㄧ ㄕㄥ！",
                    pinyin = "hǎo de, xiè xie yī shēng!",
                    meaningVi = "Vâng, cảm ơn bác sĩ!"
                )
            ),
            keyPhrases = listOf(
                DialoguePhrase("dlg7_p1", "流鼻水、咳嗽", "ㄌㄧㄡˊ ㄅㄧˊ ㄕㄨㄟˇ、ㄎㄜˊ ㄙㄡˋ", "Sổ mũi, ho"),
                DialoguePhrase("dlg7_p2", "肚子痛", "ㄉㄨˋ ˙ㄗ ㄊㄨㄥˋ", "Đau bụng"),
                DialoguePhrase("dlg7_p3", "我對藥物過敏", "ㄨㄛˇ ㄉㄨㄟˋ ㄧㄠˋ ㄨˋ ㄍㄨㄛˋ ㄇㄧㄣˇ", "Tôi bị dị ứng thuốc"),
                DialoguePhrase("dlg7_p4", "請幫我開診斷證明", "ㄑㄧㄥˇ ㄅㄤ ㄨㄛˇ ㄎㄞ ㄓㄣˇ ㄉㄨㄢˋ ㄓㄥˋ ㄇㄧㄥˊ", "Nhờ bác sĩ cấp giấy chứng nhận khám bệnh")
            ),
            cultureTipVi = "Ở Đài Loan, khi ốm nhẹ chỉ cần tới phòng khám (診所) gần nhà, mang theo thẻ bảo hiểm y tế (健保卡) để 掛號 (đăng ký khám), phí khám chỉ khoảng 150–200 Đài tệ đã bao gồm thuốc!"
        ),

        // 8. Renting & Daily Neighborhood Life
        DialogueScenario(
            id = "dlg_renting",
            number = 8,
            titleZh = "租屋與日常溝通",
            titleVi = "Thuê nhà & đời sống hằng ngày",
            subtitleVi = "Hỏi tiền điện nước, sửa điều hòa và giờ xe rác",
            levelLabel = "Thực dụng",
            lines = listOf(
                DialogueLine(
                    id = "dlg8_l1", speakerZh = "你", speakerVi = "Bạn", isUserSide = true,
                    textZh = "房東你好，請問房租有包含水電費嗎？",
                    zhuyin = "ㄈㄤˊ ㄉㄨㄥ ㄋㄧˇ ㄏㄠˇ，ㄑㄧㄥˇ ㄨㄣˋ ㄈㄤˊ ㄗㄨ ㄧㄡˇ ㄅㄠ ㄏㄢˊ ㄕㄨㄟˇ ㄉㄧㄢˋ ㄈㄟˋ ˙ㄇㄚ？",
                    pinyin = "fáng dōng nǐ hǎo, qǐng wèn fáng zū yǒu bāo hán shuǐ diàn fèi ma?",
                    meaningVi = "Chào chủ nhà, xin hỏi tiền thuê phòng có bao gồm điện nước chưa ạ?"
                ),
                DialogueLine(
                    id = "dlg8_l2", speakerZh = "房東", speakerVi = "Chủ nhà", isUserSide = false,
                    textZh = "水費免費，電費按照台電帳單計算。",
                    zhuyin = "ㄕㄨㄟˇ ㄈㄟˋ ㄇㄧㄢˇ ㄈㄟˋ，ㄉㄧㄢˋ ㄈㄟˋ ㄢˋ ㄓㄠˋ ㄊㄞˊ ㄉㄧㄢˋ ㄓㄤˋ ㄉㄢ ㄐㄧˋ ㄙㄨㄢˋ。",
                    pinyin = "shuǐ fèi miǎn fèi, diàn fèi àn zhào tái diàn zhàng dān jì suàn.",
                    meaningVi = "Tiền nước miễn phí, tiền điện tính theo hóa đơn của công ty điện lực Đài Loan."
                ),
                DialogueLine(
                    id = "dlg8_l3", speakerZh = "你", speakerVi = "Bạn", isUserSide = true,
                    textZh = "請問垃圾車通常幾點來？需要分類嗎？",
                    zhuyin = "ㄑㄧㄥˇ ㄨㄣˋ ㄌㄜˋ ㄙㄜˋ ㄔㄜ ㄊㄨㄥ ㄔㄤˊ ㄐㄧˇ ㄉㄧㄢˇ ㄌㄞˊ？ㄒㄩ ㄧㄠˋ ㄈㄣ ㄌㄟˋ ˙ㄇㄚ？",
                    pinyin = "qǐng wèn lè sè chē tōng cháng jǐ diǎn lái? xū yào fēn lèi ma?",
                    meaningVi = "Xin hỏi xe rác thường mấy giờ tới? Có cần phân loại không ạ?"
                ),
                DialogueLine(
                    id = "dlg8_l4", speakerZh = "房東", speakerVi = "Chủ nhà", isUserSide = false,
                    textZh = "晚上八點會來，一般垃圾跟資源回收要分開。",
                    zhuyin = "ㄨㄢˇ ˙ㄕㄤ ㄅㄚ ㄉㄧㄢˇ ㄏㄨㄟˋ ㄌㄞˊ，ㄧˋ ㄅㄢ ㄌㄜˋ ㄙㄜˋ ㄍㄣ ㄗ ㄩㄢˊ ㄏㄨㄟˊ ㄕㄡ ㄧㄠˋ ㄈㄣ ㄎㄞ。",
                    pinyin = "wǎn shang bā diǎn huì lái, yì bān lè sè gēn zī yuán huí shōu yào fēn kāi.",
                    meaningVi = "8 giờ tối sẽ tới, rác thường và rác tái chế phải tách riêng ra."
                ),
                DialogueLine(
                    id = "dlg8_l5", speakerZh = "你", speakerVi = "Bạn", isUserSide = true,
                    textZh = "好的！如果冷氣壞掉，我可以聯絡您嗎？",
                    zhuyin = "ㄏㄠˇ ˙ㄉㄜ！ㄖㄨˊ ㄍㄨㄛˇ ㄌㄥˇ ㄑㄧˋ ㄏㄨㄞˋ ㄉㄧㄠˋ，ㄨㄛˇ ㄎㄜˇ ㄧˇ ㄌㄧㄢˊ ㄌㄨㄛˋ ㄋㄧㄣˊ ˙ㄇㄚ？",
                    pinyin = "hǎo de! rú guǒ lěng qì huài diào, wǒ kě yǐ lián luò nín ma?",
                    meaningVi = "Vâng! Nếu điều hòa bị hỏng thì tôi có thể liên hệ với anh/chị nhé?"
                ),
                DialogueLine(
                    id = "dlg8_l6", speakerZh = "房東", speakerVi = "Chủ nhà", isUserSide = false,
                    textZh = "當然可以，隨時傳訊息給我。",
                    zhuyin = "ㄉㄤ ㄖㄢˊ ㄎㄜˇ ㄧˇ，ㄙㄨㄟˊ ㄕˊ ㄔㄨㄢˊ ㄒㄩㄣˋ ㄒㄧˊ ㄍㄟˇ ㄨㄛˇ。",
                    pinyin = "dāng rán kě yǐ, suí shí chuán xùn xí gěi wǒ.",
                    meaningVi = "Tất nhiên rồi, cứ nhắn tin cho tôi bất cứ lúc nào."
                )
            ),
            keyPhrases = listOf(
                DialoguePhrase("dlg8_p1", "押金兩個月", "ㄧㄚ ㄐㄧㄣ ㄌㄧㄤˇ ˙ㄍㄜ ㄩㄝˋ", "Tiền cọc hai tháng"),
                DialoguePhrase("dlg8_p2", "可以申請租屋補助嗎？", "ㄎㄜˇ ㄧˇ ㄕㄣ ㄑㄧㄥˇ ㄗㄨ ㄨ ㄅㄨˇ ㄓㄨˋ ˙ㄇㄚ？", "Có thể xin trợ cấp thuê nhà không?"),
                DialoguePhrase("dlg8_p3", "熱水器好像壞了", "ㄖㄜˋ ㄕㄨㄟˇ ㄑㄧˋ ㄏㄠˇ ㄒㄧㄤˋ ㄏㄨㄞˋ ˙ㄌㄜ", "Bình nóng lạnh hình như hỏng rồi"),
                DialoguePhrase("dlg8_p4", "請問怎麼繳房租？", "ㄑㄧㄥˇ ㄨㄣˋ ㄗㄣˇ ˙ㄇㄜ ㄐㄧㄠˇ ㄈㄤˊ ㄗㄨ？", "Xin hỏi đóng tiền nhà bằng cách nào?")
            ),
            cultureTipVi = "Ở Đài Loan, xe rác (垃圾車) nổi tiếng với nhạc Beethoven \"Thư gửi Elise\" và chỉ dừng đón rác trong ít phút! Riêng tại Đài Bắc và Tân Bắc, bắt buộc phải dùng túi rác chuyên dụng mua ở siêu thị/cửa hàng tiện lợi (專用垃圾袋)."
        )
    )
}
