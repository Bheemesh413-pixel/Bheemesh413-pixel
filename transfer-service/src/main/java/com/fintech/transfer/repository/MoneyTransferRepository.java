package com.fintech.transfer.repository;

import com.fintech.transfer.entity.MoneyTransfer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MoneyTransferRepository extends JpaRepository<MoneyTransfer, Long> {
    List<MoneyTransfer> findBySenderUserIdOrderByCreatedAtDesc(Long senderUserId);
    List<MoneyTransfer> findByReceiverUserIdOrderByCreatedAtDesc(Long receiverUserId);
    Optional<MoneyTransfer> findByTransactionRef(String transactionRef);
}
