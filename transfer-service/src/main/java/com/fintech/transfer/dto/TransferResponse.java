package com.fintech.transfer.dto;

import com.fintech.transfer.entity.MoneyTransfer;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransferResponse {

    private Long id;
    private Long senderUserId;
    private Long receiverUserId;
    private BigDecimal amount;
    private String transferType;
    private String status;
    private String description;
    private String transactionRef;
    private LocalDateTime createdAt;
    private LocalDateTime completedAt;

    public TransferResponse(MoneyTransfer transfer) {
        this.id = transfer.getId();
        this.senderUserId = transfer.getSenderUserId();
        this.receiverUserId = transfer.getReceiverUserId();
        this.amount = transfer.getAmount();
        this.transferType = transfer.getTransferType().name();
        this.status = transfer.getStatus().name();
        this.description = transfer.getDescription();
        this.transactionRef = transfer.getTransactionRef();
        this.createdAt = transfer.getCreatedAt();
        this.completedAt = transfer.getCompletedAt();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getSenderUserId() { return senderUserId; }
    public void setSenderUserId(Long senderUserId) { this.senderUserId = senderUserId; }
    public Long getReceiverUserId() { return receiverUserId; }
    public void setReceiverUserId(Long receiverUserId) { this.receiverUserId = receiverUserId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getTransferType() { return transferType; }
    public void setTransferType(String transferType) { this.transferType = transferType; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getTransactionRef() { return transactionRef; }
    public void setTransactionRef(String transactionRef) { this.transactionRef = transactionRef; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }
}
