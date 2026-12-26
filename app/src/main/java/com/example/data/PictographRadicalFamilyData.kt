package com.example.data

import com.example.model.CharacterEntry
import com.example.model.PictographMotif
import com.example.model.PictographRadicalFamily
import com.example.model.RadicalFamilyChild

/**
 * Curated collection of 104 foundational & pictographic Kangxi radicals
 * modeled after Taiwan elementary 「我會認字」 visual family trees
 * (e.g. 雨 ㄩˇ -> 雲 ㄩㄣˊ / 雷 ㄌㄟˊ / 電 ㄉㄧㄢˋ).
 *
 * Part 1 covers Lessons 1–4 (43 radicals); Part 2 lives in
 * [PictographRadicalFamilyPart2Data] (Lessons 5–10, 61 radicals).
 */
object PictographRadicalFamilyData {

    private val part1: List<PictographRadicalFamily> = listOf(
        // ==================== LESSON 1 (1–2 畫) ====================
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
        PictographRadicalFamily(
            radical = "儿",
            radicalZhuyin = "ㄦˊ",
            variantHint = "儿",
            pictogram = "🧒",
            motif = PictographMotif.BADGE,
            originVi = "Hình đôi chân trẻ nhỏ đang bước đi — thường nằm ở phía dưới chữ, gợi con người, ánh sáng.",
            children = listOf(
                RadicalFamilyChild("光", "ㄍㄨㄤ", "💡", "Ánh sáng", "陽光"),
                RadicalFamilyChild("先", "ㄒㄧㄢ", "⏩", "Trước tiên", "先生"),
                RadicalFamilyChild("兄", "ㄒㄩㄥ", "👦", "Anh trai", "兄弟")
            )
        ),
        PictographRadicalFamily(
            radical = "入",
            radicalZhuyin = "ㄖㄨˋ",
            variantHint = "入",
            pictogram = "🚪",
            motif = PictographMotif.ARCH,
            originVi = "Hình mũi tên nhọn đi vào mái nhà — gợi ý bước vào, bên trong, trọn vẹn.",
            children = listOf(
                RadicalFamilyChild("全", "ㄑㄩㄢˊ", "🌐", "Toàn bộ", "全部"),
                RadicalFamilyChild("兩", "ㄌㄧㄤˇ", "✌️", "Hai (số lượng)", "兩個"),
                RadicalFamilyChild("內", "ㄋㄟˋ", "📥", "Bên trong", "內容")
            )
        ),
        PictographRadicalFamily(
            radical = "八",
            radicalZhuyin = "ㄅㄚ",
            variantHint = "丷",
            pictogram = "✌️",
            motif = PictographMotif.MOUNTAIN,
            originVi = "Hình hai nét xòe sang hai phía — tượng trưng sự phân chia, công bằng, cùng chung.",
            children = listOf(
                RadicalFamilyChild("公", "ㄍㄨㄥ", "🏞️", "Chung / công cộng", "公園"),
                RadicalFamilyChild("六", "ㄌㄧㄡˋ", "6️⃣", "Số sáu", "六點"),
                RadicalFamilyChild("共", "ㄍㄨㄥˋ", "🤝", "Tổng cộng / cùng", "共同")
            )
        ),
        PictographRadicalFamily(
            radical = "冫",
            radicalZhuyin = "ㄅㄧㄥ",
            variantHint = "冫",
            pictogram = "🧊",
            motif = PictographMotif.WAVE,
            originVi = "Hình hai giọt nước đông cứng thành băng (khác với 氵 3 chấm nước) — chỉ cái lạnh, băng giá.",
            children = listOf(
                RadicalFamilyChild("冷", "ㄌㄥˇ", "🥶", "Lạnh", "很冷"),
                RadicalFamilyChild("冰", "ㄅㄧㄥ", "🧊", "Nước đá / kem", "冰水"),
                RadicalFamilyChild("凍", "ㄉㄨㄥˋ", "❄️", "Đông lạnh", "冷凍")
            )
        ),
        PictographRadicalFamily(
            radical = "刀",
            radicalZhuyin = "ㄉㄠ",
            variantHint = "刂",
            pictogram = "🔪",
            motif = PictographMotif.BADGE,
            originVi = "Hình con dao sắc (bên phải viết gọn thành 刂) — chữ có bộ 刀/刂 chỉ việc cắt, chia tách.",
            children = listOf(
                RadicalFamilyChild("分", "ㄈㄣ", "➗", "Chia / phút", "幾分"),
                RadicalFamilyChild("切", "ㄑㄧㄝ", "🔪", "Cắt / thái", "切菜"),
                RadicalFamilyChild("到", "ㄉㄠˋ", "📍", "Đến nơi", "到達")
            )
        ),
        PictographRadicalFamily(
            radical = "力",
            radicalZhuyin = "ㄌㄧˋ",
            variantHint = "力",
            pictogram = "💪",
            motif = PictographMotif.FLAME,
            originVi = "Hình bắp tay hoặc chiếc cày dùng sức — chữ có bộ 力 thường chỉ sức mạnh, chuyển động, giúp đỡ.",
            children = listOf(
                RadicalFamilyChild("動", "ㄉㄨㄥˋ", "🏃", "Chuyển động", "運動"),
                RadicalFamilyChild("加", "ㄐㄧㄚ", "➕", "Thêm vào", "加油"),
                RadicalFamilyChild("助", "ㄓㄨˋ", "🤝", "Giúp đỡ", "幫助")
            )
        ),
        PictographRadicalFamily(
            radical = "勹",
            radicalZhuyin = "ㄅㄠ",
            variantHint = "勹",
            pictogram = "🎁",
            motif = PictographMotif.ARCH,
            originVi = "Hình người cúi xuống ôm gọn vật vào lòng — chữ có bộ 勹 gợi nghĩa bao bọc, gói gọn.",
            children = listOf(
                RadicalFamilyChild("包", "ㄅㄠ", "🎒", "Bao / túi / gói", "書包"),
                RadicalFamilyChild("勺", "ㄕㄠˊ", "🥄", "Cái muỗng / thìa", "湯勺"),
                RadicalFamilyChild("匆", "ㄘㄨㄥ", "💨", "Vội vàng", "匆忙")
            )
        ),

        // ==================== LESSON 2 (2–3 畫) ====================
        PictographRadicalFamily(
            radical = "十",
            radicalZhuyin = "ㄕˊ",
            variantHint = "十",
            pictogram = "➕",
            motif = PictographMotif.SUN,
            originVi = "Hình nét ngang giao nét dọc — tượng trưng đủ bốn phương, số mười, ở giữa.",
            children = listOf(
                RadicalFamilyChild("半", "ㄅㄢˋ", "🌗", "Một nửa", "一半"),
                RadicalFamilyChild("南", "ㄋㄢˊ", "🧭", "Phía nam", "台南"),
                RadicalFamilyChild("午", "ㄨˇ", "🕛", "Buổi trưa", "中午")
            )
        ),
        PictographRadicalFamily(
            radical = "又",
            radicalZhuyin = "ㄧㄡˋ",
            variantHint = "又",
            pictogram = "✋",
            motif = PictographMotif.BADGE,
            originVi = "Hình bàn tay phải duỗi ra — hai bàn tay nắm nhau thành 友 (bạn bè), đón nhận thành 受.",
            children = listOf(
                RadicalFamilyChild("友", "ㄧㄡˇ", "🤝", "Bạn bè", "朋友"),
                RadicalFamilyChild("反", "ㄈㄢˇ", "↩️", "Ngược lại", "相反"),
                RadicalFamilyChild("受", "ㄕㄡˋ", "🤲", "Tiếp nhận / chịu", "受傷")
            )
        ),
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
        PictographRadicalFamily(
            radical = "囗",
            radicalZhuyin = "ㄨㄟˊ",
            variantHint = "囗",
            pictogram = "⬜",
            motif = PictographMotif.ARCH,
            originVi = "Hình khung tường bao quanh bốn phía — chữ có bộ 囗 luôn bao bọc chữ khác ở bên trong.",
            children = listOf(
                RadicalFamilyChild("國", "ㄍㄨㄛˊ", "🗺️", "Quốc gia / nước", "國家"),
                RadicalFamilyChild("四", "ㄙˋ", "4️⃣", "Số bốn", "四季"),
                RadicalFamilyChild("園", "ㄩㄢˊ", "🌳", "Công viên / vườn", "公園")
            )
        ),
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
        PictographRadicalFamily(
            radical = "夕",
            radicalZhuyin = "ㄒㄧˊ",
            variantHint = "夕",
            pictogram = "🌆",
            motif = PictographMotif.MOON,
            originVi = "Hình vầng trăng non vừa ló lúc hoàng hôn — chữ có bộ 夕 chỉ buổi tối, ban đêm.",
            children = listOf(
                RadicalFamilyChild("夜", "ㄧㄝˋ", "🌃", "Ban đêm", "夜市"),
                RadicalFamilyChild("外", "ㄨㄞˋ", "🚪", "Bên ngoài", "外面"),
                RadicalFamilyChild("多", "ㄉㄨㄛ", "✨", "Nhiều", "很多")
            )
        ),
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
        PictographRadicalFamily(
            radical = "宀",
            radicalZhuyin = "ㄇㄧㄢˊ",
            variantHint = "宀",
            pictogram = "🏠",
            motif = PictographMotif.ARCH,
            originVi = "Hình mái nhà che chở bên trên — chữ có bộ 宀 thường gợi mái ấm, nơi ở, sự bình an.",
            children = listOf(
                RadicalFamilyChild("家", "ㄐㄧㄚ", "🏡", "Gia đình / nhà", "回家"),
                RadicalFamilyChild("安", "ㄢ", "🕊️", "Bình an", "安全"),
                RadicalFamilyChild("寫", "ㄒㄧㄝˇ", "✍️", "Viết", "寫字")
            )
        ),
        PictographRadicalFamily(
            radical = "寸",
            radicalZhuyin = "ㄘㄨㄣˋ",
            variantHint = "寸",
            pictogram = "📏",
            motif = PictographMotif.BADGE,
            originVi = "Hình bàn tay chỉ vào cổ tay (nơi đo một tấc) — gợi quy tắc, phép đo, thao tác tay.",
            children = listOf(
                RadicalFamilyChild("對", "ㄉㄨㄟˋ", "✅", "Đúng / đối với", "對啊"),
                RadicalFamilyChild("導", "ㄉㄠˇ", "🧭", "Hướng dẫn", "導遊"),
                RadicalFamilyChild("封", "ㄈㄥ", "✉️", "Phong thư / niêm", "信封")
            )
        ),
        PictographRadicalFamily(
            radical = "小",
            radicalZhuyin = "ㄒㄧㄠˇ",
            variantHint = "⺌",
            pictogram = "🔍",
            motif = PictographMotif.BADGE,
            originVi = "Hình ba hạt cát bé xíu — chữ có bộ 小/⺌ gợi nghĩa nhỏ bé, ít đi, phần đầu nhọn.",
            children = listOf(
                RadicalFamilyChild("少", "ㄕㄠˇ", "📉", "Ít", "多少"),
                RadicalFamilyChild("尖", "ㄐㄧㄢ", "📍", "Nhọn", "尖端"),
                RadicalFamilyChild("尚", "ㄕㄤˋ", "⭐", "Vẫn còn / chuộng", "時尚")
            )
        ),

        // ==================== LESSON 3 (2–4 畫) ====================
        PictographRadicalFamily(
            radical = "尸",
            radicalZhuyin = "ㄕ",
            variantHint = "尸",
            pictogram = "🏢",
            motif = PictographMotif.ARCH,
            originVi = "Hình người ngồi cúi hoặc mái hiên che bên trên — thường chỉ nhà cửa, tầng lớp, nơi ở.",
            children = listOf(
                RadicalFamilyChild("屋", "ㄨ", "🏠", "Căn nhà", "屋子"),
                RadicalFamilyChild("居", "ㄐㄩ", "🏘️", "Cư trú / ở", "鄰居"),
                RadicalFamilyChild("層", "ㄘㄥˊ", "🏢", "Tầng lầu", "三層")
            )
        ),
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
        PictographRadicalFamily(
            radical = "巛",
            radicalZhuyin = "ㄔㄨㄢ",
            variantHint = "川",
            pictogram = "🏞️",
            motif = PictographMotif.WAVE,
            originVi = "Hình ba dòng nước chảy song song — chữ có bộ 巛/川 gợi sông suối, vùng đất ven sông.",
            children = listOf(
                RadicalFamilyChild("川", "ㄔㄨㄢ", "🏞️", "Con sông", "山川"),
                RadicalFamilyChild("州", "ㄓㄡ", "🗺️", "Châu / vùng đất", "九州"),
                RadicalFamilyChild("巡", "ㄒㄩㄣˊ", "🚶", "Tuần tra", "巡邏")
            )
        ),
        PictographRadicalFamily(
            radical = "工",
            radicalZhuyin = "ㄍㄨㄥ",
            variantHint = "工",
            pictogram = "🛠️",
            motif = PictographMotif.BADGE,
            originVi = "Hình chiếc thước vuông của người thợ — gợi công việc, sự khéo léo, đo đạc.",
            children = listOf(
                RadicalFamilyChild("左", "ㄗㄨㄛˇ", "⬅️", "Bên trái", "左邊"),
                RadicalFamilyChild("巧", "ㄑㄧㄠˇ", "🎨", "Khéo léo / trùng hợp", "巧克力"),
                RadicalFamilyChild("差", "ㄔㄚ", "⚖️", "Chênh lệch / kém", "差不多")
            )
        ),
        PictographRadicalFamily(
            radical = "巾",
            radicalZhuyin = "ㄐㄧㄣ",
            variantHint = "巾",
            pictogram = "🧣",
            motif = PictographMotif.ARCH,
            originVi = "Hình chiếc khăn vải rủ xuống — chữ có bộ 巾 thường chỉ vải vóc, mũ nón, khăn lau.",
            children = listOf(
                RadicalFamilyChild("市", "ㄕˋ", "🏪", "Thành phố / chợ", "夜市"),
                RadicalFamilyChild("布", "ㄅㄨˋ", "🧵", "Tấm vải", "桌布"),
                RadicalFamilyChild("帽", "ㄇㄠˋ", "🧢", "Cái mũ / nón", "帽子")
            )
        ),
        PictographRadicalFamily(
            radical = "广",
            radicalZhuyin = "ㄧㄢˇ",
            variantHint = "广",
            pictogram = "🏪",
            motif = PictographMotif.ARCH,
            originVi = "Hình mái hiên xây dựa vách núi — chữ có bộ 广 thường chỉ cửa hàng, phòng ốc, chỗ ngồi.",
            children = listOf(
                RadicalFamilyChild("店", "ㄉㄧㄢˋ", "🏪", "Cửa hàng", "商店"),
                RadicalFamilyChild("座", "ㄗㄨㄛˋ", "💺", "Chỗ ngồi", "座位"),
                RadicalFamilyChild("床", "ㄔㄨㄤˊ", "🛏️", "Cái giường", "起床")
            )
        ),
        PictographRadicalFamily(
            radical = "弓",
            radicalZhuyin = "ㄍㄨㄥ",
            variantHint = "弓",
            pictogram = "🏹",
            motif = PictographMotif.WAVE,
            originVi = "Hình cây cung uốn cong căng dây — gợi hành động kéo căng, mạnh mẽ, mở rộng.",
            children = listOf(
                RadicalFamilyChild("張", "ㄓㄤ", "📄", "Mở / lượng từ tờ", "一張"),
                RadicalFamilyChild("引", "ㄧㄣˇ", "🧲", "Dẫn / kéo lại", "吸引"),
                RadicalFamilyChild("強", "ㄑㄧㄤˊ", "💪", "Mạnh mẽ", "很強")
            )
        ),
        PictographRadicalFamily(
            radical = "彳",
            radicalZhuyin = "ㄔˋ",
            variantHint = "彳",
            pictogram = "👣",
            motif = PictographMotif.BADGE,
            originVi = "Hình nửa con đường bước chân đi — chữ có bộ 彳 (xích) thường chỉ đi lại, phía sau, đạt được.",
            children = listOf(
                RadicalFamilyChild("很", "ㄏㄣˇ", "👍", "Rất", "很好"),
                RadicalFamilyChild("後", "ㄏㄡˋ", "⬅️", "Phía sau / sau khi", "後來"),
                RadicalFamilyChild("得", "ㄉㄜˊ", "🏆", "Đạt được", "得到")
            )
        ),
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
        PictographRadicalFamily(
            radical = "戶",
            radicalZhuyin = "ㄏㄨˋ",
            variantHint = "戶",
            pictogram = "🚪",
            motif = PictographMotif.ARCH,
            originVi = "Hình một cánh cửa đơn — hai cánh là 門 (cổng), một cánh là 戶 (cửa phòng, hộ gia đình).",
            children = listOf(
                RadicalFamilyChild("房", "ㄈㄤˊ", "🛏️", "Căn phòng", "房間"),
                RadicalFamilyChild("扇", "ㄕㄢˋ", "🪭", "Cái quạt", "電扇"),
                RadicalFamilyChild("所", "ㄙㄨㄛˇ", "📍", "Nơi chốn / cho nên", "所以")
            )
        ),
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

        // ==================== LESSON 4 (4 畫) ====================
        PictographRadicalFamily(
            radical = "攴",
            radicalZhuyin = "ㄆㄨ",
            variantHint = "攵",
            pictogram = "✍️",
            motif = PictographMotif.BADGE,
            originVi = "Hình bàn tay cầm roi nhẹ gõ (bên phải viết thành 攵) — gợi hành động sửa đổi, buông thả, thu dọn.",
            children = listOf(
                RadicalFamilyChild("收", "ㄕㄡ", "📥", "Thu nhận / cất", "收到"),
                RadicalFamilyChild("放", "ㄈㄤˋ", "🎈", "Đặt / thả / nghỉ", "放假"),
                RadicalFamilyChild("改", "ㄍㄞˇ", "✏️", "Sửa đổi", "改變")
            )
        ),
        PictographRadicalFamily(
            radical = "方",
            radicalZhuyin = "ㄈㄤ",
            variantHint = "方",
            pictogram = "🧭",
            motif = PictographMotif.BADGE,
            originVi = "Hình cột cờ chỉ phương hướng (hoặc hai thuyền song song) — gợi du lịch, gia tộc, bên cạnh.",
            children = listOf(
                RadicalFamilyChild("旅", "ㄌㄩˇ", "🧳", "Du lịch", "旅行"),
                RadicalFamilyChild("族", "ㄗㄨˊ", "👨‍👩‍👧‍👦", "Gia tộc / dân tộc", "家族"),
                RadicalFamilyChild("旁", "ㄆㄤˊ", "↔️", "Bên cạnh", "旁邊")
            )
        ),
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
        PictographRadicalFamily(
            radical = "欠",
            radicalZhuyin = "ㄑㄧㄢˋ",
            variantHint = "欠",
            pictogram = "😮",
            motif = PictographMotif.SPEECH,
            originVi = "Hình người há miệng thở ra (ngáp, reo vui, hát) — chữ có bộ 欠 thường gắn với hơi thở, niềm vui.",
            children = listOf(
                RadicalFamilyChild("歌", "ㄍㄜ", "🎵", "Bài hát", "唱歌"),
                RadicalFamilyChild("歡", "ㄏㄨㄢ", "🎉", "Vui mừng", "喜歡"),
                RadicalFamilyChild("次", "ㄘˋ", "🔁", "Lần / kế tiếp", "一次")
            )
        ),
        PictographRadicalFamily(
            radical = "止",
            radicalZhuyin = "ㄓˇ",
            variantHint = "止",
            pictogram = "👣",
            motif = PictographMotif.BADGE,
            originVi = "Hình bàn chân đang dừng lại — chữ có bộ 止 gợi bước chân, ngay thẳng, năm tháng trôi.",
            children = listOf(
                RadicalFamilyChild("正", "ㄓㄥˋ", "⚖️", "Ngay thẳng / đang", "正在"),
                RadicalFamilyChild("步", "ㄅㄨˋ", "🚶", "Bước chân", "散步"),
                RadicalFamilyChild("歲", "ㄙㄨㄟˋ", "🎂", "Tuổi", "幾歲")
            )
        ),
        PictographRadicalFamily(
            radical = "毋",
            radicalZhuyin = "ㄨˊ",
            variantHint = "母",
            pictogram = "🤱",
            motif = PictographMotif.HEART,
            originVi = "Gần gũi với hình người mẹ dịu hiền (母) — chỉ tình mẫu tử và quy luật tự nhiên hằng ngày.",
            children = listOf(
                RadicalFamilyChild("母", "ㄇㄨˇ", "🤱", "Mẹ", "母親"),
                RadicalFamilyChild("每", "ㄇㄟˇ", "📅", "Mỗi", "每天"),
                RadicalFamilyChild("毒", "ㄉㄨˊ", "☠️", "Chất độc", "病毒")
            )
        ),
        PictographRadicalFamily(
            radical = "毛",
            radicalZhuyin = "ㄇㄠˊ",
            variantHint = "毛",
            pictogram = "🪶",
            motif = PictographMotif.LEAF,
            originVi = "Hình sợi lông mềm uốn cong — chữ có bộ 毛 chỉ lông thú, chăn len, nỉ.",
            children = listOf(
                RadicalFamilyChild("毯", "ㄊㄢˇ", "🧣", "Cái chăn / thảm", "毛毯"),
                RadicalFamilyChild("毫", "ㄏㄠˊ", "📏", "Nhỏ bé (hào)", "毫無"),
                RadicalFamilyChild("氈", "ㄓㄢ", "🛖", "Tấm nỉ / dạ", "毛氈")
            )
        ),
        PictographRadicalFamily(
            radical = "气",
            radicalZhuyin = "ㄑㄧˋ",
            variantHint = "气",
            pictogram = "💨",
            motif = PictographMotif.WAVE,
            originVi = "Hình làn hơi nước và mây bay lơ lửng — hầu hết tên các chất khí khoa học đều mang bộ 气.",
            children = listOf(
                RadicalFamilyChild("氣", "ㄑㄧˋ", "🌤️", "Không khí / thời tiết", "天氣"),
                RadicalFamilyChild("氧", "ㄧㄤˇ", "🫧", "Khí ô-xy", "氧氣"),
                RadicalFamilyChild("氫", "ㄑㄧㄥ", "🎈", "Khí hi-đrô", "氫氣")
            )
        ),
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
        )
    )

    val families: List<PictographRadicalFamily> = part1 + PictographRadicalFamilyPart2Data.families

    val byRadical: Map<String, PictographRadicalFamily> = families.associateBy { it.radical }

    /**
     * Returns distinct pictographic radical families relevant to the characters
     * taught in a given Grade 1–2 lesson (up to 4 cards so every character's
     * pictographic radical in a 4-character lesson can be linked).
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
            if (result.size >= 4) break
        }
        return result
    }
}
