package com.fintech.recharge.repository;

import com.fintech.recharge.entity.RechargePlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RechargePlanRepository extends JpaRepository<RechargePlan, Long> {
    List<RechargePlan> findByOperatorIdAndActiveTrue(Long operatorId);
    List<RechargePlan> findByActiveTrue();
}
