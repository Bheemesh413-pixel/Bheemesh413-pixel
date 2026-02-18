package com.fintech.recharge.dto;

import com.fintech.recharge.entity.Recharge;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class RechargeResponse {

    private Long id;
    private Long userId;
    private String mobileNumber;
    private String operatorName;
    private String planName;
    private BigDecimal amount;
    private String status;
    private String transactionId;
    private LocalDateTime createdAt;

    public RechargeResponse(Recharge recharge) {
        this.id = recharge.getId();
        this.userId = recharge.getUserId();
        this.mobileNumber = recharge.getMobileNumber();
        this.operatorName = recharge.getOperator().getName();
        this.planName = recharge.getPlan() != null ? recharge.getPlan().getPlanName() : "Custom";
        this.amount = recharge.getAmount();
        this.status = recharge.getStatus().name();
        this.transactionId = recharge.getTransactionId();
        this.createdAt = recharge.getCreatedAt();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getMobileNumber() { return mobileNumber; }
    public void setMobileNumber(String mobileNumber) { this.mobileNumber = mobileNumber; }
    public String getOperatorName() { return operatorName; }
    public void setOperatorName(String operatorName) { this.operatorName = operatorName; }
    public String getPlanName() { return planName; }
    public void setPlanName(String planName) { this.planName = planName; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
