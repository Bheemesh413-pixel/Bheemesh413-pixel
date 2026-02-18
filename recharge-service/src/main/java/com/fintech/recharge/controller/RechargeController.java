package com.fintech.recharge.controller;

import com.fintech.recharge.dto.RechargeRequest;
import com.fintech.recharge.dto.RechargeResponse;
import com.fintech.recharge.entity.Operator;
import com.fintech.recharge.entity.RechargePlan;
import com.fintech.recharge.service.RechargeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recharges")
public class RechargeController {

    private final RechargeService rechargeService;

    public RechargeController(RechargeService rechargeService) {
        this.rechargeService = rechargeService;
    }

    @GetMapping("/operators")
    public ResponseEntity<List<Operator>> getOperators() {
        return ResponseEntity.ok(rechargeService.getActiveOperators());
    }

    @GetMapping("/operators/{type}")
    public ResponseEntity<List<Operator>> getOperatorsByType(@PathVariable String type) {
        return ResponseEntity.ok(rechargeService.getOperatorsByType(type));
    }

    @GetMapping("/plans/{operatorId}")
    public ResponseEntity<List<RechargePlan>> getPlans(@PathVariable Long operatorId) {
        return ResponseEntity.ok(rechargeService.getPlansByOperator(operatorId));
    }

    @PostMapping("/process")
    public ResponseEntity<RechargeResponse> processRecharge(@Valid @RequestBody RechargeRequest request) {
        return ResponseEntity.ok(rechargeService.processRecharge(request));
    }

    @GetMapping("/history/{userId}")
    public ResponseEntity<List<RechargeResponse>> getHistory(@PathVariable Long userId) {
        return ResponseEntity.ok(rechargeService.getRechargeHistory(userId));
    }
}
