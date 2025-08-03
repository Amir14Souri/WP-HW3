# گزارش عملکرد پروژه نقاشی با Spring Boot

## معرفی کلی

این بخش از پروژه، مسئول ذخیره‌سازی و بازیابی نقاشی‌های کاربران است. با استفاده از **Spring Boot** و **Java** پیاده‌سازی شده و یک API ساده‌ی REST برای ارتباط با بخش فرانت‌اند فراهم می‌کند. برای هر کاربر، فقط یک نقاشی ذخیره می‌شود.


## نحوه‌ی راه‌اندازی

می‌توانید پروژه را به کمک IntelliJ اجرا کنید. اپلیکیشن روی آدرس زیر اجرا خواهد شد:

```
http://localhost:8080
```

## ابزارهای مورد استفاده

- Java 17+
- Spring Boot 3+
- Spring Data JPA
- H2 Databse (In-Memory)
- Lombok
- RESTful API
- Gradle

## داده‌های اولیه

در کلاس `DataInitializer` چند کاربر و نقاشی نمونه به‌صورت خودکار هنگام اجرای برنامه بارگذاری می‌شوند. در صورت نیاز می‌توانید آن را تغییر دهید.


## تنظیمات پروژه

### `application.properties`

```properties
spring.application.name=WP3
spring.datasource.url=jdbc:h2:mem:drawingdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=admin
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=create
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

برای دسترسی به کنسول H2 به آدرس زیر بروید:  
[http://localhost:8080/h2-console](http://localhost:8080/h2-console)
+ JDBC URL: `jdbc:h2:mem:drawingdb`
+ User Name: `admin`

## توضیح API های موجود

### ۱. ذخیره‌سازی نقاشی

```http
POST /api/drawings/:username
Content-Type: application/json

{
  "jsonContent": "{ shapes_obj }"
}
```

### ۲. دریافت نقاشی با نام کاربری

```http
GET /api/drawings/:username
```

**پاسخ:**

```json
{
  "id": 1,
  "jsonContent": "{ shapes_obj }",
  "username": "<username>"
}
```

## روابط موجودیت‌ها

- `User` (نام کاربری: `username`) → یک به یک → `Drawing`
- `Drawing` (شناسه: `id`، محتوای نقاشی: `jsonContent`)

