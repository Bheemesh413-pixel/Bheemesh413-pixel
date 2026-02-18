package com.fintech.giftcard.repository;

import com.fintech.giftcard.entity.GiftCardPurchase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GiftCardPurchaseRepository extends JpaRepository<GiftCardPurchase, Long> {
    List<GiftCardPurchase> findByUserIdOrderByPurchasedAtDesc(Long userId);
    Optional<GiftCardPurchase> findByRedeemCode(String redeemCode);
    List<GiftCardPurchase> findByUserIdAndPurchaseType(Long userId, GiftCardPurchase.PurchaseType purchaseType);
}
