package com.rk.bt3.service;

import com.rk.bt3.annotation.RequireManagerApproval;
import com.rk.bt3.annotation.RequireOtp;
import com.rk.bt3.dto.TransactionResponse;
import com.rk.bt3.entity.Transaction;
import com.rk.bt3.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final TransactionRepository transactionRepository;

    @Override
    public TransactionResponse processDomesticPayment(
            Double amount,
            String currency
    ) {

        Transaction transaction = Transaction.builder()
                .transactionCode(generateTransactionCode())
                .amount(amount)
                .currency(currency)
                .type("DOMESTIC_PAYMENT")
                .build();

        Transaction savedTransaction = transactionRepository.save(transaction);

        return toResponse(savedTransaction);
    }

    @Override
    @RequireOtp
    public TransactionResponse processInternationalPayment(
            Double amount,
            String currency,
            String otp
    ) {

        Transaction transaction = Transaction.builder()
                .transactionCode(generateTransactionCode())
                .amount(amount)
                .currency(currency)
                .type("INTERNATIONAL_PAYMENT")
                .build();

        Transaction savedTransaction = transactionRepository.save(transaction);

        return toResponse(savedTransaction);
    }

    @Override
    @RequireManagerApproval
    public TransactionResponse processRefund(
            String transactionCode,
            Double amount,
            String role
    ) {

        Transaction originalTransaction = transactionRepository.findByTransactionCode(transactionCode)
                .orElseThrow(() -> new RuntimeException("Original transaction not found"));

        Transaction refundTransaction = Transaction.builder()
                .transactionCode(generateTransactionCode())
                .amount(amount)
                .currency(originalTransaction.getCurrency())
                .type("REFUND")
                .build();

        Transaction savedTransaction = transactionRepository.save(refundTransaction);

        return toResponse(savedTransaction);
    }

    private TransactionResponse toResponse(Transaction transaction) {

        return TransactionResponse.builder()
                .id(transaction.getId())
                .transactionCode(transaction.getTransactionCode())
                .amount(transaction.getAmount())
                .currency(transaction.getCurrency())
                .type(transaction.getType())
                .build();
    }

    private String generateTransactionCode() {

        return "TXN" + UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 10)
                .toUpperCase();
    }
}
