# Smart Healthcare Platform

Ứng dụng Java Web dạng monolithic cho nghiệp vụ y tế ngoại trú. Phiên bản hiện tại triển khai 4 yêu cầu cốt lõi đầu tiên của SRS:

- **CORE-01**: Đăng ký và đăng nhập bằng HTTP Basic; mật khẩu được lưu bằng BCrypt hash.
- **CORE-02**: Kiểm soát truy cập theo vai trò `PATIENT`, `DOCTOR`, `ADMIN` bằng Spring Security.
- **CORE-03**: API xem/cập nhật hồ sơ cá nhân cho từng tài khoản; hồ sơ bác sĩ có thêm chuyên khoa và học hàm/chức danh.
- **CORE-04**: Admin CRUD danh mục thuốc; chuyên khoa và loại xét nghiệm được seed sẵn trong database.

## Chạy ứng dụng

```bash
mvn spring-boot:run
```

Database mặc định là H2 in-memory để dễ chạy demo. Có thể đổi sang MySQL bằng cách cấu hình lại `spring.datasource.*` trong `application.properties`.

## Tài khoản seed

| Vai trò | Username | Password |
| --- | --- | --- |
| Admin | `admin` | `Admin@12345` |
| Doctor | `doctor` | `Doctor@12345` |

## API chính

- `POST /api/auth/register`: đăng ký bệnh nhân hoặc bác sĩ.
- `GET /api/auth/login`: kiểm tra đăng nhập với Basic Auth.
- `GET /api/profile/me`, `PUT /api/profile/me`: xem/cập nhật hồ sơ cá nhân.
- `GET /api/catalog/specialties`, `GET /api/catalog/test-types`: xem dữ liệu nền.
- `GET/POST/PUT/DELETE /api/admin/medicines`: quản lý thuốc, chỉ dành cho Admin.
