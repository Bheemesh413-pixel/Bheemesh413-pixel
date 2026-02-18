package com.fintech.giftcard.repository;

import com.fintech.giftcard.entity.GiftCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GiftCardRepository extends JpaRepository<GiftCard, Long> {
    List<GiftCard> findByActiveTrue();
    List<GiftCard> findByCategoryAndActiveTrue(String category);
    List<GiftCard> findByBrandNameContainingIgnoreCaseAndActiveTrue(String brandName);
}
