package com.fintech.ai.dto;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class FraudDetectionRequest {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Amount is required")
    private BigDecimal amount;

    private String transactionType;
    private String senderLocation;
    private String receiverLocation;
    private String deviceInfo;

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getTransactionType() { return transactionType; }
    public void setTransactionType(String transactionType) { this.transactionType = transactionType; }
    public String getSenderLocation() { return senderLocation; }
    public void setSenderLocation(String senderLocation) { this.senderLocation = senderLocation; }
    public String getReceiverLocation() { return receiverLocation; }
    public void setReceiverLocation(String receiverLocation) { this.receiverLocation = receiverLocation; }
    public String getDeviceInfo() { return deviceInfo; }
    public void setDeviceInfo(String deviceInfo) { this.deviceInfo = deviceInfo; }
}
