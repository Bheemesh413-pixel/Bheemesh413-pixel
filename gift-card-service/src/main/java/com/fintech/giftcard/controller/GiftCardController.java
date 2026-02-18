package com.fintech.giftcard.controller;

import com.fintech.giftcard.dto.*;
import com.fintech.giftcard.entity.GiftCard;
import com.fintech.giftcard.service.GiftCardService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gift-cards")
public class GiftCardController {

    private final GiftCardService giftCardService;

    public GiftCardController(GiftCardService giftCardService) {
        this.giftCardService = giftCardService;
    }

    @GetMapping
    public ResponseEntity<List<GiftCard>> getAllGiftCards() {
        return ResponseEntity.ok(giftCardService.getAllGiftCards());
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<GiftCard>> getByCategory(@PathVariable String category) {
        return ResponseEntity.ok(giftCardService.getGiftCardsByCategory(category));
    }

    @GetMapping("/search")
    public ResponseEntity<List<GiftCard>> search(@RequestParam String brand) {
        return ResponseEntity.ok(giftCardService.searchGiftCards(brand));
    }

    @PostMapping("/buy")
    public ResponseEntity<GiftCardPurchaseResponse> buyGiftCard(@Valid @RequestBody BuyGiftCardRequest request) {
        return ResponseEntity.ok(giftCardService.buyGiftCard(request));
    }

    @PostMapping("/sell")
    public ResponseEntity<GiftCardPurchaseResponse> sellGiftCard(@Valid @RequestBody SellGiftCardRequest request) {
        return ResponseEntity.ok(giftCardService.sellGiftCard(request));
    }

    @PostMapping("/redeem/{redeemCode}")
    public ResponseEntity<GiftCardPurchaseResponse> redeemGiftCard(@PathVariable String redeemCode) {
        return ResponseEntity.ok(giftCardService.redeemGiftCard(redeemCode));
    }

    @GetMapping("/purchases/{userId}")
    public ResponseEntity<List<GiftCardPurchaseResponse>> getUserPurchases(@PathVariable Long userId) {
        return ResponseEntity.ok(giftCardService.getUserPurchases(userId));
    }
}
