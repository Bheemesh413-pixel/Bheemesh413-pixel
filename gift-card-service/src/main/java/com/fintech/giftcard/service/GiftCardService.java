package com.fintech.giftcard.service;

import com.fintech.giftcard.dto.*;
import com.fintech.giftcard.entity.GiftCard;
import com.fintech.giftcard.entity.GiftCardPurchase;
import com.fintech.giftcard.entity.GiftCardPurchase.PurchaseType;
import com.fintech.giftcard.repository.GiftCardPurchaseRepository;
import com.fintech.giftcard.repository.GiftCardRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class GiftCardService {

    private final GiftCardRepository giftCardRepository;
    private final GiftCardPurchaseRepository purchaseRepository;

    public GiftCardService(GiftCardRepository giftCardRepository,
                           GiftCardPurchaseRepository purchaseRepository) {
        this.giftCardRepository = giftCardRepository;
        this.purchaseRepository = purchaseRepository;
    }

    public List<GiftCard> getAllGiftCards() {
        return giftCardRepository.findByActiveTrue();
    }

    public List<GiftCard> getGiftCardsByCategory(String category) {
        return giftCardRepository.findByCategoryAndActiveTrue(category);
    }

    public List<GiftCard> searchGiftCards(String brandName) {
        return giftCardRepository.findByBrandNameContainingIgnoreCaseAndActiveTrue(brandName);
    }

    @Transactional
    public GiftCardPurchaseResponse buyGiftCard(BuyGiftCardRequest request) {
        GiftCard giftCard = giftCardRepository.findById(request.getGiftCardId())
                .orElseThrow(() -> new RuntimeException("Gift card not found"));

        if (giftCard.getStockQuantity() <= 0) {
            throw new RuntimeException("Gift card out of stock");
        }

        giftCard.setStockQuantity(giftCard.getStockQuantity() - 1);
        giftCardRepository.save(giftCard);

        GiftCardPurchase purchase = new GiftCardPurchase();
        purchase.setUserId(request.getUserId());
        purchase.setGiftCard(giftCard);
        purchase.setPricePaid(giftCard.getSellingPrice());
        purchase.setRedeemCode(generateRedeemCode());
        purchase.setPurchaseType(PurchaseType.BUY);
        purchase.setRecipientEmail(request.getRecipientEmail());
        purchase.setTransactionRef(UUID.randomUUID().toString());
        purchase.setExpiresAt(LocalDateTime.now().plusMonths(giftCard.getValidityMonths()));
        purchase = purchaseRepository.save(purchase);

        return new GiftCardPurchaseResponse(purchase);
    }

    @Transactional
    public GiftCardPurchaseResponse sellGiftCard(SellGiftCardRequest request) {
        GiftCard giftCard = new GiftCard();
        giftCard.setBrandName(request.getBrandName());
        giftCard.setCategory(request.getCategory() != null ? request.getCategory() : "General");
        giftCard.setDenomination(request.getDenomination());
        giftCard.setSellingPrice(request.getSellingPrice());
        giftCard.setStockQuantity(1);
        giftCard = giftCardRepository.save(giftCard);

        GiftCardPurchase purchase = new GiftCardPurchase();
        purchase.setUserId(request.getUserId());
        purchase.setGiftCard(giftCard);
        purchase.setPricePaid(request.getSellingPrice());
        purchase.setRedeemCode(request.getRedeemCode());
        purchase.setPurchaseType(PurchaseType.SELL);
        purchase.setTransactionRef(UUID.randomUUID().toString());
        purchase.setExpiresAt(LocalDateTime.now().plusMonths(12));
        purchase = purchaseRepository.save(purchase);

        return new GiftCardPurchaseResponse(purchase);
    }

    public GiftCardPurchaseResponse redeemGiftCard(String redeemCode) {
        GiftCardPurchase purchase = purchaseRepository.findByRedeemCode(redeemCode)
                .orElseThrow(() -> new RuntimeException("Invalid redeem code"));

        if (purchase.getStatus() != GiftCardPurchase.PurchaseStatus.ACTIVE) {
            throw new RuntimeException("Gift card is " + purchase.getStatus().name().toLowerCase());
        }

        if (purchase.getExpiresAt() != null && purchase.getExpiresAt().isBefore(LocalDateTime.now())) {
            purchase.setStatus(GiftCardPurchase.PurchaseStatus.EXPIRED);
            purchaseRepository.save(purchase);
            throw new RuntimeException("Gift card has expired");
        }

        purchase.setStatus(GiftCardPurchase.PurchaseStatus.REDEEMED);
        purchase = purchaseRepository.save(purchase);
        return new GiftCardPurchaseResponse(purchase);
    }

    public List<GiftCardPurchaseResponse> getUserPurchases(Long userId) {
        return purchaseRepository.findByUserIdOrderByPurchasedAtDesc(userId)
                .stream()
                .map(GiftCardPurchaseResponse::new)
                .collect(Collectors.toList());
    }

    private String generateRedeemCode() {
        return "GC-" + UUID.randomUUID().toString().substring(0, 12).toUpperCase();
    }
}
