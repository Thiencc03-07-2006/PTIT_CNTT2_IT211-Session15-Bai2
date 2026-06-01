# Phần 1 - Phân tích logic

## 1. Sự khác biệt giữa CSRF trong Web truyền thống và REST API

### Web truyền thống (Session-based Authentication)

Luồng hoạt động:

1. Người dùng đăng nhập.
2. Server tạo Session.
3. Session ID được lưu trong Cookie.
4. Trình duyệt tự động gửi Cookie trong mọi request.

Ví dụ:

```http
POST /transfer-money

Cookie: JSESSIONID=abc123
```

Vấn đề:

Nếu người dùng đang đăng nhập và truy cập một website độc hại:

```html
<form action="https://bank.com/transfer-money" method="POST">
    <input name="amount" value="1000000">
</form>

<script>
document.forms[0].submit();
</script>
```

Trình duyệt sẽ tự động gửi:

```http
Cookie: JSESSIONID=abc123
```

Ngân hàng sẽ tưởng đây là request hợp lệ từ người dùng.

Đây chính là **Cross Site Request Forgery (CSRF)**.

Vì vậy Spring Security mặc định bật CSRF để chống lại kiểu tấn công này.

---

### REST API (Token-based Authentication)

Luồng phổ biến:

1. User login.
2. Server trả về JWT Token.

```json
{
  "token": "eyJhbGciOiJIUzI1Ni..."
}
```

3. Mobile App lưu token.
4. Mỗi request phải chủ động gửi token:

```http
GET /api/customers

Authorization: Bearer eyJhbGciOiJIUzI1Ni...
```

Khác với Cookie:

* Trình duyệt KHÔNG tự động gửi JWT.
* Kẻ tấn công không thể ép browser gửi Authorization header chứa token.

Do đó:

> JWT + Authorization Header gần như miễn nhiễm với CSRF.

Vì vậy đa số REST API stateless sẽ tắt CSRF.

---

## 2. Tại sao không được tắt CSRF một cách mù quáng?

Nếu ứng dụng vẫn sử dụng:

```text
Session + Cookie Authentication
```

mà cấu hình:

```java
csrf(csrf -> csrf.disable())
```

thì mọi request thay đổi dữ liệu sẽ dễ bị giả mạo.

Ví dụ:

```http
POST /change-password
```

hoặc

```http
POST /transfer-money
```

Kẻ tấn công chỉ cần dụ người dùng truy cập website độc hại là có thể thực hiện hành động thay người dùng.

Do đó:

| Loại ứng dụng              | CSRF                |
| -------------------------- | ------------------- |
| Session + Cookie           | Nên bật             |
| JWT + Authorization Header | Có thể tắt          |
| SPA dùng Cookie            | Nên dùng CSRF Token |
