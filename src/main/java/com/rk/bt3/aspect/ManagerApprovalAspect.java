package com.rk.bt3.aspect;

import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ManagerApprovalAspect {

    @Before("@annotation(com.rk.bt3.annotation.RequireManagerApproval) && args(transactionCode, amount, role)")
    public void checkManagerApproval(
            String transactionCode,
            Double amount,
            String role
    ) {

        if (!"MANAGER".equalsIgnoreCase(role)) {
            throw new SecurityException("Only MANAGER can approve refund");
        }
    }
}
