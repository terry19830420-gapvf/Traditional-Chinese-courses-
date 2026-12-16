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
            examples = listOf(
                RadicalExample("你", "ㄋㄧˇ", "Nhĩ", "Bạn"),
                RadicalExample("他", "ㄊㄚ", "Tha", "Anh ấy"),
                RadicalExample("作", "ㄗㄨㄛˋ", "Tác", "Làm")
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
            examples = listOf(
                RadicalExample("吃", "ㄔ", "Ngật", "Ăn"),
                RadicalExample("喝", "ㄏㄜ", "Hát", "Uống"),
                RadicalExample("叫", "ㄐㄧㄠˋ", "Khiếu", "Gọi / Kêu")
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
            examples = listOf(
                RadicalExample("打", "ㄉㄚˇ", "Đả", "Đánh / Gõ"),
                RadicalExample("找", "ㄓㄠˇ", "Trảo", "Tìm kiếm"),
                RadicalExample("拿", "ㄋㄚˊ", "Nã", "Cầm / Lấy")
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
            examples = listOf(
                RadicalExample("想", "ㄒㄧㄤˇ", "Tưởng", "Nghĩ / Muốn"),
                RadicalExample("快", "ㄎㄨㄞˋ", "Khoái", "Nhanh / Vui"),
                RadicalExample("感", "ㄍㄢˇ", "Cảm", "Cảm thấy")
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
            examples = listOf(
                RadicalExample("河", "ㄏㄜˊ", "Hà", "Sông"),
                RadicalExample("海", "ㄏㄞˇ", "Hải", "Biển"),
                RadicalExample("洗", "ㄒㄧˇ", "Tẩy", "Rửa / Giặt")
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
            examples = listOf(
                RadicalExample("熱", "ㄖㄜˋ", "Nhiệt", "Nóng"),
                RadicalExample("燈", "ㄉㄥ", "Đăng", "Đèn"),
                RadicalExample("燒", "ㄕㄠ", "Thiêu", "Đốt / Nướng")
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
            examples = listOf(
                RadicalExample("林", "ㄌㄧㄣˊ", "Lâm", "Rừng"),
                RadicalExample("樹", "ㄕㄨˋ", "Thụ", "Cây"),
                RadicalExample("桌", "ㄓㄨㄛ", "Trác", "Cái bàn")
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
            examples = listOf(
                RadicalExample("地", "ㄉㄧˋ", "Địa", "Đất"),
                RadicalExample("場", "ㄔㄤˇ", "Tràng", "Sân / Bãi"),
                RadicalExample("坐", "ㄗㄨㄛˋ", "Tọa", "Ngồi")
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
            examples = listOf(
                RadicalExample("明", "ㄇㄧㄥˊ", "Minh", "Sáng / Ngày mai"),
                RadicalExample("時", "ㄕˊ", "Thời", "Giờ / Thời gian"),
                RadicalExample("早", "ㄗㄠˇ", "Tảo", "Sớm / Buổi sáng")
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
            examples = listOf(
                RadicalExample("期", "ㄑㄧˊ", "Kỳ", "Kỳ / Tuần"),
                RadicalExample("朋", "ㄆㄥˊ", "Bằng", "Bạn bè"),
                RadicalExample("望", "ㄨㄤˋ", "Vọng", "Ngắm nhìn / Hy vọng")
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
            examples = listOf(
                RadicalExample("島", "ㄉㄠˇ", "Đảo", "Hòn đảo"),
                RadicalExample("峰", "ㄈㄥ", "Phong", "Đỉnh núi"),
                RadicalExample("岸", "ㄢˋ", "Ngạn", "Bờ biển / Bờ sông")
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
            examples = listOf(
                RadicalExample("媽", "ㄇㄚ", "Ma", "Mẹ"),
                RadicalExample("姐", "ㄐㄧㄝˇ", "Tỷ", "Chị gái"),
                RadicalExample("好", "ㄏㄠˇ", "Hảo", "Tốt / Đẹp")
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
            examples = listOf(
                RadicalExample("學", "ㄒㄩㄝˊ", "Học", "Học tập"),
                RadicalExample("字", "ㄗˋ", "Tự", "Chữ viết"),
                RadicalExample("孩", "ㄏㄞˊ", "Hài", "Trẻ con")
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
            examples = listOf(
                RadicalExample("說", "ㄕㄨㄛ", "Thuyết", "Nói"),
                RadicalExample("話", "ㄏㄨㄚˋ", "Thoại", "Lời nói"),
                RadicalExample("謝", "ㄒㄧㄝˋ", "Tạ", "Cảm ơn")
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
            examples = listOf(
                RadicalExample("錢", "ㄑㄧㄢˊ", "Tiền", "Tiền"),
                RadicalExample("銀", "ㄧㄣˊ", "Ngân", "Bạc / Ngân hàng"),
                RadicalExample("錯", "ㄘㄨㄛˋ", "Thác", "Sai")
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
            examples = listOf(
                RadicalExample("飯", "ㄈㄢˋ", "Phạn", "Cơm"),
                RadicalExample("飲", "ㄧㄣˇ", "Ẩm", "Đồ uống"),
                RadicalExample("餓", "ㄜˋ", "Ngạ", "Đói")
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
            examples = listOf(
                RadicalExample("襯", "ㄔㄣˋ", "Sấn", "Áo sơ mi"),
                RadicalExample("褲", "ㄎㄨˋ", "Khố", "Cái quần"),
                RadicalExample("被", "ㄅㄟˋ", "Bị", "Chăn / Mền")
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
            examples = listOf(
                RadicalExample("花", "ㄏㄨㄚ", "Hoa", "Hoa"),
                RadicalExample("茶", "ㄔㄚˊ", "Trà", "Trà"),
                RadicalExample("菜", "ㄘㄞˋ", "Thái", "Rau / Món ăn")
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
            examples = listOf(
                RadicalExample("進", "ㄐㄧㄣˋ", "Tiến", "Bước vào"),
                RadicalExample("遠", "ㄩㄢˇ", "Viễn", "Xa"),
                RadicalExample("道", "ㄉㄠˋ", "Đạo", "Con đường")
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
            examples = listOf(
                RadicalExample("開", "ㄎㄞ", "Khai", "Mở"),
                RadicalExample("關", "ㄍㄨㄢ", "Quan", "Đóng"),
                RadicalExample("間", "ㄐㄧㄢ", "Gian", "Khoảng / Giữa")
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
            examples = listOf(
                RadicalExample("雪", "ㄒㄩㄝˇ", "Tuyết", "Tuyết"),
                RadicalExample("雲", "ㄩㄣˊ", "Vân", "Mây"),
                RadicalExample("電", "ㄉㄧㄢˋ", "Điện", "Điện / Chớp")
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
            examples = listOf(
                RadicalExample("筆", "ㄅㄧˇ", "Bút", "Cây bút"),
                RadicalExample("笑", "ㄒㄧㄠˋ", "Tiếu", "Cười"),
                RadicalExample("第", "ㄉㄧˋ", "Đệ", "Thứ (số thứ tự)")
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
            examples = listOf(
                RadicalExample("騎", "ㄑㄧˊ", "Kỵ", "Cưỡi / Đi xe"),
                RadicalExample("驗", "ㄧㄢˋ", "Nghiệm", "Kiểm tra"),
                RadicalExample("驚", "ㄐㄧㄥ", "Kinh", "Kinh ngạc")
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
            examples = listOf(
                RadicalExample("鮮", "ㄒㄧㄢ", "Tiên", "Tươi ngon"),
                RadicalExample("鯉", "ㄌㄧˇ", "Lý", "Cá chép"),
                RadicalExample("鯨", "ㄐㄧㄥ", "Kình", "Cá voi")
            )
        )
    )
}
