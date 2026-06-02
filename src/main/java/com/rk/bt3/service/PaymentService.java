package com.rk.bt3.service;

import com.rk.bt3.dto.TransactionResponse;

public interface PaymentService {

    TransactionResponse processDomesticPayment(
            Double amount,
            String currency
    );

    TransactionResponse processInternationalPayment(
            Double amount,
            String currency,
            String otp
    );

    TransactionResponse processRefund(
            String transactionCode,
            Double amount,
            String role
    );
}
