package com.fintech.giftcard.dto;

import jakarta.validation.constraints.NotNull;

public class BuyGiftCardRequest {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Gift card ID is required")
    private Long giftCardId;

    private String recipientEmail;

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public Long getGiftCardId() { return giftCardId; }
    public void setGiftCardId(Long giftCardId) { this.giftCardId = giftCardId; }
    public String getRecipientEmail() { return recipientEmail; }
    public void setRecipientEmail(String recipientEmail) { this.recipientEmail = recipientEmail; }
}
