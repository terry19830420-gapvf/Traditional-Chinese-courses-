package com.example.data

import com.example.model.GradeLevelInfo

object Grade1To3CurriculumData {

    val gradeLevels: List<GradeLevelInfo> = listOf(
        GradeLevelInfo(
            grade = 1,
            titleZh = "國小一年級",
            titleVi = "Lớp 1 · 10 Bài Nhập môn",
            cefrHint = "A1 Cơ bản",
            descriptionVi = "10 bài học từ dễ đến khó: số đếm 1–10, người & cơ thể, gia đình, chào hỏi, tự giới thiệu, nhật nguyệt, ngũ hành, hoa cỏ và động vật.",
            descriptionZh = "十課循序漸進：數字、身體、家人、問候、自我介紹、日月山水、植物與動物。"
        ),
        GradeLevelInfo(
            grade = 2,
            titleZh = "國小二年級",
            titleVi = "Lớp 2 · 10 Bài Đời sống",
            cefrHint = "A1+",
            descriptionVi = "10 bài học tăng dần độ khó: trường học, văn phòng phẩm, màu sắc, món ngon & trà sữa Đài Loan, rau quả, thời gian, thời tiết và giác quan.",
            descriptionZh = "十課循序漸進：校園、文具、顏色、台灣美食與手搖飲、蔬果、時間、天氣與觀察。"
        ),
        GradeLevelInfo(
            grade = 3,
            titleZh = "國小三年級",
            titleVi = "Lớp 3 · 10 Bài Cộng đồng",
            cefrHint = "A2",
            descriptionVi = "10 bài học thực tế: giao thông MRT/xe buýt, chỉ đường, vị trí không gian, nhà cửa, cửa hàng tiện lợi, giá cả, bốn mùa, trang phục, cảm xúc và địa lý Đài Loan.",
            descriptionZh = "十課循序漸進：捷運交通、方位空間、居家、便利商店購物、四季、服裝、情緒與台灣地理。"
        )
    )
}
