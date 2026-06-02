package com.rk.bt3.controller;

import com.rk.bt3.dto.PaymentRequest;
import com.rk.bt3.dto.RefundRequest;
import com.rk.bt3.dto.TransactionResponse;
import com.rk.bt3.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/domestic")
    public TransactionResponse processDomesticPayment(
            @Valid @RequestBody PaymentRequest request
    ) {

        return paymentService.processDomesticPayment(
                request.getAmount(),
                request.getCurrency()
        );
    }

    @PostMapping("/international")
    public TransactionResponse processInternationalPayment(
            @RequestHeader("X-OTP") String otp,
            @Valid @RequestBody PaymentRequest request
    ) {

        return paymentService.processInternationalPayment(
                request.getAmount(),
                request.getCurrency(),
                otp
        );
    }

    @PostMapping("/refund")
    public TransactionResponse processRefund(
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody RefundRequest request
    ) {

        return paymentService.processRefund(
                request.getTransactionCode(),
                request.getAmount(),
                role
        );
    }
}
