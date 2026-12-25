package com.example.data

import com.example.model.RadicalEntry
import com.example.model.RadicalExample

object RadicalsCurriculumData {

    val radicals: List<RadicalEntry> = listOf(
        RadicalEntry(
            radical = "人",
            variants = "亻",
            nameZh = "人部",
            nameVi = "Bộ Nhân (Người)",
            meaningVi = "Liên quan đến con người, hành động của con người",
            strokeCount = 2,
            hanViet = "Nhân",
            hanVietHint = "cá 〔nhân〕 (個人)",
            examples = listOf(
                RadicalExample("你", "ㄋㄧˇ", "Nhĩ", "Bạn", "nǐ", "hiếm dùng tiếng Việt (chỉ \"bạn\")"),
                RadicalExample("他", "ㄊㄚ", "Tha", "Anh ấy", "tā", "〔tha〕 hương (他鄉)"),
                RadicalExample("作", "ㄗㄨㄛˋ", "Tác", "Làm", "zuò", "hợp 〔tác〕 (合作)")
            )
        ),
        RadicalEntry(
            radical = "口",
            variants = "口",
            nameZh = "口部",
            nameVi = "Bộ Khẩu (Miệng)",
            meaningVi = "Liên quan đến miệng, ăn uống, nói năng, âm thanh",
            strokeCount = 3,
            hanViet = "Khẩu",
            hanVietHint = "nhân 〔khẩu〕 (人口)",
            examples = listOf(
                RadicalExample("吃", "ㄔ", "Ngật", "Ăn", "chī", "ăn (hiếm ghép Hán-Việt)"),
                RadicalExample("喝", "ㄏㄜ", "Hát", "Uống", "hē", "uống (khẩu ngữ, ít ghép)"),
                RadicalExample("叫", "ㄐㄧㄠˋ", "Khiếu", "Gọi / Kêu", "jiào", "gọi/kêu (hiếm ghép)")
            )
        ),
        RadicalEntry(
            radical = "手",
            variants = "扌",
            nameZh = "手部",
            nameVi = "Bộ Thủ (Tay)",
            meaningVi = "Liên quan đến bàn tay, động tác cầm, nắm, đánh, viết",
            strokeCount = 4,
            hanViet = "Thủ",
            hanVietHint = "〔thủ〕 công (手工)",
            examples = listOf(
                RadicalExample("打", "ㄉㄚˇ", "Đả", "Đánh / Gõ", "dǎ", "〔đả〕 kích (打擊)"),
                RadicalExample("找", "ㄓㄠˇ", "Trảo", "Tìm kiếm", "zhǎo", "tìm (hiếm ghép Hán-Việt)"),
                RadicalExample("拿", "ㄋㄚˊ", "Nã", "Cầm / Lấy", "ná", "truy 〔nã〕 (追拿)")
            )
        ),
        RadicalEntry(
            radical = "心",
            variants = "忄 / ⺗",
            nameZh = "心部",
            nameVi = "Bộ Tâm (Tim / Tâm trí)",
            meaningVi = "Liên quan đến cảm xúc, suy nghĩ, tấm lòng",
            strokeCount = 4,
            hanViet = "Tâm",
            hanVietHint = "〔tâm〕 lý (心理)",
            examples = listOf(
                RadicalExample("想", "ㄒㄧㄤˇ", "Tưởng", "Nghĩ / Muốn", "xiǎng", "〔tưởng〕 tượng (想像)"),
                RadicalExample("快", "ㄎㄨㄞˋ", "Khoái", "Nhanh / Vui", "kuài", "〔khoái〕 lạc (快樂)"),
                RadicalExample("感", "ㄍㄢˇ", "Cảm", "Cảm thấy", "gǎn", "〔cảm〕 giác (感覺)")
            )
        ),
        RadicalEntry(
            radical = "水",
            variants = "氵 / 氺",
            nameZh = "水部",
            nameVi = "Bộ Thủy (Nước)",
            meaningVi = "Liên quan đến nước, sông biển, chất lỏng",
            strokeCount = 4,
            hanViet = "Thủy",
            hanVietHint = "〔thủy〕 sản (水產)",
            examples = listOf(
                RadicalExample("河", "ㄏㄜˊ", "Hà", "Sông", "hé", "sơn 〔hà〕 (山河)"),
                RadicalExample("海", "ㄏㄞˇ", "Hải", "Biển", "hǎi", "〔hải〕 sản (海產)"),
                RadicalExample("洗", "ㄒㄧˇ", "Tẩy", "Rửa / Giặt", "xǐ", "〔tẩy〕 rửa (清洗)")
            )
        ),
        RadicalEntry(
            radical = "火",
            variants = "灬",
            nameZh = "火部",
            nameVi = "Bộ Hỏa (Lửa)",
            meaningVi = "Liên quan đến lửa, ánh sáng, nhiệt độ, nấu nướng",
            strokeCount = 4,
            hanViet = "Hỏa",
            hanVietHint = "〔hỏa〕 hoạn (火災)",
            examples = listOf(
                RadicalExample("熱", "ㄖㄜˋ", "Nhiệt", "Nóng", "rè", "〔nhiệt〕 độ (熱度)"),
                RadicalExample("燈", "ㄉㄥ", "Đăng", "Đèn", "dēng", "hoa 〔đăng〕 (花燈)"),
                RadicalExample("燒", "ㄕㄠ", "Thiêu", "Đốt / Nướng", "shāo", "hỏa 〔thiêu〕 (火燒)")
            )
        ),
        RadicalEntry(
            radical = "木",
            variants = "木",
            nameZh = "木部",
            nameVi = "Bộ Mộc (Cây cối / Gỗ)",
            meaningVi = "Liên quan đến cây cối, đồ gỗ, thực vật",
            strokeCount = 4,
            hanViet = "Mộc",
            hanVietHint = "thảo 〔mộc〕 (草木)",
            examples = listOf(
                RadicalExample("林", "ㄌㄧㄣˊ", "Lâm", "Rừng", "lín", "sơn 〔lâm〕 (山林)"),
                RadicalExample("樹", "ㄕㄨˋ", "Thụ", "Cây", "shù", "cổ 〔thụ〕 (古樹)"),
                RadicalExample("桌", "ㄓㄨㄛ", "Trác", "Cái bàn", "zhuō", "cái bàn (hiếm ghép)")
            )
        ),
        RadicalEntry(
            radical = "土",
            variants = "土",
            nameZh = "土部",
            nameVi = "Bộ Thổ (Đất)",
            meaningVi = "Liên quan đến đất đai, địa điểm, xây dựng",
            strokeCount = 3,
            hanViet = "Thổ",
            hanVietHint = "lãnh 〔thổ〕 (領土)",
            examples = listOf(
                RadicalExample("地", "ㄉㄧˋ", "Địa", "Đất", "dì", "〔địa〕 cầu (地球)"),
                RadicalExample("場", "ㄔㄤˇ", "Tràng", "Sân / Bãi", "chǎng", "nhập 〔tràng〕 (入場)"),
                RadicalExample("坐", "ㄗㄨㄛˋ", "Tọa", "Ngồi", "zuò", "〔tọa〕 đàm (座談)")
            )
        ),
        RadicalEntry(
            radical = "日",
            variants = "日",
            nameZh = "日部",
            nameVi = "Bộ Nhật (Mặt trời / Ngày)",
            meaningVi = "Liên quan đến mặt trời, thời gian, ánh sáng",
            strokeCount = 4,
            hanViet = "Nhật",
            hanVietHint = "〔nhật〕 ký (日記)",
            examples = listOf(
                RadicalExample("明", "ㄇㄧㄥˊ", "Minh", "Sáng / Ngày mai", "míng", "văn 〔minh〕 (文明)"),
                RadicalExample("時", "ㄕˊ", "Thời", "Giờ / Thời gian", "shí", "〔thời〕 gian (時間)"),
                RadicalExample("早", "ㄗㄠˇ", "Tảo", "Sớm / Buổi sáng", "zǎo", "〔tảo〕 niên (早年)")
            )
        ),
        RadicalEntry(
            radical = "月",
            variants = "月",
            nameZh = "月部",
            nameVi = "Bộ Nguyệt (Mặt trăng / Tháng)",
            meaningVi = "Liên quan đến mặt trăng, tháng, thời gian (lưu ý: các chữ về cơ thể như 肚 thuộc bộ Nhục 肉)",
            strokeCount = 4,
            hanViet = "Nguyệt",
            hanVietHint = "〔nguyệt〕 thực (月食)",
            examples = listOf(
                RadicalExample("期", "ㄑㄧˊ", "Kỳ", "Kỳ / Tuần", "qí", "chu 〔kỳ〕 (週期)"),
                RadicalExample("朋", "ㄆㄥˊ", "Bằng", "Bạn bè", "péng", "〔bằng〕 hữu (朋友)"),
                RadicalExample("望", "ㄨㄤˋ", "Vọng", "Ngắm nhìn / Hy vọng", "wàng", "hy 〔vọng〕 (希望)")
            )
        ),
        RadicalEntry(
            radical = "山",
            variants = "山",
            nameZh = "山部",
            nameVi = "Bộ Sơn (Núi)",
            meaningVi = "Liên quan đến núi non, địa hình cao",
            strokeCount = 3,
            hanViet = "Sơn",
            hanVietHint = "〔sơn〕 hà (山河)",
            examples = listOf(
                RadicalExample("島", "ㄉㄠˇ", "Đảo", "Hòn đảo", "dǎo", "bán 〔đảo〕 (半島)"),
                RadicalExample("峰", "ㄈㄥ", "Phong", "Đỉnh núi", "fēng", "đỉnh núi (hiếm ghép Hán-Việt)"),
                RadicalExample("岸", "ㄢˋ", "Ngạn", "Bờ biển / Bờ sông", "àn", "đối 〔ngạn〕 (對岸)")
            )
        ),
        RadicalEntry(
            radical = "女",
            variants = "女",
            nameZh = "女部",
            nameVi = "Bộ Nữ (Phụ nữ)",
            meaningVi = "Liên quan đến phụ nữ, gia đình, sự dịu dàng",
            strokeCount = 3,
            hanViet = "Nữ",
            hanVietHint = "phụ 〔nữ〕 (婦女)",
            examples = listOf(
                RadicalExample("媽", "ㄇㄚ", "Ma", "Mẹ", "mā", "ít ghép Hán-Việt (nghĩa: mẹ / má)"),
                RadicalExample("姐", "ㄐㄧㄝˇ", "Tỷ", "Chị gái", "jiě", "〔tỷ〕 muội (姐妹)"),
                RadicalExample("好", "ㄏㄠˇ", "Hảo", "Tốt / Đẹp", "hǎo", "〔hảo〕 hữu (好友)")
            )
        ),
        RadicalEntry(
            radical = "子",
            variants = "子",
            nameZh = "子部",
            nameVi = "Bộ Tử (Con cái / Đứa trẻ)",
            meaningVi = "Liên quan đến trẻ em, học tập, sự sinh sôi",
            strokeCount = 3,
            hanViet = "Tử",
            hanVietHint = "điện 〔tử〕 (電子)",
            examples = listOf(
                RadicalExample("學", "ㄒㄩㄝˊ", "Học", "Học tập", "xué", "〔học〕 sinh (學生)"),
                RadicalExample("字", "ㄗˋ", "Tự", "Chữ viết", "zì", "văn 〔tự〕 (文字)"),
                RadicalExample("孩", "ㄏㄞˊ", "Hài", "Trẻ con", "hái", "nữ 〔hài〕 (女孩)")
            )
        ),
        RadicalEntry(
            radical = "言",
            variants = "訁",
            nameZh = "言部",
            nameVi = "Bộ Ngôn (Lời nói)",
            meaningVi = "Liên quan đến ngôn ngữ, nói chuyện, lời hứa",
            strokeCount = 7,
            hanViet = "Ngôn",
            hanVietHint = "〔ngôn〕 ngữ (語言)",
            examples = listOf(
                RadicalExample("說", "ㄕㄨㄛ", "Thuyết", "Nói", "shuō", "〔thuyết〕 minh (說明)"),
                RadicalExample("話", "ㄏㄨㄚˋ", "Thoại", "Lời nói", "huà", "điện 〔thoại〕 (電話)"),
                RadicalExample("謝", "ㄒㄧㄝˋ", "Tạ", "Cảm ơn", "xiè", "cảm 〔tạ〕 (感謝)")
            )
        ),
        RadicalEntry(
            radical = "金",
            variants = "釒",
            nameZh = "金部",
            nameVi = "Bộ Kim (Vàng / Kim loại)",
            meaningVi = "Liên quan đến kim loại, tiền bạc, dụng cụ bằng sắt",
            strokeCount = 8,
            hanViet = "Kim",
            hanVietHint = "hoàng 〔kim〕 (黃金)",
            examples = listOf(
                RadicalExample("錢", "ㄑㄧㄢˊ", "Tiền", "Tiền", "qián", "của cải (từ thuần Việt là \"tiền\")"),
                RadicalExample("銀", "ㄧㄣˊ", "Ngân", "Bạc / Ngân hàng", "yín", "〔ngân〕 lượng (銀兩)"),
                RadicalExample("錯", "ㄘㄨㄛˋ", "Thác", "Sai", "cuò", "〔thác〕 lạc (錯落)")
            )
        ),
        RadicalEntry(
            radical = "食",
            variants = "飠",
            nameZh = "食部",
            nameVi = "Bộ Thực (Thức ăn)",
            meaningVi = "Liên quan đến đồ ăn, bữa ăn, cảm giác đói no",
            strokeCount = 9,
            hanViet = "Thực",
            hanVietHint = "lương 〔thực〕 (糧食)",
            examples = listOf(
                RadicalExample("飯", "ㄈㄢˋ", "Phạn", "Cơm", "fàn", "cơm (hiếm ghép Hán-Việt)"),
                RadicalExample("飲", "ㄧㄣˇ", "Ẩm", "Đồ uống", "yǐn", "〔ẩm〕 thực (飲食)"),
                RadicalExample("餓", "ㄜˋ", "Ngạ", "Đói", "è", "ít ghép hiện đại (nghĩa: đói)")
            )
        ),
        RadicalEntry(
            radical = "衣",
            variants = "衤",
            nameZh = "衣部",
            nameVi = "Bộ Y (Quần áo)",
            meaningVi = "Liên quan đến trang phục, vải vóc",
            strokeCount = 6,
            hanViet = "Y",
            hanVietHint = "〔y〕 phục (衣服)",
            examples = listOf(
                RadicalExample("襯", "ㄔㄣˋ", "Sấn", "Áo sơ mi", "chèn", "ít ghép Hán-Việt (nghĩa: áo lót / sơ mi)"),
                RadicalExample("褲", "ㄎㄨˋ", "Khố", "Cái quần", "kù", "ít ghép Hán-Việt (nghĩa: cái quần)"),
                RadicalExample("被", "ㄅㄟˋ", "Bị", "Chăn / Mền", "bèi", "〔bị〕 động (被動)")
            )
        ),
        RadicalEntry(
            radical = "艸",
            variants = "艹",
            nameZh = "艸部",
            nameVi = "Bộ Thảo (Cỏ / Hoa lá)",
            meaningVi = "Liên quan đến hoa cỏ, rau quả, trà",
            strokeCount = 6,
            hanViet = "Thảo",
            hanVietHint = "bộ thủ · gốc từ 〔thảo〕 dược (草藥)",
            examples = listOf(
                RadicalExample("花", "ㄏㄨㄚ", "Hoa", "Hoa", "huā", "〔hoa〕 văn (花紋)"),
                RadicalExample("茶", "ㄔㄚˊ", "Trà", "Trà", "chá", "〔trà〕 xanh (綠茶)"),
                RadicalExample("菜", "ㄘㄞˋ", "Thái", "Rau / Món ăn", "cài", "rau (hiếm ghép Hán-Việt)")
            )
        ),
        RadicalEntry(
            radical = "辵",
            variants = "辶",
            nameZh = "辵部",
            nameVi = "Bộ Sước (Đi lại / Đường xá)",
            meaningVi = "Liên quan đến di chuyển, đi lại, khoảng cách",
            strokeCount = 7,
            hanViet = "Sước",
            hanVietHint = "bộ thủ di chuyển · không ghép từ Việt",
            examples = listOf(
                RadicalExample("進", "ㄐㄧㄣˋ", "Tiến", "Bước vào", "jìn", "〔tiến〕 bộ (進步)"),
                RadicalExample("遠", "ㄩㄢˇ", "Viễn", "Xa", "yuǎn", "〔viễn〕 cảnh (遠景)"),
                RadicalExample("道", "ㄉㄠˋ", "Đạo", "Con đường", "dào", "〔đạo〕 lý (道理)")
            )
        ),
        RadicalEntry(
            radical = "門",
            variants = "門",
            nameZh = "門部",
            nameVi = "Bộ Môn (Cổng / Cửa)",
            meaningVi = "Liên quan đến cửa, mở đóng, không gian",
            strokeCount = 8,
            hanViet = "Môn",
            hanVietHint = "chuyên 〔môn〕 (專門)",
            examples = listOf(
                RadicalExample("開", "ㄎㄞ", "Khai", "Mở", "kāi", "〔khai〕 trương (開張)"),
                RadicalExample("關", "ㄍㄨㄢ", "Quan", "Đóng", "guān", "〔quan〕 hệ (關係)"),
                RadicalExample("間", "ㄐㄧㄢ", "Gian", "Khoảng / Giữa", "jiān", "không 〔gian〕 (空間)")
            )
        ),
        RadicalEntry(
            radical = "雨",
            variants = "雨",
            nameZh = "雨部",
            nameVi = "Bộ Vũ (Mưa / Thời tiết)",
            meaningVi = "Liên quan đến mưa, tuyết, mây, hiện tượng thời tiết",
            strokeCount = 8,
            hanViet = "Vũ",
            hanVietHint = "〔vũ〕 lượng (雨量)",
            examples = listOf(
                RadicalExample("雪", "ㄒㄩㄝˇ", "Tuyết", "Tuyết", "xuě", "băng 〔tuyết〕 (冰雪)"),
                RadicalExample("雲", "ㄩㄣˊ", "Vân", "Mây", "yún", "mây (hiếm ghép hiện đại)"),
                RadicalExample("電", "ㄉㄧㄢˋ", "Điện", "Điện / Chớp", "diàn", "〔điện〕 thoại (電話)")
            )
        ),
        RadicalEntry(
            radical = "竹",
            variants = "⺮",
            nameZh = "竹部",
            nameVi = "Bộ Trúc (Tre trúc)",
            meaningVi = "Liên quan đến tre nứa, bút, sách, đồ đan lát",
            strokeCount = 6,
            hanViet = "Trúc",
            hanVietHint = "〔trúc〕 lâm (竹林)",
            examples = listOf(
                RadicalExample("筆", "ㄅㄧˇ", "Bút", "Cây bút", "bǐ", "〔bút〕 ký (筆記)"),
                RadicalExample("笑", "ㄒㄧㄠˋ", "Tiếu", "Cười", "xiào", "〔tiếu〕 lâm (笑林)"),
                RadicalExample("第", "ㄉㄧˋ", "Đệ", "Thứ (số thứ tự)", "dì", "cập 〔đệ〕 (及第)")
            )
        ),
        RadicalEntry(
            radical = "馬",
            variants = "馬",
            nameZh = "馬部",
            nameVi = "Bộ Mã (Ngựa)",
            meaningVi = "Liên quan đến ngựa, xe cộ, chạy nhảy",
            strokeCount = 10,
            hanViet = "Mã",
            hanVietHint = "〔mã〕 thượng (馬上)",
            examples = listOf(
                RadicalExample("騎", "ㄑㄧˊ", "Kỵ", "Cưỡi / Đi xe", "qí", "〔kỵ〕 sĩ (騎士)"),
                RadicalExample("驗", "ㄧㄢˋ", "Nghiệm", "Kiểm tra", "yàn", "kinh 〔nghiệm〕 (經驗)"),
                RadicalExample("驚", "ㄐㄧㄥ", "Kinh", "Kinh ngạc", "jīng", "〔kinh〕 ngạc (驚訝)")
            )
        ),
        RadicalEntry(
            radical = "魚",
            variants = "魚",
            nameZh = "魚部",
            nameVi = "Bộ Ngư (Cá)",
            meaningVi = "Liên quan đến cá và các loài thủy sinh",
            strokeCount = 11,
            hanViet = "Ngư",
            hanVietHint = "kình 〔ngư〕 (鯨魚)",
            examples = listOf(
                RadicalExample("鮮", "ㄒㄧㄢ", "Tiên", "Tươi ngon", "xiān", "tươi mới (hiếm ghép hiện đại)"),
                RadicalExample("鯉", "ㄌㄧˇ", "Lý", "Cá chép", "lǐ", "hải 〔lý〕 (海鯉)"),
                RadicalExample("鯨", "ㄐㄧㄥ", "Kình", "Cá voi", "jīng", "〔kình〕 ngư (鯨魚)")
            )
        )
    )
}
