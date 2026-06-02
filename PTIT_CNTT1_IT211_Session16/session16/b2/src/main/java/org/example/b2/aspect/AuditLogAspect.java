package org.example.b2.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@Slf4j
public class AuditLogAspect {
    @After("execution(* org.example.b2.controller.*.*(..))")
    public void afterController(JoinPoint joinPoint) {
        String Username = SecurityContextHolder.getContext().getAuthentication().getName();
        String methodName =joinPoint.getSignature().getName();
        log.info("[AUDIT LOG] Tài khoản {} đã gọi hàm {} vào lúc {}.",Username, methodName, LocalDateTime.now());
    }
}
