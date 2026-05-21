# Phân tích thiết kế

## Vấn đề: Code tính thời gian thủ công vi phạm nguyên tắc nào?

Việc chèn trực tiếp `System.currentTimeMillis()` vào đầu và cuối mỗi phương thức trong `TransactionService` vi phạm **nguyên tắc Separation of Concerns (SoC) - Tách biệt mối quan tâm**, cụ thể là:

1. **Single Responsibility Principle (SRP)**: Mỗi phương thức trong service chỉ nên chịu trách nhiệm xử lý nghiệp vụ (logic thanh toán), nhưng đang phải kiêm luôn nhiệm vụ đo thời gian thực thi — một concern hoàn toàn khác.

2. **Code Tangling (Rối mã)**: Code nghiệp vụ bị trộn lẫn với code đo hiệu năng, khiến logic chính khó đọc, khó bảo trì.

3. **Code Scattering (Phân tán mã)**: Nếu có N phương thức, đoạn code tính thời gian phải copy-paste vào N chỗ — khi cần thay đổi cách đo phải sửa tất cả các phương thức.

## Giải pháp: Áp dụng Aspect-Oriented Programming (AOP)

Sử dụng `@Around` Advice để tách cross-cutting concern (đo hiệu năng) ra khỏi business logic, giúp code sạch, dễ bảo trì và tuân thủ SRP.
