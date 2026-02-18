package com.fintech.transfer.controller;

import com.fintech.transfer.dto.TransferRequest;
import com.fintech.transfer.dto.TransferResponse;
import com.fintech.transfer.service.TransferService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transfers")
public class TransferController {

    private final TransferService transferService;

    public TransferController(TransferService transferService) {
        this.transferService = transferService;
    }

    @PostMapping("/send")
    public ResponseEntity<TransferResponse> sendMoney(@Valid @RequestBody TransferRequest request) {
        return ResponseEntity.ok(transferService.initiateTransfer(request));
    }

    @GetMapping("/ref/{transactionRef}")
    public ResponseEntity<TransferResponse> getByRef(@PathVariable String transactionRef) {
        return ResponseEntity.ok(transferService.getTransferByRef(transactionRef));
    }

    @GetMapping("/sent/{userId}")
    public ResponseEntity<List<TransferResponse>> getSent(@PathVariable Long userId) {
        return ResponseEntity.ok(transferService.getSentTransfers(userId));
    }

    @GetMapping("/received/{userId}")
    public ResponseEntity<List<TransferResponse>> getReceived(@PathVariable Long userId) {
        return ResponseEntity.ok(transferService.getReceivedTransfers(userId));
    }
}
