# HoaNgữ Đài · 台灣正體中文學習 App (給越南學習者)

Ứng dụng Android học **Tiếng Trung Phồn thể Đài Loan (台灣正體中文)** dành riêng cho người Việt, được thiết kế từ bước nhập môn **Chú Âm (注音符號 ㄅㄆㄇㄈ)** đến **trình độ Tiểu học Lớp 6 Đài Loan (台灣國小六年級)**, tích hợp **phát âm giọng Đài Loan (`zh-TW` TTS)** và **luyện viết theo thứ tự nét chuẩn (筆順動畫與手寫練習)**.

## Tính năng chính

1. **Bảng Chú Âm Đài Loan (注音符號 Bopomofo)**
   - Đầy đủ 37 ký hiệu (21 Thanh mẫu, 3 Giới âm, 13 Vận mẫu) và 5 thanh điệu.
   - Hướng dẫn khẩu hình & mẹo so sánh phát âm trực tiếp với tiếng Việt.
   - Bảng ghép âm (拼音練習機) kèm phát âm chuẩn Đài Loan và tốc độ chậm.
2. **24 Bộ Thủ Cốt Lõi & Chữ Đơn Giản (基礎部首)**
   - Giải thích ý nghĩa bộ thủ, biến thể (`人/亻`, `水/氵`, `手/扌`, `心/忄`...), âm Hán-Việt và ví dụ minh họa.
3. **Lộ Trình Tiểu Học Đài Loan Lớp 1 – Lớp 6 (國小一至六年級)**
   - Phân chia theo 6 cấp lớp với chữ Phồn thể, Chú Âm, Pinyin, âm Hán-Việt, nghĩa tiếng Việt, từ vựng đời sống Đài Loan, câu giao tiếp thực tế và thành ngữ lớp 5–6.
4. **Phòng Luyện Bút Thuận (筆順練習室)**
   - Hoạt hình thứ tự nét vẽ từng nét một trong khung **Ô chữ Mễ (米字格)** và **Ô chữ Điền (田字格)**.
   - Bảng tập viết cảm ứng trực tiếp (hỗ trợ hoàn tác nét, xóa bảng, bật/tắt chữ mẫu mờ).
5. **Kiểm Tra Kiến Thức (隨堂測驗)**
   - 3 chế độ: Nghe phát âm chọn chữ, Ghép nghĩa chữ Hán, Từ vựng & Thành ngữ theo từng lớp.

## Yêu cầu & Cài đặt

- **Android Studio**: Ladybug trở lên (AGP 9.1, Kotlin, Jetpack Compose Material 3).
- **Min SDK**: 24 (Android 7.0) · **Target SDK**: 36.
- Mở project bằng Android Studio hoặc chạy lệnh build APK:
  ```bash
  ./gradlew :app:assembleDebug
  ```
- Để giọng đọc tiếng Trung Đài Loan (`zh-TW`) tự nhiên nhất, bật gói dữ liệu giọng nói **Chinese (Taiwan)** trong `Settings > Accessibility / Language > Text-to-speech output` trên thiết bị Android.
