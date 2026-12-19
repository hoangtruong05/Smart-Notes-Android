# Báo Cáo Công Việc Cá Nhân - Hoàng Văn Trường

Tài liệu này giải thích chi tiết các chức năng tôi (Hoàng Văn Trường) đã đảm nhiệm trong dự án **Smart Notes Android (AI Notes App)**, bao gồm logic hoạt động, vị trí file mã nguồn và các kịch bản kiểm thử (Test Cases).

---

## 1. Tìm hiểu AI hỗ trợ ghi chú và báo thức (Tuần 1 & 4)

**Mô tả công việc:**
Tôi chịu trách nhiệm nghiên cứu và tích hợp khả năng phân tích ngôn ngữ tự nhiên bằng AI. Nhiệm vụ chính là lấy nội dung ghi chú người dùng nhập vào, gửi lên backend AI, sau đó xử lý dữ liệu phản hồi (Tóm tắt, rút trích ý chính, nhận diện thời gian/địa điểm) để hiển thị lên giao diện và đề xuất báo thức.

**Vị trí file mã nguồn liên quan:**
- Tương tác API: `app/src/main/java/com/example/simplenotes/util/CloudAiService.kt`
- Kết nối Mạng: `app/src/main/java/com/example/simplenotes/data/remote/ai/AiApiService.kt`
- Xử lý Dữ liệu (Model): `app/src/main/java/com/example/simplenotes/domain/model/LocalAiResponse.kt`
- Quản lý Trạng thái: `app/src/main/java/com/example/simplenotes/presentation/viewmodel/NoteViewModel.kt` (Hàm `processNoteWithAi()`)

**Logic Hoạt động:**
1. Khi người dùng bấm nút ✨ trong `NoteEditScreen`, `NoteViewModel` gọi hàm `processNoteWithAi(content)`.
2. Nội dung được đóng gói và gửi qua `CloudAiService` đến Backend Node.js (cấu hình trong `RetrofitClient.kt`).
3. Backend phân tích (sử dụng prompt Gemini) và trả về JSON chứa các trường: `summary`, `keyPoints`, `reminder`, `isOutdoorIntent`, `locationName`, `suggestedTime`.
4. Giao diện nhận `LocalAiResponse` và hiển thị Tóm tắt, Ý chính, và đặc biệt là nút **"Tự động đặt báo thức"** nếu `suggestedTime` hợp lệ.

### Kịch bản Test (Test Case 1)
| STT | Chức năng | Các bước thực hiện | Dữ liệu kiểm thử | Kết quả mong đợi |
|:---|:---|:---|:---|:---|
| 1 | Phân tích AI & Gợi ý | 1. Mở app, tạo ghi chú mới.<br>2. Nhập nội dung chứa thời gian.<br>3. Bấm nút AI (✨). | Nội dung: `Ngày mai lúc 14:00 có lịch họp với đối tác` | Bảng AI hiện lên, có phần "Gợi ý nhắc nhở" và nút "Tự động đặt báo thức" sáng lên. |

---

## 2. Thiết kế cơ sở dữ liệu Room Database (Tuần 3)

**Mô tả công việc:**
Cùng với Nguyễn Khắc Phát, tôi tham gia xây dựng lớp Dữ liệu (Data Layer) cho ứng dụng bằng Room Database. Tôi tập trung vào việc định nghĩa các thực thể (Entity) để lưu trữ thông tin ghi chú, lịch sử chỉnh sửa và cấu hình báo thức.

**Vị trí file mã nguồn liên quan:**
- Entity: `app/src/main/java/com/example/simplenotes/data/database/NoteEntity.kt`
- Model: `app/src/main/java/com/example/simplenotes/domain/model/Note.kt`
- Database: `app/src/main/java/com/example/simplenotes/data/database/NoteDatabase.kt`

**Logic Hoạt động:**
- Bảng `NoteEntity` được thiết kế với các cột: `id`, `title`, `content`, `createdAt`, `updatedAt`, `isDeleted` (cho tính năng xóa mềm), `deletedAt`, và chuỗi JSON `remindersJson` để lưu danh sách các mốc thời gian báo thức.
- Sử dụng Data Converter để chuyển đổi qua lại giữa List object `Reminder` và chuỗi JSON khi lưu vào SQLite.

### Kịch bản Test (Test Case 2)
| STT | Chức năng | Các bước thực hiện | Dữ liệu kiểm thử | Kết quả mong đợi |
|:---|:---|:---|:---|:---|
| 1 | Lưu trữ & Load DB | 1. Tạo 1 ghi chú mới, nhập Tiêu đề, Nội dung.<br>2. Nhấn Lưu.<br>3. Tắt hẳn ứng dụng (Kill app).<br>4. Mở lại ứng dụng. | - T: `Test DB`<br>- N: `Dữ liệu phải còn` | Ghi chú "Test DB" vẫn xuất hiện ở màn hình chính với đầy đủ nội dung. Không bị mất dữ liệu. |

---

## 3. Xây dựng màn hình Search và Xóa mềm (Tuần 3)

**Mô tả công việc:**
Tôi chịu trách nhiệm thiết kế thanh tìm kiếm ở màn hình chính và tính năng "Xóa mềm" (đưa ghi chú vào thùng rác thay vì xóa vĩnh viễn ngay lập tức).

**Vị trí file mã nguồn liên quan:**
- Màn hình Search/List: `app/src/main/java/com/example/simplenotes/presentation/screens/NoteListScreen.kt`
- Logic Tìm kiếm/Xóa: `app/src/main/java/com/example/simplenotes/presentation/viewmodel/NoteViewModel.kt`
- Utility: `app/src/main/java/com/example/simplenotes/util/StringUtils.kt` (Hỗ trợ tìm kiếm không dấu)

**Logic Hoạt động:**
- **Tìm kiếm:** Khi gõ vào thanh Search dạng "viên thuốc" (Pill-shape), text được đẩy vào `_searchQuery` (StateFlow). Dòng dữ liệu kết hợp (`combine`) với danh sách ghi chú hiện tại, gọi hàm loại bỏ dấu tiếng Việt (`StringUtils.removeAccents`) để lọc Real-time (Tìm "an" sẽ ra "Ăn").
- **Xóa mềm (Soft Delete):** Khi bấm nút xóa, gọi hàm `moveNoteToTrash()`. Hàm này không xóa khỏi Room DB mà chỉ cập nhật cờ `isDeleted = true` và lưu thời gian `deletedAt`. Màn hình chính sẽ tự động ẩn các ghi chú có `isDeleted = true`.

### Kịch bản Test (Test Case 3)
| STT | Chức năng | Các bước thực hiện | Dữ liệu kiểm thử | Kết quả mong đợi |
|:---|:---|:---|:---|:---|
| 1 | Tìm kiếm không dấu | 1. Gõ vào thanh tìm kiếm ở màn hình chính. | Từ khóa: `an sang` | Hiển thị ngay lập tức các ghi chú có chứa từ "ăn sáng" hoặc "Ăn Sáng". |
| 2 | Xóa mềm vào Thùng rác | 1. Tạo 1 ghi chú tên "Cần Xóa".<br>2. Kéo thả thẻ đó vào ô Đỏ ở đáy màn hình.<br>3. Mở Menu ⚙️ -> "Thùng rác". | N/A | Ghi chú "Cần Xóa" biến mất khỏi màn hình chính nhưng xuất hiện trong màn hình Thùng Rác. |

---

## 4. Xây dựng chức năng Xuất dữ liệu CSV (Tuần 5)

*(Lưu ý: Dựa theo bảng phân công, Tuần 5 bạn có nhiệm vụ "Xây dựng chức năng xuất dữ liệu CSV - Test API". Nếu tính năng này chưa được Code trong dự án hiện tại, phần dưới đây mô tả hướng thiết kế. Nếu đã có, tôi sẽ cập nhật file đích xác).*

**Mô tả công việc:**
Cho phép người dùng xuất (Export) toàn bộ ghi chú của họ ra một file định dạng `.csv` để lưu trữ ngoại tuyến hoặc chuyển sang nền tảng khác.

**Logic Hoạt động (Dự kiến/Thực tế):**
1. Người dùng bấm nút "Export CSV" trong phần Cài đặt.
2. Ứng dụng query toàn bộ dữ liệu từ `NoteRepository`.
3. Duyệt qua danh sách, format lại dạng `Tiêu đề, Nội dung, Thời gian tạo`.
4. Sử dụng `MediaStore` (trên Android 10+) hoặc `FileProvider` để tạo file `.csv` ở thư mục `Downloads` của thiết bị, và hiển thị thông báo thành công.

### Kịch bản Test (Test Case 4)
| STT | Chức năng | Các bước thực hiện | Dữ liệu kiểm thử | Kết quả mong đợi |
|:---|:---|:---|:---|:---|
| 1 | Xuất file CSV | 1. Đảm bảo app có ít nhất 2 ghi chú.<br>2. Mở Menu Cài đặt, chọn "Xuất CSV".<br>3. Mở trình quản lý file của điện thoại, vào thư mục Downloads. | N/A | File `notes_export.csv` xuất hiện. Mở bằng Excel/Google Sheets thấy đầy đủ dữ liệu ghi chú. |