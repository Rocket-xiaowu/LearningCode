package com.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@Aspect
public class myAdvice {
    @Pointcut("execution(void com.dao.BookDao.update())")
    private void pt(){}

    @Before("pt()")
    public void method(){
        System.out.println("before...");
    }

    @After("pt()")
    public void method2(){
        System.out.println("after...");
    }

//    环绕中间必须要有原始方法的调用，使用ProceedingJoinPoint参数
//    原始方法有返回值时必须要返回，只是返回值时Object
    @Around("pt()")
    public Object method3(ProceedingJoinPoint pjp) throws Throwable {
        Object[] args = pjp.getArgs();
        System.out.println(Arrays.toString(args));

        Signature signature = pjp.getSignature();
        String name = signature.getName();
        Class<? extends Signature> aClass = signature.getClass();

        System.out.println( name+ aClass);

        System.out.println("around before...");

        Object proceed = pjp.proceed();

        System.out.println("around after...");

        return proceed;
    }
}
