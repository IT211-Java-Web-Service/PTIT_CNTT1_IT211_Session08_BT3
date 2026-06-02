package com.rk.bt3.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RefundRequest {

    @NotBlank(message = "Transaction code must not be blank")
    @Pattern(
            regexp = "^[A-Z0-9]{3,20}$",
            message = "Transaction code only accepts uppercase letters and numbers, length 3-20"
    )
    private String transactionCode;

    @Positive(message = "Amount must be greater than 0")
    private Double amount;
}
