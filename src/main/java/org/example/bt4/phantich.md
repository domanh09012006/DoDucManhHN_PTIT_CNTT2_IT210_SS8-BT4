1. Xác định Input/Output:

Input: Object RegisterRequestDto chứa 3 trường dữ liệu từ form: username, password, confirmPassword.

Output: Trạng thái hợp lệ (Hợp lệ cho đi tiếp / Không hợp lệ ném lỗi 400 kèm message "Mật khẩu không khớp").

2. Đề xuất 2 giải pháp kỹ thuật:

Giải pháp 1: Xử lý thủ công (Manual Check). Viết câu lệnh if-else trực tiếp bên trong method của Controller hoặc tầng
Service để lấy ra 2 trường và so sánh bằng hàm .equals().

Giải pháp 2: Class-Level Custom Annotation. Tạo một Annotation riêng (ví dụ: @PasswordMatch hoặc tổng quát hơn là
@FieldsValueMatch) và gắn nó lên trên cùng của class DTO (chứ không gắn trên từng trường). Spring sẽ quăng toàn bộ
object DTO vào Validator để ta tự do móc các trường ra so sánh.