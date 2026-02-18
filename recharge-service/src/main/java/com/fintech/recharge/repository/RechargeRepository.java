package com.fintech.recharge.repository;

import com.fintech.recharge.entity.Recharge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RechargeRepository extends JpaRepository<Recharge, Long> {
    List<Recharge> findByUserIdOrderByCreatedAtDesc(Long userId);
    List<Recharge> findByMobileNumber(String mobileNumber);
}
