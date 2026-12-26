package com.example.data

import com.example.model.PictographMotif
import com.example.model.PictographRadicalFamily
import com.example.model.RadicalFamilyChild

/**
 * Part 2 (Lessons 5–10) of curated pictographic & foundational Kangxi radical family trees.
 * Combined with [PictographRadicalFamilyData.part1] for 104 total basic radicals.
 */
internal object PictographRadicalFamilyPart2Data {

    val families: List<PictographRadicalFamily> = listOf(
        // ==================== LESSON 5 (4–5 畫) ====================
        PictographRadicalFamily(
            radical = "父",
            radicalZhuyin = "ㄈㄨˋ",
            variantHint = "父",
            pictogram = "👨",
            motif = PictographMotif.BADGE,
            originVi = "Hình bàn tay cầm dụng cụ lao động — chữ có bộ 父 thường chỉ người cha, bậc trưởng bối nam.",
            children = listOf(
                RadicalFamilyChild("爸", "ㄅㄚˋ", "👨", "Bố / ba", "爸爸"),
                RadicalFamilyChild("爺", "ㄧㄝˊ", "👴", "Ông nội", "爺爺"),
                RadicalFamilyChild("爹", "ㄉㄧㄝ", "🧑", "Cha (thân mật)", "爹地")
            )
        ),
        PictographRadicalFamily(
            radical = "牛",
            radicalZhuyin = "ㄋㄧㄡˊ",
            variantHint = "牜",
            pictogram = "🐮",
            motif = PictographMotif.BADGE,
            originVi = "Hình đầu trâu bò với hai sừng cong — chữ có bộ 牛/牜 liên quan đến trâu bò, chăn nuôi, sự vật.",
            children = listOf(
                RadicalFamilyChild("物", "ㄨˋ", "📦", "Đồ vật / động vật", "動物"),
                RadicalFamilyChild("牧", "ㄇㄨˋ", "🧑‍🌾", "Chăn thả", "牧場"),
                RadicalFamilyChild("牽", "ㄑㄧㄢ", "🤝", "Dắt / kéo", "牽手")
            )
        ),
        PictographRadicalFamily(
            radical = "犬",
            radicalZhuyin = "ㄑㄩㄢˇ",
            variantHint = "犭",
            pictogram = "🐕",
            motif = PictographMotif.BADGE,
            originVi = "Hình chú chó ngồi nghiêng vểnh tai — chữ có bộ 犭 thường chỉ các loài thú bốn chân.",
            children = listOf(
                RadicalFamilyChild("狗", "ㄍㄡˇ", "🐶", "Con chó", "小狗"),
                RadicalFamilyChild("猴", "ㄏㄡˊ", "🐒", "Con khỉ", "猴子"),
                RadicalFamilyChild("狼", "ㄌㄤˊ", "🐺", "Con sói", "野狼")
            )
        ),
        PictographRadicalFamily(
            radical = "玉",
            radicalZhuyin = "ㄩˋ",
            variantHint = "王 / ⺩",
            pictogram = "💎",
            motif = PictographMotif.SUN,
            originVi = "Hình ba miếng ngọc xâu chuỗi (viết bên trái là 王) — chỉ ngọc quý, quả cầu, đồ trang sức.",
            children = listOf(
                RadicalFamilyChild("球", "ㄑㄧㄡˊ", "⚽", "Quả bóng", "打球"),
                RadicalFamilyChild("玩", "ㄨㄢˊ", "🎮", "Chơi", "玩耍"),
                RadicalFamilyChild("現", "ㄒㄧㄢˋ", "⏰", "Hiện tại", "現在")
            )
        ),
        PictographRadicalFamily(
            radical = "甘",
            radicalZhuyin = "ㄍㄢ",
            variantHint = "甘",
            pictogram = "🍯",
            motif = PictographMotif.SUN,
            originVi = "Hình cái miệng đang ngậm miếng mật ngọt — chữ có bộ 甘 gợi vị ngọt ngào, dễ chịu.",
            children = listOf(
                RadicalFamilyChild("甜", "ㄊㄧㄢˊ", "🍰", "Ngọt ngào", "很甜"),
                RadicalFamilyChild("甚", "ㄕㄣˋ", "📈", "Thậm chí / rất", "甚至"),
                RadicalFamilyChild("甘", "ㄍㄢ", "🍬", "Vị ngọt", "甘甜")
            )
        ),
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
        PictographRadicalFamily(
            radical = "疒",
            radicalZhuyin = "ㄋㄧˋ",
            variantHint = "疒",
            pictogram = "🤒",
            motif = PictographMotif.ARCH,
            originVi = "Hình người bệnh nằm trên giường dựa tường — hầu hết chữ có bộ 疒 đều chỉ bệnh tật, đau nhức.",
            children = listOf(
                RadicalFamilyChild("病", "ㄅㄧㄥˋ", "🤒", "Bị bệnh", "生病"),
                RadicalFamilyChild("痛", "ㄊㄨㄥˋ", "🤕", "Đau đớn", "頭痛"),
                RadicalFamilyChild("瘦", "ㄕㄡˋ", "🏃", "Gầy", "很瘦")
            )
        ),
        PictographRadicalFamily(
            radical = "白",
            radicalZhuyin = "ㄅㄞˊ",
            variantHint = "白",
            pictogram = "🤍",
            motif = PictographMotif.SUN,
            originVi = "Hình ánh sáng rạng đông trắng sáng — chỉ màu trắng, sự rõ ràng, con số trăm.",
            children = listOf(
                RadicalFamilyChild("百", "ㄅㄞˇ", "💯", "Một trăm", "一百"),
                RadicalFamilyChild("皇", "ㄏㄨㄤˊ", "👑", "Hoàng đế", "皇帝"),
                RadicalFamilyChild("的", "˙ㄉㄜ", "🏷️", "Của (trợ từ)", "我的")
            )
        ),
        PictographRadicalFamily(
            radical = "皿",
            radicalZhuyin = "ㄇㄧㄣˇ",
            variantHint = "皿",
            pictogram = "🥣",
            motif = PictographMotif.BADGE,
            originVi = "Hình chiếc đĩa hoặc bát có chân đế — chữ có bộ 皿 ở dưới thường chỉ đồ đựng thức ăn.",
            children = listOf(
                RadicalFamilyChild("盤", "ㄆㄢˊ", "🍽️", "Cái đĩa", "盤子"),
                RadicalFamilyChild("盒", "ㄏㄜˊ", "📦", "Cái hộp", "盒子"),
                RadicalFamilyChild("盆", "ㄆㄣˊ", "🪴", "Cái chậu", "花盆")
            )
        ),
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

        // ==================== LESSON 6 (5–6 畫) ====================
        PictographRadicalFamily(
            radical = "矢",
            radicalZhuyin = "ㄕˇ",
            variantHint = "矢",
            pictogram = "🏹",
            motif = PictographMotif.BADGE,
            originVi = "Hình mũi tên có đầu nhọn và đuôi lông — gợi ý sự nhanh gọn, đo ngắn dài, biết rõ.",
            children = listOf(
                RadicalFamilyChild("知", "ㄓ", "💡", "Biết", "知道"),
                RadicalFamilyChild("短", "ㄉㄨㄢˇ", "📏", "Ngắn", "很短"),
                RadicalFamilyChild("矮", "ㄞˇ", "🧍", "Thấp / lùn", "矮小")
            )
        ),
        PictographRadicalFamily(
            radical = "石",
            radicalZhuyin = "ㄕˊ",
            variantHint = "石",
            pictogram = "🪨",
            motif = PictographMotif.MOUNTAIN,
            originVi = "Hình tảng đá nằm dưới vách núi — chữ có bộ 石 thường chỉ đá, gốm sứ, khoáng sản.",
            children = listOf(
                RadicalFamilyChild("碗", "ㄨㄢˇ", "🥣", "Cái bát / chén", "飯碗"),
                RadicalFamilyChild("磁", "ㄘˊ", "🧲", "Nam châm / sứ", "磁鐵"),
                RadicalFamilyChild("礦", "ㄎㄨㄤˋ", "💎", "Khoáng sản", "礦泉")
            )
        ),
        PictographRadicalFamily(
            radical = "示",
            radicalZhuyin = "ㄕˋ",
            variantHint = "礻",
            pictogram = "🙏",
            motif = PictographMotif.ARCH,
            originVi = "Hình bàn thờ tế lễ cổ xưa — chữ có bộ 礻 thường liên quan đến thần linh, lễ nghi, chúc phúc.",
            children = listOf(
                RadicalFamilyChild("神", "ㄕㄣˊ", "✨", "Thần linh", "精神"),
                RadicalFamilyChild("祝", "ㄓㄨˋ", "🎉", "Chúc mừng", "慶祝"),
                RadicalFamilyChild("禮", "ㄌㄧˇ", "🎁", "Lễ nghĩa / quà", "禮物")
            )
        ),
        PictographRadicalFamily(
            radical = "禾",
            radicalZhuyin = "ㄏㄜˊ",
            variantHint = "禾",
            pictogram = "🌾",
            motif = PictographMotif.LEAF,
            originVi = "Hình bông lúa trĩu hạt cúi đầu — chữ có bộ 禾 thường chỉ lúa gạo, mùa vụ, nông nghiệp.",
            children = listOf(
                RadicalFamilyChild("秋", "ㄑㄧㄡ", "🍂", "Mùa thu", "秋天"),
                RadicalFamilyChild("種", "ㄓㄨㄥˇ", "🌱", "Hạt giống / trồng", "種子"),
                RadicalFamilyChild("稻", "ㄉㄠˋ", "🌾", "Cây lúa", "稻米")
            )
        ),
        PictographRadicalFamily(
            radical = "穴",
            radicalZhuyin = "ㄒㄩㄝˋ",
            variantHint = "穴",
            pictogram = "🕳️",
            motif = PictographMotif.ARCH,
            originVi = "Hình hang động khoét vào vách đất — chữ có bộ 穴 thường gợi lỗ trống, cửa sổ, xuyên qua.",
            children = listOf(
                RadicalFamilyChild("空", "ㄎㄨㄥ", "🌌", "Bầu trời / trống", "空氣"),
                RadicalFamilyChild("窗", "ㄔㄨㄤ", "🪟", "Cửa sổ", "窗戶"),
                RadicalFamilyChild("穿", "ㄔㄨㄢ", "👕", "Mặc / xuyên qua", "穿衣")
            )
        ),
        PictographRadicalFamily(
            radical = "立",
            radicalZhuyin = "ㄌㄧˋ",
            variantHint = "立",
            pictogram = "🧍",
            motif = PictographMotif.BADGE,
            originVi = "Hình người đứng vững trên mặt đất — chữ có bộ 立 thường chỉ việc đứng, sự ngay ngắn, trẻ nhỏ.",
            children = listOf(
                RadicalFamilyChild("站", "ㄓㄢˋ", "🚉", "Đứng / nhà ga", "車站"),
                RadicalFamilyChild("童", "ㄊㄨㄥˊ", "🧒", "Trẻ em", "兒童"),
                RadicalFamilyChild("端", "ㄉㄨㄢ", "🍜", "Bưng / đầu mút", "端午")
            )
        ),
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
        PictographRadicalFamily(
            radical = "米",
            radicalZhuyin = "ㄇㄧˇ",
            variantHint = "米",
            pictogram = "🌾",
            motif = PictographMotif.SUN,
            originVi = "Hình những hạt gạo trắng rời trên bông — chữ có bộ 米 thường chỉ ngũ cốc, bột, bánh kẹo.",
            children = listOf(
                RadicalFamilyChild("粉", "ㄈㄣˇ", "🍜", "Bột / màu hồng", "米粉"),
                RadicalFamilyChild("糖", "ㄊㄤˊ", "🍬", "Đường / kẹo", "糖果"),
                RadicalFamilyChild("糕", "ㄍㄠ", "🎂", "Bánh ngọt", "蛋糕")
            )
        ),
        PictographRadicalFamily(
            radical = "糸",
            radicalZhuyin = "ㄇㄧˋ",
            variantHint = "糹",
            pictogram = "🧵",
            motif = PictographMotif.WAVE,
            originVi = "Hình cuộn sợi tơ mảnh xoắn lại — chữ có bộ 糹 thường chỉ vải vóc, sợi dây, màu sắc nhuộm.",
            children = listOf(
                RadicalFamilyChild("紅", "ㄏㄨㄥˊ", "🔴", "Màu đỏ", "紅色"),
                RadicalFamilyChild("紙", "ㄓˇ", "📄", "Tờ giấy", "白紙"),
                RadicalFamilyChild("線", "ㄒㄧㄢˋ", "🧵", "Sợi dây / đường", "直線")
            )
        ),
        PictographRadicalFamily(
            radical = "羊",
            radicalZhuyin = "ㄧㄤˊ",
            variantHint = "⺶",
            pictogram = "🐑",
            motif = PictographMotif.BADGE,
            originVi = "Hình đầu chú cừu với cặp sừng cong — người xưa xem cừu là điều tốt đẹp (美 = cừu to).",
            children = listOf(
                RadicalFamilyChild("美", "ㄇㄟˇ", "🌺", "Đẹp", "美麗"),
                RadicalFamilyChild("群", "ㄑㄩㄣˊ", "👥", "Đàn / nhóm", "一群"),
                RadicalFamilyChild("義", "ㄧˋ", "⚖️", "Chính nghĩa", "意義")
            )
        ),
        PictographRadicalFamily(
            radical = "羽",
            radicalZhuyin = "ㄩˇ",
            variantHint = "羽",
            pictogram = "🪶",
            motif = PictographMotif.LEAF,
            originVi = "Hình đôi cánh chim có lông vũ — chữ có bộ 羽 gợi hành động bay, vỗ cánh, luyện tập.",
            children = listOf(
                RadicalFamilyChild("習", "ㄒㄧˊ", "📚", "Luyện tập / học", "練習"),
                RadicalFamilyChild("翅", "ㄔˋ", "🪽", "Cái cánh", "翅膀"),
                RadicalFamilyChild("翻", "ㄈㄢ", "🔄", "Lật / dịch", "翻譯")
            )
        ),
        PictographRadicalFamily(
            radical = "老",
            radicalZhuyin = "ㄌㄠˇ",
            variantHint = "耂",
            pictogram = "👴",
            motif = PictographMotif.BADGE,
            originVi = "Hình cụ già tóc dài chống gậy — chữ có bộ 老/耂 thường chỉ tuổi tác, thi cử, người.",
            children = listOf(
                RadicalFamilyChild("老", "ㄌㄠˇ", "👵", "Già / thầy cô", "老師"),
                RadicalFamilyChild("考", "ㄎㄠˇ", "📝", "Thi / kiểm tra", "考試"),
                RadicalFamilyChild("者", "ㄓㄜˇ", "🧑‍💼", "Người làm...", "作者")
            )
        ),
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
        PictographRadicalFamily(
            radical = "肉",
            radicalZhuyin = "ㄖㄡˋ",
            variantHint = "月",
            pictogram = "🥩",
            motif = PictographMotif.HEART,
            originVi = "Khi ghép bên trái biến thành 月 (nhục nguyệt) — hầu hết chữ chỉ bộ phận cơ thể đều thuộc bộ 肉!",
            children = listOf(
                RadicalFamilyChild("臉", "ㄌㄧㄢˇ", "😊", "Khuôn mặt", "洗臉"),
                RadicalFamilyChild("肚", "ㄉㄨˋ", "🫃", "Cái bụng", "肚子"),
                RadicalFamilyChild("腳", "ㄐㄧㄠˇ", "🦶", "Bàn chân", "腳踏")
            )
        ),

        // ==================== LESSON 7 (6–7 畫) ====================
        PictographRadicalFamily(
            radical = "舟",
            radicalZhuyin = "ㄓㄡ",
            variantHint = "舟",
            pictogram = "⛵",
            motif = PictographMotif.WAVE,
            originVi = "Hình chiếc thuyền gỗ nhìn từ trên xuống — chữ có bộ 舟 thường chỉ tàu thuyền, hàng hải.",
            children = listOf(
                RadicalFamilyChild("船", "ㄔㄨㄢˊ", "🚢", "Con tàu / thuyền", "坐船"),
                RadicalFamilyChild("航", "ㄏㄤˊ", "✈️", "Hàng không / đi biển", "航海"),
                RadicalFamilyChild("艦", "ㄐㄧㄢˋ", "🛳️", "Chiến hạm / tàu lớn", "軍艦")
            )
        ),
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
        PictographRadicalFamily(
            radical = "虫",
            radicalZhuyin = "ㄔㄨㄥˊ",
            variantHint = "虫",
            pictogram = "🐛",
            motif = PictographMotif.LEAF,
            originVi = "Hình con sâu / rắn uốn mình — chữ có bộ 虫 thường chỉ côn trùng, sâu bọ, bò sát.",
            children = listOf(
                RadicalFamilyChild("蜂", "ㄈㄥ", "🐝", "Con ong", "蜜蜂"),
                RadicalFamilyChild("蝶", "ㄉㄧㄝˊ", "🦋", "Con bướm", "蝴蝶"),
                RadicalFamilyChild("蜜", "ㄇㄧˋ", "🍯", "Mật ong", "蜂蜜")
            )
        ),
        PictographRadicalFamily(
            radical = "行",
            radicalZhuyin = "ㄒㄧㄥˊ",
            variantHint = "行",
            pictogram = "🛣️",
            motif = PictographMotif.ARCH,
            originVi = "Hình ngã tư đường phố — chữ có bộ 行 bọc hai bên thường chỉ đường sá, kỹ thuật, di chuyển.",
            children = listOf(
                RadicalFamilyChild("街", "ㄐㄧㄝ", "🏙️", "Con phố", "逛街"),
                RadicalFamilyChild("術", "ㄕㄨˋ", "🎭", "Nghệ thuật / kỹ thuật", "技術"),
                RadicalFamilyChild("衝", "ㄔㄨㄥ", "🏃", "Xông tới / va chạm", "衝鋒")
            )
        ),
        PictographRadicalFamily(
            radical = "衣",
            radicalZhuyin = "ㄧ",
            variantHint = "衤",
            pictogram = "👕",
            motif = PictographMotif.ARCH,
            originVi = "Hình chiếc áo cổ chéo có tay dài — chữ có bộ 衤 thường chỉ quần áo, chăn màn.",
            children = listOf(
                RadicalFamilyChild("襯", "ㄔㄣˋ", "👔", "Áo sơ mi", "襯衫"),
                RadicalFamilyChild("褲", "ㄎㄨˋ", "👖", "Cái quần", "褲子"),
                RadicalFamilyChild("裙", "ㄑㄩㄣˊ", "👗", "Cái váy", "裙子")
            )
        ),
        PictographRadicalFamily(
            radical = "見",
            radicalZhuyin = "ㄐㄧㄢˋ",
            variantHint = "見",
            pictogram = "👀",
            motif = PictographMotif.BADGE,
            originVi = "Hình con mắt lớn đặt trên đôi chân người — chữ có bộ 見 chỉ việc nhìn thấy, cảm nhận, quan sát.",
            children = listOf(
                RadicalFamilyChild("覺", "ㄐㄩㄝˊ", "💡", "Cảm thấy", "覺得"),
                RadicalFamilyChild("觀", "ㄍㄨㄢ", "🔭", "Quan sát", "參觀"),
                RadicalFamilyChild("規", "ㄍㄨㄟ", "📐", "Quy tắc", "規則")
            )
        ),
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
        PictographRadicalFamily(
            radical = "豆",
            radicalZhuyin = "ㄉㄡˋ",
            variantHint = "豆",
            pictogram = "🫘",
            motif = PictographMotif.BADGE,
            originVi = "Hình chiếc chén đựng đồ có chân cao — nay cũng dùng để chỉ hạt đậu và sự phong phú.",
            children = listOf(
                RadicalFamilyChild("豆", "ㄉㄡˋ", "🫘", "Hạt đậu", "豆漿"),
                RadicalFamilyChild("豐", "ㄈㄥ", "🌾", "Phong phú", "豐富"),
                RadicalFamilyChild("豎", "ㄕㄨˋ", "↕️", "Dựng đứng", "豎起")
            )
        ),
        PictographRadicalFamily(
            radical = "豕",
            radicalZhuyin = "ㄕˇ",
            variantHint = "豕",
            pictogram = "🐷",
            motif = PictographMotif.BADGE,
            originVi = "Hình chú lợn thân tròn bốn chân ngắn — chữ có bộ 豕 gợi loài heo, voi (cổ), sự hào phóng.",
            children = listOf(
                RadicalFamilyChild("豬", "ㄓㄨ", "🐖", "Con heo / lợn", "小豬"),
                RadicalFamilyChild("象", "ㄒㄧㄤˋ", "🐘", "Con voi / hình tượng", "大象"),
                RadicalFamilyChild("豪", "ㄏㄠˊ", "🦁", "Hào phóng / oai hùng", "自豪")
            )
        ),

        // ==================== LESSON 8 (7–8 畫) ====================
        PictographRadicalFamily(
            radical = "貝",
            radicalZhuyin = "ㄅㄟˋ",
            variantHint = "貝",
            pictogram = "🪙",
            motif = PictographMotif.SUN,
            originVi = "Thời cổ dùng vỏ sò làm tiền tệ — nên chữ có bộ 貝 thường liên quan đến tiền bạc, mua bán.",
            children = listOf(
                RadicalFamilyChild("買", "ㄇㄞˇ", "🛍️", "Mua", "買菜"),
                RadicalFamilyChild("貴", "ㄍㄨㄟˋ", "💰", "Đắt / quý giá", "很貴"),
                RadicalFamilyChild("費", "ㄈㄟˋ", "🧾", "Chi phí / tốn", "費用")
            )
        ),
        PictographRadicalFamily(
            radical = "走",
            radicalZhuyin = "ㄗㄡˇ",
            variantHint = "走",
            pictogram = "🚶",
            motif = PictographMotif.BADGE,
            originVi = "Hình người vung tay bước chân đi nhanh — chữ có bộ 走 thường chỉ việc khởi hành, vượt qua.",
            children = listOf(
                RadicalFamilyChild("起", "ㄑㄧˇ", "🌅", "Thức dậy / bắt đầu", "起床"),
                RadicalFamilyChild("超", "ㄔㄠ", "🦸", "Siêu / vượt", "超商"),
                RadicalFamilyChild("越", "ㄩㄝˋ", "🚀", "Càng / vượt qua", "越南")
            )
        ),
        PictographRadicalFamily(
            radical = "足",
            radicalZhuyin = "ㄗㄨˊ",
            variantHint = "⻊",
            pictogram = "🦶",
            motif = PictographMotif.BADGE,
            originVi = "Hình bàn chân và bắp chân người — chữ có bộ ⻊ thường chỉ các động tác bằng chân.",
            children = listOf(
                RadicalFamilyChild("跑", "ㄆㄠˇ", "🏃", "Chạy", "跑步"),
                RadicalFamilyChild("跳", "ㄊㄧㄠˋ", "🦘", "Nhảy", "跳高"),
                RadicalFamilyChild("踢", "ㄊㄧ", "⚽", "Đá", "踢球")
            )
        ),
        PictographRadicalFamily(
            radical = "身",
            radicalZhuyin = "ㄕㄣ",
            variantHint = "身",
            pictogram = "🧍",
            motif = PictographMotif.BADGE,
            originVi = "Hình thân người đứng nghiêng — chữ có bộ 身 thường chỉ tư thế và vóc dáng cơ thể.",
            children = listOf(
                RadicalFamilyChild("躺", "ㄊㄤˇ", "🛌", "Nằm xuống", "躺著"),
                RadicalFamilyChild("躲", "ㄉㄨㄛˇ", "🙈", "Trốn / né", "躲貓"),
                RadicalFamilyChild("軀", "ㄑㄩ", "💪", "Thân thể", "身軀")
            )
        ),
        PictographRadicalFamily(
            radical = "車",
            radicalZhuyin = "ㄔㄜ",
            variantHint = "車",
            pictogram = "🚗",
            motif = PictographMotif.BADGE,
            originVi = "Hình chiếc xe ngựa có hai bánh và trục — chữ có bộ 車 thường chỉ xe cộ, bánh xe, chuyển động.",
            children = listOf(
                RadicalFamilyChild("輪", "ㄌㄨㄣˊ", "🛞", "Bánh xe / lượt", "輪子"),
                RadicalFamilyChild("轉", "ㄓㄨㄢˇ", "🔄", "Rẽ / xoay", "轉彎"),
                RadicalFamilyChild("輕", "ㄑㄧㄥ", "🪶", "Nhẹ nhàng", "很輕")
            )
        ),
        PictographRadicalFamily(
            radical = "辵",
            radicalZhuyin = "ㄔㄨㄛˋ",
            variantHint = "辶",
            pictogram = "🛤️",
            motif = PictographMotif.WAVE,
            originVi = "Hình dấu chân bước đi trên đường (viết là 辶) — hầu hết chữ có bộ 辶 đều chỉ đi lại, khoảng cách.",
            children = listOf(
                RadicalFamilyChild("進", "ㄐㄧㄣˋ", "➡️", "Đi vào / tiến", "進去"),
                RadicalFamilyChild("遠", "ㄩㄢˇ", "🔭", "Xa xôi", "很遠"),
                RadicalFamilyChild("道", "ㄉㄠˋ", "🛣️", "Con đường", "道路")
            )
        ),
        PictographRadicalFamily(
            radical = "邑",
            radicalZhuyin = "ㄧˋ",
            variantHint = "阝(右)",
            pictogram = "🏘️",
            motif = PictographMotif.MOUNTAIN,
            originVi = "Viết là 阝 ở BÊN PHẢI — hình thành trì người ở, chỉ thành phố, làng quê, bưu chính.",
            children = listOf(
                RadicalFamilyChild("都", "ㄉㄨ", "🏙️", "Đô thị / thủ đô", "都市"),
                RadicalFamilyChild("鄉", "ㄒㄧㄤ", "🌾", "Quê hương", "家鄉"),
                RadicalFamilyChild("郵", "ㄧㄡˊ", "📮", "Bưu điện", "郵局")
            )
        ),
        PictographRadicalFamily(
            radical = "酉",
            radicalZhuyin = "ㄧㄡˇ",
            variantHint = "酉",
            pictogram = "🏺",
            motif = PictographMotif.SUN,
            originVi = "Hình chum vại ủ rượu lên men — chữ có bộ 酉 thường chỉ rượu, vị chua, y học cổ (cần rượu thuốc).",
            children = listOf(
                RadicalFamilyChild("酒", "ㄐㄧㄡˇ", "🍶", "Rượu", "喝酒"),
                RadicalFamilyChild("醫", "ㄧ", "🏥", "Bác sĩ / chữa bệnh", "醫院"),
                RadicalFamilyChild("酸", "ㄙㄨㄢ", "🍋", "Vị chua", "酸甜")
            )
        ),
        PictographRadicalFamily(
            radical = "金",
            radicalZhuyin = "ㄐㄧㄣ",
            variantHint = "釒",
            pictogram = "🪙",
            motif = PictographMotif.SUN,
            originVi = "Hình mỏ kim loại ẩn trong lòng đất — chữ có bộ 金/釒 chỉ vàng bạc, kim loại, tiền bạc.",
            children = listOf(
                RadicalFamilyChild("錢", "ㄑㄧㄢˊ", "💵", "Tiền", "花錢"),
                RadicalFamilyChild("銀", "ㄧㄣˊ", "🏦", "Bạc / ngân hàng", "銀行"),
                RadicalFamilyChild("錯", "ㄘㄨㄛˋ", "❌", "Sai / nhầm lẫn", "不錯")
            )
        ),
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
        PictographRadicalFamily(
            radical = "阜",
            radicalZhuyin = "ㄈㄨˋ",
            variantHint = "阝(左)",
            pictogram = "⛰️",
            motif = PictographMotif.MOUNTAIN,
            originVi = "Viết là 阝 ở BÊN TRÁI — hình gò đất bậc thang, chỉ địa hình, sườn núi, khu vực.",
            children = listOf(
                RadicalFamilyChild("院", "ㄩㄢˋ", "🏛️", "Viện / sân", "醫院"),
                RadicalFamilyChild("隊", "ㄉㄨㄟˋ", "👯", "Đội ngũ / xếp hàng", "排隊"),
                RadicalFamilyChild("陽", "ㄧㄤˊ", "☀️", "Ánh nắng / mặt trời", "太陽")
            )
        ),
        PictographRadicalFamily(
            radical = "隹",
            radicalZhuyin = "ㄓㄨㄟ",
            variantHint = "隹",
            pictogram = "🐦",
            motif = PictographMotif.LEAF,
            originVi = "Hình chú chim đuôi ngắn — chữ có bộ 隹 thường gợi đôi chim bay, sự chia lìa.",
            children = listOf(
                RadicalFamilyChild("雙", "ㄕㄨㄤ", "✌️", "Đôi / cặp", "一雙"),
                RadicalFamilyChild("離", "ㄌㄧˊ", "👋", "Rời xa / tách", "離開"),
                RadicalFamilyChild("難", "ㄋㄢˊ", "🤯", "Khó khăn", "困難")
            )
        ),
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

        // ==================== LESSON 9 (8–10 畫) ====================
        PictographRadicalFamily(
            radical = "革",
            radicalZhuyin = "ㄍㄜˊ",
            variantHint = "革",
            pictogram = "👞",
            motif = PictographMotif.BADGE,
            originVi = "Hình tấm da thú đã thuộc căng phẳng — chữ có bộ 革 thường chỉ giày dép, đồ làm bằng da.",
            children = listOf(
                RadicalFamilyChild("鞋", "ㄒㄧㄝˊ", "👟", "Giày", "鞋子"),
                RadicalFamilyChild("鞭", "ㄅㄧㄢ", "🧨", "Roi / pháo dây", "鞭炮"),
                RadicalFamilyChild("靶", "ㄅㄚˇ", "🎯", "Bia tập bắn", "箭靶")
            )
        ),
        PictographRadicalFamily(
            radical = "音",
            radicalZhuyin = "ㄧㄣ",
            variantHint = "音",
            pictogram = "🎵",
            motif = PictographMotif.SPEECH,
            originVi = "Hình lời nói có thêm nét âm vang bên trong — chỉ âm thanh, tiếng vang, vần điệu.",
            children = listOf(
                RadicalFamilyChild("音", "ㄧㄣ", "🎶", "Âm thanh / nhạc", "音樂"),
                RadicalFamilyChild("響", "ㄒㄧㄤˇ", "🔊", "Vang lên / ảnh hưởng", "影響"),
                RadicalFamilyChild("韻", "ㄩㄣˋ", "🎼", "Vần / giai điệu", "韻母")
            )
        ),
        PictographRadicalFamily(
            radical = "頁",
            radicalZhuyin = "ㄧㄝˋ",
            variantHint = "頁",
            pictogram = "🗣️",
            motif = PictographMotif.BADGE,
            originVi = "Chữ cổ chỉ cái đầu người nhìn rõ mặt — nên 頭 (đầu), 題 (đề bài) đều mang bộ 頁.",
            children = listOf(
                RadicalFamilyChild("頭", "ㄊㄡˊ", "🙂", "Cái đầu", "頭髮"),
                RadicalFamilyChild("題", "ㄊㄧˊ", "❓", "Câu hỏi / chủ đề", "問題"),
                RadicalFamilyChild("類", "ㄌㄟˋ", "🗂️", "Phân loại", "種類")
            )
        ),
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
        PictographRadicalFamily(
            radical = "骨",
            radicalZhuyin = "ㄍㄨˇ",
            variantHint = "骨",
            pictogram = "🦴",
            motif = PictographMotif.BADGE,
            originVi = "Hình khung xương gắn với phần thịt — chữ có bộ 骨 chỉ xương cốt, cấu tạo cơ thể.",
            children = listOf(
                RadicalFamilyChild("體", "ㄊㄧˇ", "💪", "Cơ thể", "身體"),
                RadicalFamilyChild("髓", "ㄙㄨㄟˇ", "🧬", "Tủy sống", "骨髓"),
                RadicalFamilyChild("骨", "ㄍㄨˇ", "🦴", "Xương", "骨頭")
            )
        ),
        PictographRadicalFamily(
            radical = "髟",
            radicalZhuyin = "ㄅㄧㄠ",
            variantHint = "髟",
            pictogram = "💇",
            motif = PictographMotif.WAVE,
            originVi = "Hình mái tóc dài buông xõa — chữ có bộ 髟 thường chỉ tóc, râu và sự tơi xốp.",
            children = listOf(
                RadicalFamilyChild("髮", "ㄈㄚˇ", "💇", "Mái tóc", "頭髮"),
                RadicalFamilyChild("鬆", "ㄙㄨㄥ", "🛋️", "Thư giãn / tơi", "輕鬆"),
                RadicalFamilyChild("鬍", "ㄏㄨˊ", "🧔", "Râu", "鬍子")
            )
        ),
        PictographRadicalFamily(
            radical = "鬼",
            radicalZhuyin = "ㄍㄨㄟˇ",
            variantHint = "鬼",
            pictogram = "👻",
            motif = PictographMotif.MOON,
            originVi = "Hình khuôn mặt đeo mặt nạ huyền bí cổ xưa — chỉ linh hồn, ma quỷ, phép thuật.",
            children = listOf(
                RadicalFamilyChild("鬼", "ㄍㄨㄟˇ", "👻", "Con ma", "鬼怪"),
                RadicalFamilyChild("魔", "ㄇㄛˊ", "🧙", "Ma thuật / quỷ", "魔術"),
                RadicalFamilyChild("魂", "ㄏㄨㄣˊ", "💫", "Linh hồn", "靈魂")
            )
        ),

        // ==================== LESSON 10 (11–18 畫) ====================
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
        ),
        PictographRadicalFamily(
            radical = "鹿",
            radicalZhuyin = "ㄌㄨˋ",
            variantHint = "鹿",
            pictogram = "🦌",
            motif = PictographMotif.LEAF,
            originVi = "Hình chú hươu với cặp sừng phân nhánh — ngày xưa xem hươu là biểu tượng đẹp đẽ, cát tường.",
            children = listOf(
                RadicalFamilyChild("鹿", "ㄌㄨˋ", "🦌", "Con hươu", "小鹿"),
                RadicalFamilyChild("麗", "ㄌㄧˋ", "🌸", "Xinh đẹp", "美麗"),
                RadicalFamilyChild("麟", "ㄌㄧㄣˊ", "🦄", "Kỳ lân", "麒麟")
            )
        ),
        PictographRadicalFamily(
            radical = "麥",
            radicalZhuyin = "ㄇㄞˋ",
            variantHint = "麥",
            pictogram = "🌾",
            motif = PictographMotif.SUN,
            originVi = "Hình cây lúa mì có rễ và bông dài — chữ có bộ 麥 thường chỉ lúa mì, mì sợi, bột mì.",
            children = listOf(
                RadicalFamilyChild("麵", "ㄇㄧㄢˋ", "🍜", "Mì sợi", "麵條"),
                RadicalFamilyChild("麥", "ㄇㄞˋ", "🌾", "Lúa mì", "小麥"),
                RadicalFamilyChild("麩", "ㄈㄨ", "🍞", "Cám lúa mì", "麵麩")
            )
        ),
        PictographRadicalFamily(
            radical = "黑",
            radicalZhuyin = "ㄏㄟ",
            variantHint = "黑",
            pictogram = "🖤",
            motif = PictographMotif.MOON,
            originVi = "Hình ống khói ám muội đen trên bếp lửa — chữ có bộ 黑 chỉ màu đen, vết mực, dấu chấm.",
            children = listOf(
                RadicalFamilyChild("黑", "ㄏㄟ", "⬛", "Màu đen", "黑色"),
                RadicalFamilyChild("點", "ㄉㄧㄢˇ", "⚫", "Chấm / giờ / gọi món", "點餐"),
                RadicalFamilyChild("墨", "ㄇㄛˋ", "🖌️", "Mực tàu", "墨水")
            )
        ),
        PictographRadicalFamily(
            radical = "齒",
            radicalZhuyin = "ㄔˇ",
            variantHint = "齒",
            pictogram = "🦷",
            motif = PictographMotif.SPEECH,
            originVi = "Hình hàm răng xếp hàng trong miệng — chữ có bộ 齒 chỉ răng và độ tuổi.",
            children = listOf(
                RadicalFamilyChild("齒", "ㄔˇ", "🦷", "Hàm răng", "牙齒"),
                RadicalFamilyChild("齡", "ㄌㄧㄥˊ", "🎂", "Độ tuổi", "年齡"),
                RadicalFamilyChild("齣", "ㄔㄨ", "🎭", "Vở (kịch / phim)", "一齣")
            )
        )
    )
}
