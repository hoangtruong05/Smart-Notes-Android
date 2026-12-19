# Kịch Bản Kiểm Thử (Test Cases) Tổng Thể Ứng Dụng Smart Notes

Tài liệu này cung cấp các kịch bản kiểm thử (Test Cases) chi tiết cho **tất cả** các tính năng hiện có trong ứng dụng Smart Notes Android, **kèm theo phân công người phụ trách chính** cho từng tính năng để tiện đối chiếu với bảng phân công công việc.

---

## 1. Giao Diện (UI) & Thiết Lập Hệ Thống

| STT | Tên Kịch Bản | Người Phụ Trách | Các Bước Thực Hiện | Dữ Liệu Đầu Vào | Kết Quả Mong Đợi | Kết Quả Thực Tế |
|:---|:---|:---|:---|:---|:---|:---|
| **UI-01** | Kiểm tra Logo (App Icon) | **Vũ Anh Tuấn** | 1. Thoát ra màn hình Home của thiết bị.<br>2. Tìm biểu tượng ứng dụng SimpleNotes. | N/A | Logo hiển thị đúng biểu tượng Bộ não AI & Cuốn sổ sáng màu Neon trên nền tối. | [  ] |
| **UI-02** | Chuyển đổi Chủ đề (Theme) | **Vũ Anh Tuấn** | 1. Mở ứng dụng.<br>2. Bấm Menu (Cài đặt) ⚙️ góc phải trên.<br>3. Chọn "Chủ đề" -> "Tối".<br>4. Đổi lại thành "Sáng". | N/A | Toàn bộ giao diện đổi màu tương ứng cực kỳ mượt mà, chữ tương phản cao, dễ đọc ở cả 2 chế độ. | [  ] |
| **UI-03** | Chuyển đổi Ngôn ngữ | **Vũ Anh Tuấn** | 1. Bấm Menu (Cài đặt) ⚙️.<br>2. Chọn "Ngôn ngữ" -> "English".<br>3. Đổi lại "Tiếng Việt". | N/A | Toàn bộ các text trên giao diện thay đổi sang ngôn ngữ tương ứng ngay lập tức. | [  ] |

---

## 2. Quản Lý Ghi Chú Cơ Bản (CRUD)

| STT | Tên Kịch Bản | Người Phụ Trách | Các Bước Thực Hiện | Dữ Liệu Đầu Vào | Kết Quả Mong Đợi | Kết Quả Thực Tế |
|:---|:---|:---|:---|:---|:---|:---|
| **CRUD-01** | Thêm mới ghi chú | **Nguyễn Văn Tiệp** | 1. Ở màn hình chính, nhấn nút "Tạo mới" (Nút tròn Gradient ở giữa).<br>2. Nhập Tiêu đề và Nội dung.<br>3. Nhấn nút "Lưu" (dấu Check). | - Tiêu đề: `Họp nhóm`<br>- Nội dung: `Chuẩn bị slide báo cáo.` | - Hiện thông báo "Đã lưu".<br>- Ghi chú mới xuất hiện đầu danh sách ở màn hình chính. | [  ] |
| **CRUD-02** | Xem & Cập nhật ghi chú | **Nguyễn Văn Tiệp** | 1. Bấm vào ghi chú `Họp nhóm` ở màn hình chính.<br>2. Sửa lại tiêu đề và nội dung.<br>3. Bấm "Lưu". | - Sửa Tiêu đề: `Họp nhóm (Đã xong)` | - Dữ liệu được cập nhật thành công.<br>- Thẻ ghi chú ngoài màn hình chính thay đổi theo. | [  ] |
| **CRUD-03** | Tính năng Checkbox (To-do) | **Nguyễn Văn Tiệp** | 1. Tạo 1 ghi chú mới.<br>2. Bấm icon "Check" (☑️) ở thanh công cụ dưới cùng.<br>3. Gõ chữ, xuống dòng gõ tiếp.<br>4. Chạm tay vào ô vuông `☐` trên màn hình. | - Dòng 1: `Mua sữa`<br>- Dòng 2: `Mua bánh` | - Có ô vuông `☐` xuất hiện đầu dòng.<br>- Khi chạm vào, ô vuông tự đổi thành `☑`. | [  ] |
| **CRUD-04** | Chèn Hình Ảnh | **Nguyễn Văn Tiệp** | 1. Trong lúc soạn thảo, bấm nút "Camera".<br>2. Chọn "Thư viện".<br>3. Chọn 1 bức ảnh.<br>4. Bấm vào bức ảnh vừa chèn. | Chọn 1 ảnh bất kỳ từ máy. | - Ảnh hiện ra ngay trên trang soạn thảo.<br>- Bấm vào ảnh -> Chuyển sang chế độ xem toàn màn hình (Full Screen). | [  ] |
| **CRUD-05** | Undo / Redo | **Nguyễn Văn Tiệp** | 1. Đang ở trang soạn thảo, gõ thêm văn bản mới và đợi 1 giây.<br>2. Nhấn nút "Hoàn tác" (↺).<br>3. Nhấn nút "Làm lại" (↻). | Nội dung gõ thêm: `Test Undo` | - Sau khi nhấn ↺: Chữ `Test Undo` biến mất.<br>- Sau khi nhấn ↻: Chữ `Test Undo` hiện lại. | [  ] |

---

## 3. Sắp Xếp, Tìm Kiếm & Xóa (Thùng Rác)

| STT | Tên Kịch Bản | Người Phụ Trách | Các Bước Thực Hiện | Dữ Liệu Đầu Vào | Kết Quả Mong Đợi | Kết Quả Thực Tế |
|:---|:---|:---|:---|:---|:---|:---|
| **ORG-01** | Tìm kiếm không dấu (Real-time)| **Hoàng Văn Trường** | 1. Bấm vào thanh tìm kiếm ở màn hình chính.<br>2. Gõ từ khóa tiếng Việt không dấu. | Từ khóa: `hop nhom` | Danh sách ghi chú tự động lọc (ẩn các bài không liên quan) và hiển thị đúng bài `Họp nhóm`. | [  ] |
| **ORG-02** | Hoán đổi vị trí (Swap) | **Ng. Văn Tiệp, Vũ Anh Tuấn** | 1. Phải có ít nhất 2 ghi chú. Chọn chế độ sắp xếp "Tùy chỉnh".<br>2. Bấm giữ (Long press) thẻ số 1, kéo đè lên thẻ số 2 và thả tay. | N/A | Hai thẻ ghi chú đổi vị trí cho nhau. | [  ] |
| **ORG-03** | Kéo thả Xóa mềm (Drag to Trash) | **Hoàng Văn Trường** | 1. Bấm giữ thẻ `Họp nhóm`.<br>2. Kéo xuống đáy màn hình (Khu vực Đỏ "Thùng rác") và thả tay. | N/A | Thẻ bị kéo đi và biến mất khỏi danh sách màn hình chính. | [  ] |
| **ORG-04** | Khôi phục từ Thùng rác | **Hoàng Văn Trường** | 1. Mở Cài đặt ⚙️ -> Chọn "Thùng rác".<br>2. Bấm nút "Khôi phục" trên thẻ `Họp nhóm`. | N/A | Thẻ `Họp nhóm` quay trở lại màn hình chính. | [  ] |
| **ORG-05** | Xóa vĩnh viễn & Dọn sạch | **Hoàng Văn Trường** | 1. Xóa mềm 2 ghi chú vào thùng rác.<br>2. Vào thùng rác, bấm nút "Xóa vĩnh viễn" (Icon Thùng rác đỏ) ở 1 thẻ -> "Xóa".<br>3. Bấm nút "Dọn sạch" ở trên TopBar -> "Dọn sạch". | N/A | Ghi chú bị xóa vĩnh viễn không thể khôi phục. Màn hình báo "Thùng rác trống". | [  ] |

---

## 4. Tích Hợp Trợ Lý AI & Thời Tiết

| STT | Tên Kịch Bản | Người Phụ Trách | Các Bước Thực Hiện | Dữ Liệu Đầu Vào | Kết Quả Mong Đợi | Kết Quả Thực Tế |
|:---|:---|:---|:---|:---|:---|:---|
| **AI-01** | Phân tích & Tóm tắt AI | **Hoàng V. Trường, Ng. Khắc Phát** | 1. Tạo ghi chú mới, nhập văn bản có dự định công việc.<br>2. Bấm nút "AI Assistant" (Icon ✨).<br>3. Đợi vài giây (Cần bật Backend). | Nội dung: `Ngày mai lúc 7 giờ sáng mình sẽ đi chạy bộ ở Hồ Gươm.` | Bảng AI hiện lên nổi bật. Có phần Tóm tắt ngắn gọn và trích xuất Ý chính. | [  ] |
| **AI-02** | Gọi API Thời tiết (Weather) | **Hoàng Văn Trường** | 1. Chờ xem phản hồi AI từ bài Test `AI-01`. | Dựa trên `AI-01` | Khung thời tiết xuất hiện, hiển thị rõ `"Thời tiết tại Hồ Gươm"`, có nhiệt độ và biểu tượng trời (Nắng/Mưa/Đêm). | [  ] |
| **AI-03** | Tự động Báo thức bằng AI | **Hoàng Văn Trường** | 1. Ở bảng kết quả AI của bài Test `AI-01`, bấm nút "Tự động đặt báo thức".<br>2. Chọn ô vuông "15'". | Dựa trên `AI-01` | - Ghi chú tự động thêm 1 báo thức vào lúc `06:45` (Trước 7h là 15 phút).<br>- Icon cái chuông nhỏ xuất hiện dưới thẻ ghi chú đó. | [  ] |

---

## 5. Báo Thức, Chạy Ngầm & Cảnh Báo (Worker/Alarm)

| STT | Tên Kịch Bản | Người Phụ Trách | Các Bước Thực Hiện | Dữ Liệu Đầu Vào | Kết Quả Mong Đợi | Kết Quả Thực Tế |
|:---|:---|:---|:---|:---|:---|:---|
| **ALM-01** | Đổ Chuông Báo thức (AlarmManager) | **Hoàng Văn Trường** | 1. Sửa 1 ghi chú, bấm nút Đồng hồ ở BottomBar.<br>2. Chọn giờ báo thức là 1 PHÚT SAU giờ hiện tại. Lưu lại.<br>3. Khóa màn hình điện thoại (Tắt app). | `Ví dụ: Hiện tại 10:00 -> Set 10:01` | - Đúng giờ, điện thoại bật sáng màn hình, Rung và Đổ chuông báo thức ầm ĩ.<br>- Hiện thông báo ưu tiên cao "⏰ Ghi chú đến giờ". | [  ] |
| **ALM-02** | Tắt Chuông Báo thức | **Hoàng Văn Trường** | 1. Đang lúc chuông kêu ở bài Test `ALM-01`, bấm thẳng vào thông báo đó (Hoặc bấm nút "TẮT BÁO THỨC"). | Dựa trên `ALM-01` | - Chuông và rung lập tức tắt ngay.<br>- Ứng dụng tự động mở đúng cái bài ghi chú đó lên. | [  ] |
| **ALM-03** | Nhắc nhở hằng ngày (WorkManager) | **Nguyễn Khắc Phát** | *(Lưu ý: Test mô phỏng vì Worker chạy lúc 8h sáng)*.<br>1. Sửa ngày trên điện thoại sang ngày mai lúc 07:59.<br>2. Chờ 1 phút đến 8:00. | Máy phải có ít nhất 1 ghi chú có báo thức trong ngày hôm đó. | Bắn một thông báo (không kêu ầm ĩ) với nội dung: `"Chào buổi sáng! ☕ Hôm nay bạn có X ghi chú cần thực hiện."` | [  ] |

---

## 6. Xuất Dữ Liệu (CSV)

| STT | Tên Kịch Bản | Người Phụ Trách | Các Bước Thực Hiện | Dữ Liệu Đầu Vào | Kết Quả Mong Đợi | Kết Quả Thực Tế |
|:---|:---|:---|:---|:---|:---|:---|
| **EXP-01** | Xuất file CSV (Tất cả ghi chú) | **Hoàng Văn Trường** | 1. Bấm Menu (Cài đặt) ⚙️ góc phải trên.<br>2. Chọn "Xuất dữ liệu (CSV)".<br>3. Mở ứng dụng "Quản lý File" (File Manager) của điện thoại, vào thư mục **Downloads**. | Phải có ít nhất 1 ghi chú trong máy. | - App hiện Toast "Xuất thành công".<br>- Có 1 file tên `SmartNotes_Export_...csv` trong thư mục Downloads.<br>- Mở file bằng Excel đọc được tiếng Việt bình thường (không lỗi Font). | [  ] |
