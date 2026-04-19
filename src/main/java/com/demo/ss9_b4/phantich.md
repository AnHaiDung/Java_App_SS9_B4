1. Đề xuất giải pháp
 - Giải pháp 1: Sử dụng <input type="hidden"> (Client-side)
   Dữ liệu từ Bước 1 được gửi về Server và Server trả lại ngay vào các trường hidden trong form của Bước 2. Cứ thế nối tiếp đến Bước 3.
 - Giải pháp 2: Dùng @SessionAttributes (Server-side)
   Sử dụng bộ nhớ Session của server để lưu tạm đối tượng chứa dữ liệu gian hàng (ShopRegistrationDTO).
2. So sánh
- Giải pháp 1: 
  + Bảo mật thấp người dùng F12 có thể sửa đổi thông tin gian hàng dễ dàng.
  + Độ phức tạp	cao
- Giải pháp 2:
  + Bảo mật cao dữ liệu nằm ở server, người dùng không thể can thiệp trực tiếp.
  + Độ phức tạp thấp
Chốt giải pháp: Giải pháp 2