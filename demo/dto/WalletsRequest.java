package com.practice.demo.dto;

import com.practice.demo.entity.User;
import com.practice.demo.enums.WalletStatus;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class WalletsRequest {
    private User user;
    private BigDecimal balance;
    private WalletStatus walletStatus;
}
