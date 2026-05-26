# Phân tích Dev vs Production Logging

## Môi trường Dev
- Ưu tiên log Console để developer dễ debug
- Hiển thị mức DEBUG để kiểm tra logic chi tiết
- Không cần lưu log lâu dài

## Môi trường Production
- Phải lưu log ra file để phục vụ audit
- Chỉ nên ghi INFO/WARN/ERROR để tránh log rác
- Bắt buộc dùng log rotation để tránh đầy ổ cứng server
- File log cần tự động nén để tiết kiệm dung lượng