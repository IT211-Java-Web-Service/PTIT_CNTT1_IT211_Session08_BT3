package com.rk.bt3.aspect;

import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OtpSecurityAspect {

    private static final String VALID_OTP = "123456";

    @Before("@annotation(com.rk.bt3.annotation.RequireOtp) && args(amount, currency, otp)")
    public void checkOtp(
            Double amount,
            String currency,
            String otp
    ) {

        if (!VALID_OTP.equals(otp)) {
            throw new SecurityException("Invalid OTP");
        }
    }
}
