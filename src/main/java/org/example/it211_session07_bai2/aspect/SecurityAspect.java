package org.example.it211_session07_bai2.aspect; // Nhớ sửa lại package cho đúng với thư mục của bạn

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    private String currentUserRole = "VIP";

    @Before("execution(* org.example.it211_session07_bai1.service.ProductService.add*(..))")
    public void verifyUser(JoinPoint joinPoint) {

        String methodName = joinPoint.getSignature().getName();

        if (!"ADMIN".equals(currentUserRole)) {
            throw new RuntimeException("!! TRUY CẬP BỊ TỪ CHỐI !! User (Role: " + currentUserRole +
                    ") không có quyền thực thi hành động: " + methodName);
        }

        System.out.println("BẢO MẬT: Xác thực thành công. Đang cấp quyền gọi hàm " + methodName);
    }
}