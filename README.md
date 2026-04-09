Phân tích tính Idempotent của các API

Trong HTTP, Idempotent là tính chất mà khi một request được gửi nhiều lần thì kết quả cuối cùng trên hệ thống vẫn không thay đổi so với khi chỉ gửi một lần.

Route DELETE – An toàn (Idempotent)

Đối với API hủy đơn hàng (DELETE /orders/{id}):

Lần gọi đầu tiên: Đơn hàng với ID tương ứng bị xóa khỏi hệ thống
Các lần gọi tiếp theo: Đơn hàng đã không còn tồn tại → hệ thống không thay đổi gì thêm

Trạng thái cuối cùng vẫn là: đơn hàng không tồn tại
Không phát sinh lỗi dữ liệu