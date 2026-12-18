package com.practice.demo.dto;

import com.practice.demo.entity.Wallets;
import com.practice.demo.enums.TransactionStatus;
import com.practice.demo.enums.TransactionType;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class TransactionResponse {
    private Long transactionId;
    private Wallets toWalletId;
    private BigDecimal amount;
    private TransactionType transactionType;
    private TransactionStatus transactionStatus;
}
