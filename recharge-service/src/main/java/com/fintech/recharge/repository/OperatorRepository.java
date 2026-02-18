package com.fintech.recharge.repository;

import com.fintech.recharge.entity.Operator;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OperatorRepository extends JpaRepository<Operator, Long> {
    List<Operator> findByType(Operator.OperatorType type);
    List<Operator> findByActiveTrue();
}
