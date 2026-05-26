package com.example.it211_ss10_ls3.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class PerformanceAspect {

    @Around("execution(* com.example.it211_ss10_ls3.service.InventoryService.*(..))")
    public Object measure(ProceedingJoinPoint joinPoint) throws Throwable {

        long start = System.currentTimeMillis();

        try {

            Object result = joinPoint.proceed();

            long time = System.currentTimeMillis() - start;

            log.info("Hàm {} chạy mất {} ms",
                    joinPoint.getSignature().getName(),
                    time);

            if (time > 500) {
                log.warn("[Performance Alert] Hàm {} quá chậm ({} ms)",
                        joinPoint.getSignature().getName(),
                        time);
            }

            return result;

        } catch (IllegalArgumentException e) {

            log.warn("Lỗi nghiệp vụ: {}", e.getMessage());

            throw e;

        } catch (Exception e) {

            log.error("Lỗi hệ thống", e);

            throw e;
        }
    }
}