package com.fintech.wallet.dto;

import com.fintech.wallet.entity.Wallet;
import java.math.BigDecimal;

public class WalletResponse {

    private Long id;
    private Long userId;
    private BigDecimal balance;
    private String currency;

    public WalletResponse(Wallet wallet) {
        this.id = wallet.getId();
        this.userId = wallet.getUserId();
        this.balance = wallet.getBalance();
        this.currency = wallet.getCurrency();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
}
