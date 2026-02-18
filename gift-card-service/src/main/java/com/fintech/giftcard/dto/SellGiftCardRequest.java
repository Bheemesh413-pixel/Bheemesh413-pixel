package com.fintech.giftcard.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class SellGiftCardRequest {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotBlank(message = "Brand name is required")
    private String brandName;

    @NotNull(message = "Denomination is required")
    @DecimalMin(value = "1.00")
    private BigDecimal denomination;

    @NotNull(message = "Selling price is required")
    @DecimalMin(value = "1.00")
    private BigDecimal sellingPrice;

    @NotBlank(message = "Redeem code is required")
    private String redeemCode;

    private String category;

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getBrandName() { return brandName; }
    public void setBrandName(String brandName) { this.brandName = brandName; }
    public BigDecimal getDenomination() { return denomination; }
    public void setDenomination(BigDecimal denomination) { this.denomination = denomination; }
    public BigDecimal getSellingPrice() { return sellingPrice; }
    public void setSellingPrice(BigDecimal sellingPrice) { this.sellingPrice = sellingPrice; }
    public String getRedeemCode() { return redeemCode; }
    public void setRedeemCode(String redeemCode) { this.redeemCode = redeemCode; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}
