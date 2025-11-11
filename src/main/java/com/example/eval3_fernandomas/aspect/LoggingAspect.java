package com.example.eval3_fernandomas.aspect;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* com.example.eval3_fernandomas.service.*.*(..))")
    public void beforeService(JoinPoint jp){
        logger.info("Antes de ejecutar: {}.{}() with args = {}", jp.getSignature().getDeclaringTypeName(),
                jp.getSignature().getName(), jp.getArgs());
    }

    @AfterReturning(pointcut = "execution(* com.example.eval3_fernandomas.service.*.*(..))", returning = "result")
    public void afterReturningService(JoinPoint jp, Object result){
        logger.info("Después de ejecutar: {}.{}() -> resultado = {}", jp.getSignature().getDeclaringTypeName(),
                jp.getSignature().getName(), result);
    }

    @AfterThrowing(pointcut = "execution(* com.example.eval3_fernandomas..*(..))", throwing = "ex")
    public void afterThrowing(JoinPoint jp, Throwable ex){
        logger.error("Excepción en {}.{}() : {}", jp.getSignature().getDeclaringTypeName(),
                jp.getSignature().getName(), ex.getMessage());
    }
}
