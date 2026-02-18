package com.fintech.recharge.service;

import com.fintech.recharge.dto.RechargeRequest;
import com.fintech.recharge.dto.RechargeResponse;
import com.fintech.recharge.entity.Operator;
import com.fintech.recharge.entity.Recharge;
import com.fintech.recharge.entity.RechargePlan;
import com.fintech.recharge.repository.OperatorRepository;
import com.fintech.recharge.repository.RechargePlanRepository;
import com.fintech.recharge.repository.RechargeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class RechargeService {

    private final RechargeRepository rechargeRepository;
    private final OperatorRepository operatorRepository;
    private final RechargePlanRepository rechargePlanRepository;

    public RechargeService(RechargeRepository rechargeRepository,
                           OperatorRepository operatorRepository,
                           RechargePlanRepository rechargePlanRepository) {
        this.rechargeRepository = rechargeRepository;
        this.operatorRepository = operatorRepository;
        this.rechargePlanRepository = rechargePlanRepository;
    }

    public List<Operator> getActiveOperators() {
        return operatorRepository.findByActiveTrue();
    }

    public List<Operator> getOperatorsByType(String type) {
        return operatorRepository.findByType(Operator.OperatorType.valueOf(type.toUpperCase()));
    }

    public List<RechargePlan> getPlansByOperator(Long operatorId) {
        return rechargePlanRepository.findByOperatorIdAndActiveTrue(operatorId);
    }

    @Transactional
    public RechargeResponse processRecharge(RechargeRequest request) {
        Operator operator = operatorRepository.findById(request.getOperatorId())
                .orElseThrow(() -> new RuntimeException("Operator not found"));

        RechargePlan plan = null;
        if (request.getPlanId() != null) {
            plan = rechargePlanRepository.findById(request.getPlanId())
                    .orElseThrow(() -> new RuntimeException("Plan not found"));
        }

        Recharge recharge = new Recharge();
        recharge.setUserId(request.getUserId());
        recharge.setMobileNumber(request.getMobileNumber());
        recharge.setOperator(operator);
        recharge.setPlan(plan);
        recharge.setAmount(request.getAmount());
        recharge.setTransactionId(UUID.randomUUID().toString());
        recharge.setStatus(Recharge.RechargeStatus.SUCCESS);
        recharge = rechargeRepository.save(recharge);

        return new RechargeResponse(recharge);
    }

    public List<RechargeResponse> getRechargeHistory(Long userId) {
        return rechargeRepository.findByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(RechargeResponse::new)
                .collect(Collectors.toList());
    }
}
