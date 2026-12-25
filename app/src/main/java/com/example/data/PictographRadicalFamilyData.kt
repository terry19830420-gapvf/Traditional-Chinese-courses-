package com.example.data

import com.example.model.CharacterEntry
import com.example.model.PictographMotif
import com.example.model.PictographRadicalFamily
import com.example.model.RadicalFamilyChild

/**
 * Curated set of 28 common pictographic / elementary Kangxi radicals
 * modeled after Taiwan elementary 「我會認字」 visual family trees
 * (e.g. 雨 ㄩˇ -> 雲 ㄩㄣˊ / 雷 ㄌㄟˊ / 電 ㄉㄧㄢˋ).
 *
 * Used primarily in the 214 Radicals spotlight card and linked automatically
 * at the end of Grade 1–2 lessons that introduce characters from these radicals.
 */
object PictographRadicalFamilyData {

    val families: List<PictographRadicalFamily> = listOf(
        // #9 人 (Lesson 1)
        PictographRadicalFamily(
            radical = "人",
            radicalZhuyin = "ㄖㄣˊ",
            variantHint = "亻",
            pictogram = "🧍",
            motif = PictographMotif.BADGE,
            originVi = "Hình người đứng nghiêng, dang chân — chữ có bộ 人/亻 thường liên quan đến con người, hành động.",
            children = listOf(
                RadicalFamilyChild("你", "ㄋㄧˇ", "👋", "Bạn", "你好"),
                RadicalFamilyChild("住", "ㄓㄨˋ", "🏠", "Ở / cư trú", "住在"),
                RadicalFamilyChild("休", "ㄒㄧㄡ", "😌", "Nghỉ ngơi", "休息")
            )
        ),
        // #30 口 (Lesson 2)
        PictographRadicalFamily(
            radical = "口",
            radicalZhuyin = "ㄎㄡˇ",
            variantHint = "口",
            pictogram = "👄",
            motif = PictographMotif.SPEECH,
            originVi = "Hình cái miệng đang mở — chữ có bộ 口 thường chỉ việc ăn uống, nói năng, âm thanh.",
            children = listOf(
                RadicalFamilyChild("吃", "ㄔ", "🍚", "Ăn", "吃飯"),
                RadicalFamilyChild("喝", "ㄏㄜ", "🥤", "Uống", "喝水"),
                RadicalFamilyChild("唱", "ㄔㄤˋ", "🎤", "Hát", "唱歌")
            )
        ),
        // #32 土 (Lesson 2)
        PictographRadicalFamily(
            radical = "土",
            radicalZhuyin = "ㄊㄨˇ",
            variantHint = "土",
            pictogram = "🟫",
            motif = PictographMotif.MOUNTAIN,
            originVi = "Hình mô đất nhô lên trên mặt đất — chữ có bộ 土 thường chỉ đất đai, công trình.",
            children = listOf(
                RadicalFamilyChild("地", "ㄉㄧˋ", "🌍", "Mặt đất", "地球"),
                RadicalFamilyChild("城", "ㄔㄥˊ", "🏰", "Thành phố", "城市"),
                RadicalFamilyChild("場", "ㄔㄤˇ", "🏟️", "Quảng trường / sân", "操場")
            )
        ),
        // #37 大 (Lesson 2)
        PictographRadicalFamily(
            radical = "大",
            radicalZhuyin = "ㄉㄚˋ",
            variantHint = "大",
            pictogram = "🙆",
            motif = PictographMotif.BADGE,
            originVi = "Hình người lớn dang hai tay hai chân — tượng trưng cho sự to lớn, bầu trời rộng.",
            children = listOf(
                RadicalFamilyChild("天", "ㄊㄧㄢ", "🌤️", "Bầu trời / ngày", "天氣"),
                RadicalFamilyChild("太", "ㄊㄞˋ", "🌞", "Quá / rất", "太陽"),
                RadicalFamilyChild("奇", "ㄑㄧˊ", "😲", "Kỳ lạ", "奇怪")
            )
        ),
        // #38 女 (Lesson 2)
        PictographRadicalFamily(
            radical = "女",
            radicalZhuyin = "ㄋㄩˇ",
            variantHint = "女",
            pictogram = "👩",
            motif = PictographMotif.HEART,
            originVi = "Hình người phụ nữ dịu dàng cúi chào — chữ có bộ 女 thường chỉ phụ nữ, gia đình, nét đẹp.",
            children = listOf(
                RadicalFamilyChild("媽", "ㄇㄚ", "👩", "Mẹ", "媽媽"),
                RadicalFamilyChild("姐", "ㄐㄧㄝˇ", "👧", "Chị gái", "姐姐"),
                RadicalFamilyChild("好", "ㄏㄠˇ", "👍", "Tốt / hay", "很好")
            )
        ),
        // #39 子 (Lesson 2)
        PictographRadicalFamily(
            radical = "子",
            radicalZhuyin = "ㄗˇ",
            variantHint = "子",
            pictogram = "👶",
            motif = PictographMotif.BADGE,
            originVi = "Hình em bé quấn tã giơ hai tay — chữ có bộ 子 thường liên quan đến trẻ em, học hành.",
            children = listOf(
                RadicalFamilyChild("學", "ㄒㄩㄝˊ", "🎓", "Học", "學校"),
                RadicalFamilyChild("字", "ㄗˋ", "📝", "Chữ viết", "寫字"),
                RadicalFamilyChild("孩", "ㄏㄞˊ", "🧒", "Đứa trẻ", "小孩")
            )
        ),
        // #46 山 (Lesson 3)
        PictographRadicalFamily(
            radical = "山",
            radicalZhuyin = "ㄕㄢ",
            variantHint = "山",
            pictogram = "⛰️",
            motif = PictographMotif.MOUNTAIN,
            originVi = "Hình ba đỉnh núi nhấp nhô nối liền — chữ có bộ 山 thường chỉ địa hình núi non, hòn đảo.",
            children = listOf(
                RadicalFamilyChild("峰", "ㄈㄥ", "🏔️", "Đỉnh núi", "山峰"),
                RadicalFamilyChild("島", "ㄉㄠˇ", "🏝️", "Hòn đảo", "海島"),
                RadicalFamilyChild("岸", "ㄢˋ", "🏖️", "Bờ biển / bờ sông", "海岸")
            )
        ),
        // #61 心 (Lesson 3)
        PictographRadicalFamily(
            radical = "心",
            radicalZhuyin = "ㄒㄧㄣ",
            variantHint = "忄 / ⺗",
            pictogram = "❤️",
            motif = PictographMotif.HEART,
            originVi = "Hình trái tim đang đập — chữ có bộ 心/忄 thường diễn tả cảm xúc, suy nghĩ.",
            children = listOf(
                RadicalFamilyChild("愛", "ㄞˋ", "💕", "Yêu thương", "愛心"),
                RadicalFamilyChild("快", "ㄎㄨㄞˋ", "😊", "Vui / nhanh", "快樂"),
                RadicalFamilyChild("怕", "ㄆㄚˋ", "😨", "Sợ hãi", "害怕")
            )
        ),
        // #64 手 (Lesson 3)
        PictographRadicalFamily(
            radical = "手",
            radicalZhuyin = "ㄕㄡˇ",
            variantHint = "扌",
            pictogram = "✋",
            motif = PictographMotif.BADGE,
            originVi = "Hình bàn tay xòe năm ngón — chữ có bộ 手/扌 thường chỉ động tác thực hiện bằng tay.",
            children = listOf(
                RadicalFamilyChild("打", "ㄉㄚˇ", "🥊", "Đánh / chơi bóng", "打球"),
                RadicalFamilyChild("拍", "ㄆㄞ", "👏", "Vỗ / chụp ảnh", "拍照"),
                RadicalFamilyChild("抱", "ㄅㄠˋ", "🤗", "Ôm", "擁抱")
            )
        ),
        // #72 日 (Lesson 4)
        PictographRadicalFamily(
            radical = "日",
            radicalZhuyin = "ㄖˋ",
            variantHint = "日",
            pictogram = "☀️",
            motif = PictographMotif.SUN,
            originVi = "Hình ông mặt trời tròn có vạch sáng ở giữa — chỉ mặt trời, ánh sáng và thời gian.",
            children = listOf(
                RadicalFamilyChild("早", "ㄗㄠˇ", "🌅", "Buổi sáng", "早安"),
                RadicalFamilyChild("晴", "ㄑㄧㄥˊ", "☀️", "Trời nắng quang", "晴天"),
                RadicalFamilyChild("星", "ㄒㄧㄥ", "⭐", "Ngôi sao", "星星")
            )
        ),
        // #74 月 (Lesson 4)
        PictographRadicalFamily(
            radical = "月",
            radicalZhuyin = "ㄩㄝˋ",
            variantHint = "月",
            pictogram = "🌙",
            motif = PictographMotif.MOON,
            originVi = "Hình vầng trăng khuyết trên bầu trời đêm — liên quan đến mặt trăng, tháng và kỳ hạn.",
            children = listOf(
                RadicalFamilyChild("朗", "ㄌㄤˇ", "✨", "Sáng sủa / trong trẻo", "晴朗"),
                RadicalFamilyChild("期", "ㄑㄧˊ", "📅", "Kỳ / tuần", "星期"),
                RadicalFamilyChild("望", "ㄨㄤˋ", "🔭", "Ngóng trông", "希望")
            )
        ),
        // #75 木 (Lesson 4)
        PictographRadicalFamily(
            radical = "木",
            radicalZhuyin = "ㄇㄨˋ",
            variantHint = "木",
            pictogram = "🌳",
            motif = PictographMotif.LEAF,
            originVi = "Hình thân cây có cành tỏa lên và rễ bám xuống — chỉ cây cối và đồ làm từ gỗ.",
            children = listOf(
                RadicalFamilyChild("樹", "ㄕㄨˋ", "🌲", "Cây cổ thụ", "大樹"),
                RadicalFamilyChild("橋", "ㄑㄧㄠˊ", "🌉", "Cây cầu", "大橋"),
                RadicalFamilyChild("椅", "ㄧˇ", "🪑", "Cái ghế", "椅子")
            )
        ),
        // #85 水 (Lesson 4)
        PictographRadicalFamily(
            radical = "水",
            radicalZhuyin = "ㄕㄨㄟˇ",
            variantHint = "氵 / 氺",
            pictogram = "💧",
            motif = PictographMotif.WAVE,
            originVi = "Hình dòng nước chảy uốn lượn với bọt nước — chữ có bộ 氵 thường chỉ sông, biển, chất lỏng.",
            children = listOf(
                RadicalFamilyChild("海", "ㄏㄞˇ", "🌊", "Biển", "大海"),
                RadicalFamilyChild("河", "ㄏㄜˊ", "🏞️", "Con sông", "小河"),
                RadicalFamilyChild("洗", "ㄒㄧˇ", "🧼", "Rửa / giặt", "洗手")
            )
        ),
        // #86 火 (Lesson 4)
        PictographRadicalFamily(
            radical = "火",
            radicalZhuyin = "ㄏㄨㄛˇ",
            variantHint = "灬",
            pictogram = "🔥",
            motif = PictographMotif.FLAME,
            originVi = "Hình ngọn lửa bùng cháy kèm tia lửa — chữ có bộ 火/灬 thường chỉ lửa, ánh sáng, nấu nướng.",
            children = listOf(
                RadicalFamilyChild("燈", "ㄉㄥ", "💡", "Đèn điện", "開燈"),
                RadicalFamilyChild("炒", "ㄔㄠˇ", "🍳", "Xào", "炒飯"),
                RadicalFamilyChild("煙", "ㄧㄢ", "💨", "Khói", "煙火")
            )
        ),
        // #102 田 (Lesson 5)
        PictographRadicalFamily(
            radical = "田",
            radicalZhuyin = "ㄊㄧㄢˊ",
            variantHint = "田",
            pictogram = "🌾",
            motif = PictographMotif.BADGE,
            originVi = "Hình thửa ruộng vuông chia bốn ô đều nhau — gợi nhớ đồng ruộng, ranh giới, vẽ ô.",
            children = listOf(
                RadicalFamilyChild("男", "ㄋㄢˊ", "👨", "Nam giới", "男生"),
                RadicalFamilyChild("畫", "ㄏㄨㄚˋ", "🎨", "Vẽ tranh", "畫畫"),
                RadicalFamilyChild("界", "ㄐㄧㄝˋ", "🌐", "Ranh giới / thế giới", "世界")
            )
        ),
        // #109 目 (Lesson 5)
        PictographRadicalFamily(
            radical = "目",
            radicalZhuyin = "ㄇㄨˋ",
            variantHint = "目",
            pictogram = "👁️",
            motif = PictographMotif.BADGE,
            originVi = "Hình con mắt xoay dọc có con ngươi bên trong — chữ có bộ 目 thường chỉ mắt, việc nhìn.",
            children = listOf(
                RadicalFamilyChild("眼", "ㄧㄢˇ", "👁️", "Mắt", "眼睛"),
                RadicalFamilyChild("看", "ㄎㄢˋ", "👀", "Nhìn / xem", "看書"),
                RadicalFamilyChild("睡", "ㄕㄨㄟˋ", "😴", "Ngủ", "睡覺")
            )
        ),
        // #112 石 (Lesson 6)
        PictographRadicalFamily(
            radical = "石",
            radicalZhuyin = "ㄕˊ",
            variantHint = "石",
            pictogram = "🪨",
            motif = PictographMotif.MOUNTAIN,
            originVi = "Hình tảng đá nằm dưới vách núi — chữ có bộ 石 thường chỉ đá, gốm sứ, khoáng sản.",
            children = listOf(
                RadicalFamilyChild("碗", "ㄨㄢˇ", "🥣", "Cái bát / chén", "飯碗"),
                RadicalFamilyChild("磁", "ㄘˊ", "🧲", "Từ tính / nam châm", "磁鐵"),
                RadicalFamilyChild("礦", "ㄎㄨㄤˋ", "💎", "Khoáng sản", "礦泉")
            )
        ),
        // #118 竹 (Lesson 6)
        PictographRadicalFamily(
            radical = "竹",
            radicalZhuyin = "ㄓㄨˊ",
            variantHint = "⺮",
            pictogram = "🎋",
            motif = PictographMotif.LEAF,
            originVi = "Hình hai nhánh lá tre rủ xuống — chữ có bộ ⺮ thường chỉ đồ dùng làm từ tre, trúc.",
            children = listOf(
                RadicalFamilyChild("筆", "ㄅㄧˇ", "✏️", "Cây bút", "鉛筆"),
                RadicalFamilyChild("笑", "ㄒㄧㄠˋ", "😄", "Cười", "微笑"),
                RadicalFamilyChild("籃", "ㄌㄢˊ", "🧺", "Cái giỏ / rổ", "籃球")
            )
        ),
        // #128 耳 (Lesson 6)
        PictographRadicalFamily(
            radical = "耳",
            radicalZhuyin = "ㄦˇ",
            variantHint = "耳",
            pictogram = "👂",
            motif = PictographMotif.SPEECH,
            originVi = "Hình vành tai người — chữ có bộ 耳 thường liên quan đến việc nghe, thính giác, trò chuyện.",
            children = listOf(
                RadicalFamilyChild("聽", "ㄊㄧㄥ", "🎧", "Nghe", "聽見"),
                RadicalFamilyChild("聰", "ㄘㄨㄥ", "🧠", "Thông minh", "聰明"),
                RadicalFamilyChild("聊", "ㄌㄧㄠˊ", "💬", "Trò chuyện", "聊天")
            )
        ),
        // #140 艸 (Lesson 7)
        PictographRadicalFamily(
            radical = "艸",
            radicalZhuyin = "ㄘㄠˇ",
            variantHint = "艹",
            pictogram = "🌿",
            motif = PictographMotif.LEAF,
            originVi = "Hình hai mầm cỏ mọc lên khỏi đất — chữ có bộ 艹 thường chỉ hoa cỏ, rau quả, trà.",
            children = listOf(
                RadicalFamilyChild("花", "ㄏㄨㄚ", "🌸", "Bông hoa", "開花"),
                RadicalFamilyChild("草", "ㄘㄠˇ", "🌱", "Cỏ", "草地"),
                RadicalFamilyChild("茶", "ㄔㄚˊ", "🍵", "Trà", "喝茶")
            )
        ),
        // #149 言 (Lesson 7)
        PictographRadicalFamily(
            radical = "言",
            radicalZhuyin = "ㄧㄢˊ",
            variantHint = "訁",
            pictogram = "💬",
            motif = PictographMotif.SPEECH,
            originVi = "Hình lời nói phát ra từ cái miệng — chữ có bộ 言/訁 thường chỉ ngôn ngữ, đọc, nói.",
            children = listOf(
                RadicalFamilyChild("說", "ㄕㄨㄛ", "🗣️", "Nói", "說話"),
                RadicalFamilyChild("謝", "ㄒㄧㄝˋ", "🙏", "Cảm ơn", "謝謝"),
                RadicalFamilyChild("讀", "ㄉㄨˊ", "📖", "Đọc sách", "讀書")
            )
        ),
        // #169 門 (Lesson 8)
        PictographRadicalFamily(
            radical = "門",
            radicalZhuyin = "ㄇㄣˊ",
            variantHint = "門",
            pictogram = "🚪",
            motif = PictographMotif.ARCH,
            originVi = "Hình hai cánh cổng lớn khép mở đối xứng — chỉ cửa ra vào, việc đóng mở không gian.",
            children = listOf(
                RadicalFamilyChild("開", "ㄎㄞ", "🚪", "Mở", "開門"),
                RadicalFamilyChild("閉", "ㄅㄧˋ", "🔒", "Đóng lại", "關閉"),
                RadicalFamilyChild("閃", "ㄕㄢˇ", "⚡", "Lóe sáng / né", "閃電")
            )
        ),
        // #173 雨 (Lesson 8) — exact match to the classic textbook diagram!
        PictographRadicalFamily(
            radical = "雨",
            radicalZhuyin = "ㄩˇ",
            variantHint = "雨",
            pictogram = "🌧️",
            motif = PictographMotif.RAINDROP,
            originVi = "Hình hạt mưa rơi từ tầng mây xuống — chữ có bộ 雨 thường chỉ thời tiết trên bầu trời.",
            children = listOf(
                RadicalFamilyChild("雲", "ㄩㄣˊ", "☁️", "Mây", "白雲"),
                RadicalFamilyChild("雷", "ㄌㄟˊ", "⛈️", "Sấm", "打雷"),
                RadicalFamilyChild("電", "ㄉㄧㄢˋ", "⚡", "Sét / điện", "閃電")
            )
        ),
        // #182 風 (Lesson 9)
        PictographRadicalFamily(
            radical = "風",
            radicalZhuyin = "ㄈㄥ",
            variantHint = "風",
            pictogram = "🌬️",
            motif = PictographMotif.WAVE,
            originVi = "Hình luồng gió cuộn thổi bay qua không gian — chỉ gió, bão và chuyển động trong không khí.",
            children = listOf(
                RadicalFamilyChild("颳", "ㄍㄨㄚ", "💨", "Gió thổi", "颳風"),
                RadicalFamilyChild("飄", "ㄆㄧㄠ", "🍃", "Bay phất phới", "飄落"),
                RadicalFamilyChild("颱", "ㄊㄞˊ", "🌀", "Bão (đài phong)", "颱風")
            )
        ),
        // #184 食 (Lesson 9)
        PictographRadicalFamily(
            radical = "食",
            radicalZhuyin = "ㄕˊ",
            variantHint = "飠",
            pictogram = "🍱",
            motif = PictographMotif.SUN,
            originVi = "Hình mâm cơm có nắp đậy — chữ có bộ 食/飠 thường chỉ thức ăn, bánh kẹo, cảm giác đói.",
            children = listOf(
                RadicalFamilyChild("飯", "ㄈㄢˋ", "🍚", "Cơm", "米飯"),
                RadicalFamilyChild("餅", "ㄅㄧㄥˇ", "🍪", "Bánh", "餅乾"),
                RadicalFamilyChild("餓", "ㄜˋ", "😋", "Đói bụng", "很餓")
            )
        ),
        // #187 馬 (Lesson 9)
        PictographRadicalFamily(
            radical = "馬",
            radicalZhuyin = "ㄇㄚˇ",
            variantHint = "馬",
            pictogram = "🐴",
            motif = PictographMotif.BADGE,
            originVi = "Hình con ngựa đang phi với bờm bay và bốn vó — liên quan đến ngựa, việc cưỡi và di chuyển nhanh.",
            children = listOf(
                RadicalFamilyChild("騎", "ㄑㄧˊ", "🏇", "Cưỡi / đạp xe", "騎車"),
                RadicalFamilyChild("驚", "ㄐㄧㄥ", "😲", "Kinh ngạc", "驚訝"),
                RadicalFamilyChild("駛", "ㄕˇ", "🚗", "Lái xe", "駕駛")
            )
        ),
        // #195 魚 (Lesson 10)
        PictographRadicalFamily(
            radical = "魚",
            radicalZhuyin = "ㄩˊ",
            variantHint = "魚",
            pictogram = "🐟",
            motif = PictographMotif.WAVE,
            originVi = "Hình con cá có đầu, thân vảy và đuôi — chữ có bộ 魚 thường chỉ các loài cá và độ tươi ngon.",
            children = listOf(
                RadicalFamilyChild("鯨", "ㄐㄧㄥ", "🐋", "Cá voi", "鯨魚"),
                RadicalFamilyChild("鮮", "ㄒㄧㄢ", "🍣", "Tươi ngon", "新鮮"),
                RadicalFamilyChild("鯉", "ㄌㄧˇ", "🎏", "Cá chép", "鯉魚")
            )
        ),
        // #196 鳥 (Lesson 10)
        PictographRadicalFamily(
            radical = "鳥",
            radicalZhuyin = "ㄋㄧㄠˇ",
            variantHint = "鳥",
            pictogram = "🐦",
            motif = PictographMotif.LEAF,
            originVi = "Hình chú chim có mỏ, mắt và chiếc đuôi dài — chữ có bộ 鳥 thường chỉ các loài chim, gia cầm.",
            children = listOf(
                RadicalFamilyChild("雞", "ㄐㄧ", "🐔", "Con gà", "公雞"),
                RadicalFamilyChild("鴨", "ㄧㄚ", "🦆", "Con vịt", "鴨子"),
                RadicalFamilyChild("鵝", "ㄜˊ", "🦢", "Con ngỗng", "白鵝")
            )
        )
    )

    val byRadical: Map<String, PictographRadicalFamily> = families.associateBy { it.radical }

    /**
     * Returns distinct pictographic radical families relevant to the characters
     * taught in a given Grade 1–2 lesson (capped at 3 cards for a clean layout).
     */
    fun familiesForLesson(grade: Int, characters: List<CharacterEntry>): List<PictographRadicalFamily> {
        if (grade > 2) return emptyList()
        val seen = LinkedHashSet<String>()
        val result = mutableListOf<PictographRadicalFamily>()
        for (entry in characters) {
            val fam = byRadical[entry.radical] ?: continue
            if (seen.add(fam.radical)) {
                result.add(fam)
            }
            if (result.size >= 3) break
        }
        return result
    }
}
