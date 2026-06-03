package org.example.b3.Aspect;



import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    @Around("execution(* org.example.b3.service.InventoryService.*(..))")
    public Object measureTime(ProceedingJoinPoint joinPoint)
            throws Throwable {

        long start = System.currentTimeMillis();

        try {

            Object result = joinPoint.proceed();

            long end = System.currentTimeMillis();

            long time = end - start;

            log.info(
                    "Hàm {} chạy mất {} ms",
                    joinPoint.getSignature().getName(),
                    time
            );

            if (time > 500) {

                log.warn(
                        "[Performance Alert] Hàm {} quá chậm ({} ms)",
                        joinPoint.getSignature().getName(),
                        time
                );
            }

            return result;

        } catch (IllegalArgumentException e) {

            log.warn(
                    "Business Error in {} : {}",
                    joinPoint.getSignature().getName(),
                    e.getMessage()
            );

            throw e;

        } catch (Exception e) {

            log.error(
                    "System Error in {}",
                    joinPoint.getSignature().getName(),
                    e
            );

            throw e;
        }
    }
}
