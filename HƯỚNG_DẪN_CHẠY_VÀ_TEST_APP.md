# Hướng Dẫn Cài Đặt và Kiểm Thử Dự Án Smart Notes Android

Tài liệu này dành cho các thành viên trong nhóm để clone code mới nhất, thiết lập môi trường và kiểm thử (test) toàn bộ các chức năng của ứng dụng **Smart Notes Android (AI Notes App)**.

---

## PHẦN 1: HƯỚNG DẪN CLONE VÀ CHẠY ỨNG DỤNG

Ứng dụng của chúng ta bao gồm 2 phần độc lập: **App Android** (Giao diện + Local DB) và **Server Backend** (Xử lý AI bằng Node.js). Bạn CẦN chạy cả 2 để test full chức năng.

### Bước 1: Cài đặt và Chạy Server Backend (Bắt buộc cho tính năng AI)
1. Clone mã nguồn Backend về máy:
   ```bash
   git clone https://github.com/hoangtruong05/Smart-Notes-Backend-AI.git
   cd Smart-Notes-Backend-AI
   ```
2. Cài đặt các thư viện cần thiết:
   ```bash
   npm install
   ```
3. Cấu hình API Key:
   - Tạo một file tên là `.env` ở thư mục gốc của Backend.
   - Lấy key từ Google Gemini Studio và dán vào file `.env` với nội dung: `GEMINI_API_KEY=mã_key_của_bạn_ở_đây`
4. Khởi chạy Server:
   ```bash
   npm run dev
   ```
   *(Server sẽ chạy tại địa chỉ http://localhost:11434)*

### Bước 2: Clone và Thiết lập App Android
1. Clone mã nguồn Android về máy:
   ```bash
   git clone https://github.com/hoangtruong05/Smart-Notes-Android.git
   ```
2. Mở **Android Studio**, chọn **Open** và trỏ đến thư mục `Smart-Notes-Android` vừa tải về.
3. Đợi Android Studio tải các thư viện Gradle (Sync Project). 
4. **Cấu hình kết nối App với Backend:**
   - Mở file: `app/src/main/java/com/example/simplenotes/data/remote/ai/RetrofitClient.kt`
   - Tìm biến `BASE_URL`:
     - Nếu bạn chạy app trên **Máy ảo (Emulator) của Android Studio**: Sửa thành `http://10.0.2.2:11434/`
     - Nếu bạn cắm cáp chạy app trên **Điện thoại thật**: Bạn phải kết nối điện thoại và máy tính chung một mạng Wi-Fi. Mở CMD trên máy tính gõ `ipconfig` để lấy địa chỉ IPv4 (VD: `192.168.1.15`). Sau đó sửa thành `http://192.168.1.15:11434/`
5. Nhấn nút **Run (Tam giác màu xanh)** để cài đặt ứng dụng lên máy ảo/điện thoại.

---

## PHẦN 2: KỊCH BẢN KIỂM THỬ (TEST CASES)

Dưới đây là bảng các kịch bản kiểm thử chi tiết. Hãy thực hiện lần lượt từng Test Case để đảm bảo chức năng hoạt động đúng thiết kế.

| STT | Chức năng (Test Case) | Các bước thực hiện | Dữ liệu kiểm thử | Kết quả mong đợi |
|:---|:---|:---|:---|:---|
| **1** | **Test Giao diện & Logo** | 1. Thoát ra màn hình Home của thiết bị.<br>2. Mở ứng dụng SimpleNotes.<br>3. Mở Menu cài đặt (icon ⚙️).<br>4. Chọn "Chủ đề" -> Đổi sang "Tối". | N/A | - Logo hiển thị đúng biểu tượng AI sáng màu trên Home.<br>- Màn hình Dashboard hiện lời chào lớn "Xin chào! Ghi chú của bạn".<br>- Giao diện chuyển sang màu tối mượt mà, chữ vẫn dễ đọc. |
| **2** | **Quản lý Ghi chú (Thêm)** | 1. Tại màn hình chính, nhấn nút "Tạo mới" (FAB giữa dưới).<br>2. Nhập Tiêu đề.<br>3. Nhập Nội dung.<br>4. Bấm nút "Lưu" (hoặc "Back"). | - Tiêu đề: `Họp dự án`<br>- Nội dung: `Chuẩn bị tài liệu báo cáo lúc 10h.` | - Hiển thị Toast "Đã lưu".<br>- Quay về màn hình chính, thẻ "Họp dự án" xuất hiện đầu danh sách. |
| **3** | **Công cụ Todo (Checkbox)** | 1. Trong màn hình soạn thảo, bấm nút "Check" ở thanh công cụ dưới cùng.<br>2. Nhập nội dung.<br>3. Chạm trực tiếp vào ô vuông `☐` trên màn hình. | N/A | - Ô vuông chuyển sang trạng thái đã đánh dấu `☑`. |
| **4** | **Lịch sử thao tác (Undo)** | 1. Đang ở ghi chú `Họp dự án`, gõ thêm văn bản mới và đợi 1 giây.<br>2. Nhấn nút "Hoàn tác" (↺).<br>3. Nhấn nút "Làm lại" (↻). | Nội dung mới: `Gặp anh A ở phòng 3` | - Sau khi nhấn ↺: Dòng chữ mới biến mất.<br>- Sau khi nhấn ↻: Dòng chữ mới xuất hiện lại. |
| **5** | **Chèn Hình Ảnh** | 1. Trong màn hình soạn thảo, bấm nút "Camera".<br>2. Chọn "Thư viện".<br>3. Chọn 1 bức ảnh.<br>4. Bấm vào bức ảnh vừa hiện lên trên trang soạn thảo. | 1 tấm ảnh bất kỳ trong máy | - Ảnh hiện ra trên ghi chú.<br>- Bấm vào ảnh -> Chuyển sang chế độ toàn màn hình.<br>- Có thể xoay/lật ảnh ở chế độ xem. |
| **6** | **AI Assistant & Gợi ý** | 1. Nhập văn bản mô tả kế hoạch.<br>2. Bấm nút "AI Assistant" (icon ✨ lấp lánh).<br>3. Chờ 3-5 giây (Yêu cầu bật Backend). | Nội dung: `Chiều nay 5 giờ mình sẽ đi đá bóng ở Sân Mỹ Đình.` | - Bảng AI hiện lên.<br>- Có Tóm tắt, có Ý chính.<br>- Phát hiện được mốc thời gian "5 giờ chiều" để gợi ý báo thức.<br>- Tự động hiển thị thẻ thời tiết hiện tại của "Mỹ Đình". |
| **7** | **Báo thức AI** | 1. Tại bảng AI Gợi ý của bước 6, bấm "Tự động đặt báo thức".<br>2. Chọn ô khối "15'". | N/A | - Báo thức được thiết lập vào lúc 16:45 (trước 5h chiều 15p).<br>- Icon báo thức xuất hiện ở cuối ghi chú. |
| **8** | **Báo thức thủ công** | 1. Sửa 1 ghi chú, bấm nút "Đồng hồ" ở BottomBar.<br>2. Chọn thời gian là 1 PHÚT SAU thời gian hiện tại.<br>3. Bấm Lưu, tắt màn hình điện thoại. | `Ví dụ hiện tại 10:00 -> Set 10:01` | - Đúng 10:01, điện thoại đổ chuông, rung.<br>- Hiện thông báo (Notification) "⏰ Ghi chú đến giờ".<br>- Bấm vào thông báo -> Ứng dụng tự mở, chuông DỪNG LẠI. |
| **9** | **Kéo thả Xóa (Drag)** | 1. Ở màn hình chính, bấm giữ (Long press) thẻ "Họp dự án".<br>2. Kéo thẻ đó xuống khu vực màu đỏ ở đáy màn hình và thả tay. | N/A | - Thẻ bị kéo đi.<br>- Thẻ biến mất khỏi danh sách màn hình chính. |
| **10**| **Quản lý Thùng Rác** | 1. Bấm Menu cài đặt ⚙️ -> Chọn "Thùng rác".<br>2. Thấy thẻ "Họp dự án". Bấm nút "Khôi phục".<br>3. Kiểm tra lại thùng rác.<br>4. Thử tính năng xóa vĩnh viễn. | N/A | - Ghi chú "Họp dự án" quay lại màn hình chính.<br>- Các hộp thoại (Dialog) xác nhận xóa hiển thị bo góc tròn, nút bấm phân màu rõ ràng. |
| **11**| **Tìm kiếm Ghi chú** | 1. Ở màn hình chính, gõ vào thanh tìm kiếm hình viên thuốc.<br>2. Gõ từ khóa tiếng Việt không dấu. | Từ khóa: `hop du an` (để tìm bài "Họp dự án") | - Gõ đến đâu, danh sách lọc đến đó (Real-time).<br>- Tìm được bài "Họp dự án" dù gõ không dấu. |