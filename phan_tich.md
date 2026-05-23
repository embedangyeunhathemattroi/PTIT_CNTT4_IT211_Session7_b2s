# PHÂN TÍCH BÀI TOÁN AOP CUSTOM ANNOTATION


### Input

Các hàm giao dịch nhận OTP:

- withdraw(amount, otp)
- transfer(toUser, amount, otp)

OTP được truyền từ người dùng.

### Output

- Nếu OTP hợp lệ:
    - Giao dịch thực hiện thành công.
- Nếu OTP null, rỗng hoặc sai:
    - Hệ thống ném RuntimeException.

Ví dụ:

OTP đúng:
"Rút tiền thành công"

OTP sai:
"OTP không chính xác"

OTP rỗng:
"OTP không được để trống"

---

## 2. Vấn đề của cách làm cũ

Code cũ:

if (!verifyOtp(otp)) {
return "Sai OTP";
}

được viết lặp lại trong nhiều hàm:

- withdraw()
- transfer()
- payment()
- deposit()

Điều này gây:

- Duplicate code
- Khó bảo trì
- Dễ quên validate OTP
- Logic bảo mật bị trộn với business logic

---

## 3. Giải pháp Custom Annotation + AOP

Tạo annotation:

@RequiresOTP

Những method cần bảo mật chỉ cần đánh dấu:

@RequiresOTP

Aspect sẽ tự động:

- Chặn method
- Kiểm tra OTP
- Cho phép hoặc từ chối thực thi

---

## 4. Tại sao Custom Annotation tối ưu hơn Pointcut theo tên hàm?

### Cách cũ

@Before("execution(* withdraw(..))")

Hoặc:

@Before("execution(* transfer(..))")

Nhược điểm:

- Phụ thuộc tên hàm
- Đổi tên method dễ bị lỗi
- Khó mở rộng
- Khó tái sử dụng
- Không rõ method nào cần OTP

---

### Cách dùng Annotation

@RequiresOTP

Ưu điểm:

- Rõ ràng
- Dễ đọc
- Dễ mở rộng
- Không phụ thuộc tên method
- Đúng tinh thần AOP
- Tái sử dụng cao

Chỉ cần thêm annotation vào method mới:

@RequiresOTP
public void payment(...)

Aspect tự hoạt động mà không cần sửa lại Pointcut.

---

## 5. Kết luận

Custom Annotation giúp:

- Tách biệt security logic khỏi business logic
- Giảm lặp mã
- Dễ bảo trì
- Dễ mở rộng
- Chuyên nghiệp hơn trong kiến trúc Spring AOP