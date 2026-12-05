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

| STT | Chức năng (Test Case) | Các bước thực hiện | Dữ liệu kiểm thử | Kết quả thực tế |
|:---|:---|:---|:---|:---|
| **1** | **Test Giao diện & Logo** | 1. Thoát ra màn hình Home của thiết bị.<br>2. Mở ứng dụng SimpleNotes.<br>3. Mở Menu cài đặt (icon ⚙️).<br>4. Chọn "Chủ đề" -> Đổi sang "Tối". | N/A | Đúng với kết quả mong đợi |
| **2** | **Quản lý Ghi chú (Thêm)** | 1. Tại màn hình chính, nhấn nút "Tạo mới" (FAB giữa dưới).<br>2. Nhập Tiêu đề.<br>3. Nhập Nội dung.<br>4. Bấm nút "Lưu" (góc phải dưới BottomBar) hoặc "Back". | - Tiêu đề: `Họp dự án`<br>- Nội dung: `Chuẩn bị tài liệu báo cáo lúc 10h.` | Đúng với kết quả mong đợi |
| **3** | **Công cụ Todo (Checkbox)** | 1. Trong màn hình soạn thảo, bấm nút "Check" ở thanh công cụ dưới cùng.<br>2. Nhập nội dung.<br>3. Chạm trực tiếp vào ô vuông `☐` trên màn hình. | N/A | Đúng với kết quả mong đợi |
| **4** | **Lịch sử thao tác (Undo/Redo)** | 1. Đang ở ghi chú `Họp dự án`, gõ thêm văn bản mới và đợi 1 giây.<br>2. Nhấn nút "Hoàn tác" (↺).<br>3. Nhấn nút "Làm lại" (↻). | - Nội dung mới: `Gặp anh A ở phòng số 3` | Đúng với kết quả mong đợi |
| **5** | **Chèn Hình Ảnh** | 1. Trong màn hình soạn thảo, bấm nút "Camera".<br>2. Chọn "Thư viện".<br>3. Chọn 1 bức ảnh.<br>4. Bấm vào bức ảnh vừa hiện lên trên trang soạn thảo. | 1 tấm ảnh bất kỳ trong máy. | Đúng với kết quả mong đợi |
| **6** | **AI Assistant & Gợi ý** | 1. Nhập văn bản mô tả kế hoạch.<br>2. Bấm nút "AI Assistant" (icon ✨ lấp lánh).<br>3. Chờ 3-5 giây (Yêu cầu bật Backend). | Nội dung: `Chiều nay 5 giờ mình sẽ đi đá bóng ở Sân Mỹ Đình.` | Đúng với kết quả mong đợi |
| **7** | **Báo thức Thông minh** | 1. Tại bảng AI Gợi ý của bước 6, bấm nút "Tự động đặt báo thức".<br>2. Chọn ô khối "15'". | N/A | Đúng với kết quả mong đợi |
| **8** | **Báo thức thủ công & Chuông** | 1. Sửa 1 ghi chú, bấm nút "Đồng hồ" ở BottomBar.<br>2. Chọn thời gian là 1 PHÚT SAU thời gian hiện tại.<br>3. Bấm Lưu, Thoát ra màn hình chờ điện thoại và tắt màn hình. | Giờ test: `Ví dụ hiện tại 10:00 -> Set 10:01` | Đúng với kết quả mong đợi |
| **9** | **Kéo thả để Xóa (Drag to Trash)**| 1. Ở màn hình chính, bấm giữ (Long press) thẻ "Họp dự án".<br>2. Kéo thẻ đó xuống khu vực màu đỏ xuất hiện ở đáy màn hình và thả tay. | N/A | Đúng với kết quả mong đợi |
| **10**| **Quản lý Thùng Rác (Trash)** | 1. Bấm Menu cài đặt ⚙️ -> Chọn "Thùng rác".<br>2. Thấy thẻ "Họp dự án". Bấm nút "Khôi phục".<br>3. Kiểm tra lại thùng rác.<br>4. Thử tính năng xóa vĩnh viễn và "Dọn sạch thùng rác". | N/A | Đúng với kết quả mong đợi |
| **11**| **Tìm kiếm Ghi chú** | 1. Ở màn hình chính, gõ vào thanh tìm kiếm hình viên thuốc.<br>2. Gõ từ khóa tiếng Việt không dấu. | Từ khóa: `hop du an` (để tìm bài "Họp dự án") | Đúng với kết quả mong đợi |