Phần 1 - Phân tích logic

Trong trường hợp:

"Chỉ người tạo ra một tác vụ mới được phép xóa tác vụ đó"

nên ưu tiên sử dụng:

@PreAuthorize

thay vì:

@Secured
So sánh
@Secured	@PreAuthorize
Chỉ kiểm tra Role/Authority	Kiểm tra Role + biểu thức SpEL
Đơn giản	Linh hoạt
Không truy cập được tham số phương thức	Truy cập được tham số phương thức
Không gọi được service	Có thể gọi service

Ví dụ:

@Secured("ROLE_PO")

chỉ kiểm tra:

Người dùng có ROLE_PO hay không

Không thể kiểm tra:

Task này có phải do user hiện tại tạo không?

Trong khi đó:

@PreAuthorize(
"@taskService.isTaskOwner(#taskId, authentication.name)"
)

có thể:

Lấy taskId từ URL.
Lấy username đang đăng nhập.
Gọi service kiểm tra quyền sở hữu task.

Vì vậy bài toán phân quyền theo dữ liệu nghiệp vụ nên dùng:

@PreAuthorize