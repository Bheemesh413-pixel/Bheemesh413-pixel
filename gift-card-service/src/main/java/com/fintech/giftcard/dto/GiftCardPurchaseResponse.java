package com.fintech.giftcard.dto;

import com.fintech.giftcard.entity.GiftCardPurchase;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class GiftCardPurchaseResponse {

    private Long id;
    private String brandName;
    private BigDecimal denomination;
    private BigDecimal pricePaid;
    private String redeemCode;
    private String status;
    private String purchaseType;
    private String recipientEmail;
    private String transactionRef;
    private LocalDateTime purchasedAt;
    private LocalDateTime expiresAt;

    public GiftCardPurchaseResponse(GiftCardPurchase purchase) {
        this.id = purchase.getId();
        this.brandName = purchase.getGiftCard().getBrandName();
        this.denomination = purchase.getGiftCard().getDenomination();
        this.pricePaid = purchase.getPricePaid();
        this.redeemCode = purchase.getRedeemCode();
        this.status = purchase.getStatus().name();
        this.purchaseType = purchase.getPurchaseType().name();
        this.recipientEmail = purchase.getRecipientEmail();
        this.transactionRef = purchase.getTransactionRef();
        this.purchasedAt = purchase.getPurchasedAt();
        this.expiresAt = purchase.getExpiresAt();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getBrandName() { return brandName; }
    public void setBrandName(String brandName) { this.brandName = brandName; }
    public BigDecimal getDenomination() { return denomination; }
    public void setDenomination(BigDecimal denomination) { this.denomination = denomination; }
    public BigDecimal getPricePaid() { return pricePaid; }
    public void setPricePaid(BigDecimal pricePaid) { this.pricePaid = pricePaid; }
    public String getRedeemCode() { return redeemCode; }
    public void setRedeemCode(String redeemCode) { this.redeemCode = redeemCode; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getPurchaseType() { return purchaseType; }
    public void setPurchaseType(String purchaseType) { this.purchaseType = purchaseType; }
    public String getRecipientEmail() { return recipientEmail; }
    public void setRecipientEmail(String recipientEmail) { this.recipientEmail = recipientEmail; }
    public String getTransactionRef() { return transactionRef; }
    public void setTransactionRef(String transactionRef) { this.transactionRef = transactionRef; }
    public LocalDateTime getPurchasedAt() { return purchasedAt; }
    public void setPurchasedAt(LocalDateTime purchasedAt) { this.purchasedAt = purchasedAt; }
    public LocalDateTime getExpiresAt() { return expiresAt; }
    public void setExpiresAt(LocalDateTime expiresAt) { this.expiresAt = expiresAt; }
}
