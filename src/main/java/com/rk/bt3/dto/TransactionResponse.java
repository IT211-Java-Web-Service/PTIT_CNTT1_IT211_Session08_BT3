package com.rk.bt3.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionResponse {

    private Long id;

    private String transactionCode;

    private Double amount;

    private String currency;

    private String type;
}
