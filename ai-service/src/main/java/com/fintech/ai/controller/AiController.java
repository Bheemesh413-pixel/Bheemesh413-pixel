package com.fintech.ai.controller;

import com.fintech.ai.dto.*;
import com.fintech.ai.service.ChatbotService;
import com.fintech.ai.service.FraudDetectionService;
import com.fintech.ai.service.RecommendationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final ChatbotService chatbotService;
    private final FraudDetectionService fraudDetectionService;
    private final RecommendationService recommendationService;

    public AiController(ChatbotService chatbotService, FraudDetectionService fraudDetectionService,
                        RecommendationService recommendationService) {
        this.chatbotService = chatbotService;
        this.fraudDetectionService = fraudDetectionService;
        this.recommendationService = recommendationService;
    }

    @PostMapping("/chat")
    public ResponseEntity<ChatResponse> chat(@Valid @RequestBody ChatRequest request) {
        return ResponseEntity.ok(chatbotService.chat(request));
    }

    @PostMapping("/fraud-detection")
    public ResponseEntity<FraudDetectionResponse> detectFraud(@Valid @RequestBody FraudDetectionRequest request) {
        return ResponseEntity.ok(fraudDetectionService.analyzeTransaction(request));
    }

    @PostMapping("/recommendations")
    public ResponseEntity<RecommendationResponse> getRecommendations(@Valid @RequestBody RecommendationRequest request) {
        return ResponseEntity.ok(recommendationService.getRecommendations(request));
    }

    @GetMapping("/recommendations/movies")
    public ResponseEntity<RecommendationResponse> getMovieRecommendations(
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) String language) {
        return ResponseEntity.ok(recommendationService.getMovieRecommendations(
                userId != null ? userId : 0L, genre, language));
    }

    @GetMapping("/recommendations/recharge")
    public ResponseEntity<RecommendationResponse> getRechargeRecommendations(
            @RequestParam(required = false) String operator,
            @RequestParam(required = false) String usage) {
        return ResponseEntity.ok(recommendationService.getRechargePlanRecommendations(operator, usage));
    }
}
