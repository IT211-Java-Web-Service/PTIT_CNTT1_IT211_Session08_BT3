package com.rk.bt3.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentRequest {

    @Positive(message = "Amount must be greater than 0")
    private Double amount;

    @NotBlank(message = "Currency must not be blank")
    private String currency;
}
