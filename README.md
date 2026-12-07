# Bài 2 – CRUD REST API Category trên Spring Boot 3

Spring Boot 3.5, Java 17, Spring Data JPA, upload file (commons-io), Swagger 3 (springdoc-openapi).
CSDL mặc định là H2 (lưu ở `./data`), không cần cài đặt. Có sẵn profile `sqlserver`.

## Chạy
```
mvn spring-boot:run
```
Hoặc mở bằng IntelliJ và chạy `CategoryApiApplication`.

Chạy với SQL Server: tạo database `ltwcategory`, sửa user/password trong
`application-sqlserver.properties`, rồi chạy `mvn spring-boot:run -Dspring-boot.run.profiles=sqlserver`.

- Swagger: http://localhost:8080/swagger-ui.html
- H2 console: http://localhost:8080/h2-console (JDBC URL `jdbc:h2:file:./data/ltwdb`, user `sa`)
- File icon upload được lưu trong thư mục `uploads/`

## API
| Method | URL | Tham số (form-data / query) |
|---|---|---|
| GET | `/api/category` | |
| POST | `/api/category/getCategory` | `id` |
| POST | `/api/category/addCategory` | `categoryName`, `icon` (file) |
| PUT | `/api/category/updateCategory` | `categoryId`, `categoryName`, `icon` (file, không bắt buộc) |
| DELETE | `/api/category/deleteCategory` | `categoryId` |

Kết quả trả về dạng `{ "status": true, "message": "...", "body": ... }`.

## Cấu trúc
- `entity`: Category, Product
- `repository`: CategoryRepository, ProductRepository
- `service`: ICategoryService / CategoryServiceImpl, IStorageService / FileSystemStorageServiceImpl
- `model`: Response
- `config`: StorageProperties; `Exception`: StorageException, StorageFileNotFoundException
- `Controller/api`: CategoryAPIController

Ghi chú: tài liệu hướng dẫn có thêm `springfox-swagger-ui 3.0.0`, nhưng springfox không chạy được
trên Spring Boot 3 nên project chỉ dùng `springdoc-openapi-starter-webmvc-ui` (Swagger 3).
