package com.fintech.transfer.service;

import com.fintech.transfer.dto.TransferRequest;
import com.fintech.transfer.dto.TransferResponse;
import com.fintech.transfer.entity.MoneyTransfer;
import com.fintech.transfer.entity.MoneyTransfer.TransferStatus;
import com.fintech.transfer.entity.MoneyTransfer.TransferType;
import com.fintech.transfer.repository.MoneyTransferRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TransferService {

    private final MoneyTransferRepository transferRepository;

    public TransferService(MoneyTransferRepository transferRepository) {
        this.transferRepository = transferRepository;
    }

    @Transactional
    public TransferResponse initiateTransfer(TransferRequest request) {
        if (request.getSenderUserId().equals(request.getReceiverUserId())) {
            throw new RuntimeException("Cannot transfer to yourself");
        }

        MoneyTransfer transfer = new MoneyTransfer();
        transfer.setSenderUserId(request.getSenderUserId());
        transfer.setReceiverUserId(request.getReceiverUserId());
        transfer.setAmount(request.getAmount());
        transfer.setTransferType(TransferType.valueOf(request.getTransferType().toUpperCase()));
        transfer.setDescription(request.getDescription());
        transfer.setTransactionRef(UUID.randomUUID().toString());
        transfer.setSenderPhone(request.getSenderPhone());
        transfer.setReceiverPhone(request.getReceiverPhone());
        transfer.setBankAccountNumber(request.getBankAccountNumber());
        transfer.setIfscCode(request.getIfscCode());
        transfer.setStatus(TransferStatus.SUCCESS);
        transfer.setCompletedAt(LocalDateTime.now());
        transfer = transferRepository.save(transfer);

        return new TransferResponse(transfer);
    }

    public TransferResponse getTransferByRef(String transactionRef) {
        MoneyTransfer transfer = transferRepository.findByTransactionRef(transactionRef)
                .orElseThrow(() -> new RuntimeException("Transfer not found"));
        return new TransferResponse(transfer);
    }

    public List<TransferResponse> getSentTransfers(Long userId) {
        return transferRepository.findBySenderUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(TransferResponse::new)
                .collect(Collectors.toList());
    }

    public List<TransferResponse> getReceivedTransfers(Long userId) {
        return transferRepository.findByReceiverUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(TransferResponse::new)
                .collect(Collectors.toList());
    }
}
