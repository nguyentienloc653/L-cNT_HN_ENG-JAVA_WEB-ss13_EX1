# Phần 1 - Phân tích

## 1. Tại sao thiếu hibernate.dialect thì Hibernate không khởi động được?

Hibernate cần biết hệ quản trị cơ sở dữ liệu (DBMS) bạn đang sử dụng là gì (MySQL, PostgreSQL, Oracle,...) để:

- Sinh câu lệnh SQL phù hợp
- Xử lý kiểu dữ liệu đúng
- Tương thích cú pháp riêng của từng DB

Thuộc tính:
hibernate.dialect

Ví dụ:
- MySQL: org.hibernate.dialect.MySQLDialect
- PostgreSQL: org.hibernate.dialect.PostgreSQLDialect

👉 Nếu thiếu:
Hibernate KHÔNG biết phải generate SQL theo kiểu nào → dẫn đến lỗi khi khởi động.

---

## 2. Thuộc tính giúp Hibernate tự động tạo bảng

Thuộc tính:
hibernate.hbm2ddl.auto

Các giá trị:

- create: Xóa bảng cũ và tạo lại
- update: Cập nhật bảng theo entity (phổ biến nhất)
- create-drop: Tạo khi start, xóa khi stop
- validate: Chỉ kiểm tra, không tạo

👉 Ví dụ:
hibernate.hbm2ddl.auto=update

→ Hibernate sẽ tự tạo bảng (medicines, prescriptions) từ các class Java có annotation @Entity.