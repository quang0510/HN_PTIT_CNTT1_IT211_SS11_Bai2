Trong phương thức updateStock() hiện tại có 2 lỗi logic chính.

1. Lỗi chưa cập nhật database
   Code: product.setStockQuantity(newStock);

Sau khi thay đổi số lượng tồn kho, code lại quên gọi:
productRepository.save(product);

Điều này dẫn tới:
- Giá trị chỉ thay đổi trong memory
- Database không được cập nhật
- Hệ thống có thể hiển thị tồn kho cũ
- Gây hoặc lệch tồn kho

2. Sai loại Exception cho lỗi nghiệp vụ
- Code hiện tại: throw new IllegalStateException("Resulting stock would be negative");
- Nhưng nghiệp vụ không cho phép tồn kho âm

- IllegalStateException thường dùng khi:
  object ở trạng thái không hợp lệ
  lỗi hệ thống/state nội bộ

- Trong trường hợp này:
  user yêu cầu trừ quá số lượng cho phép
  => IllegalArgumentException - lỗi dữ liệu đầu vào