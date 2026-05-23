package com.example.javawebservice_session07_baitap02.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    // Giả lập user hiện tại chỉ là "VIP" (Không phải ADMIN)
    private String currentUserRole = "VIP";

    @Before("""
execution(* com.example.javawebservice_session07_baitap02.service.ProductService.add*(..))
""")
    public void verifyUser(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();

        System.out.println("[AOP SECURITY] Đang kiểm tra quyền truy cập cho hàm: " + methodName);

        if (!"ADMIN".equals(currentUserRole)) {

            System.err.println("!! CHẶN TRUY CẬP !! Hàm " + methodName + " bị từ chối do sai Role.");

            throw new SecurityException("Access Denied: Bạn không có quyền thực hiện hành động này! (Yêu cầu quyền ADMIN)");
        }

        // Nếu là ADMIN, code sẽ chạy xuống đây và đi tiếp vào hàm add* gốc sản phẩm
        System.out.println("[AOP SECURITY] Quyền hợp lệ. Cho phép thực thi.");
    }
}