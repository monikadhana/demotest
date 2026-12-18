package com.practice.demo.dto;

import com.practice.demo.entity.User;
import com.practice.demo.enums.WalletStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class WalletResponse {
    private Long walletId;
    private User user;
    private BigDecimal balance;
    private WalletStatus walletStatus;
}
