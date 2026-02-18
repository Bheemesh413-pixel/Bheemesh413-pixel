package com.fintech.ai.service;

import com.fintech.ai.dto.FraudDetectionRequest;
import com.fintech.ai.dto.FraudDetectionResponse;
import org.springframework.ai.chat.ChatClient;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FraudDetectionService {

    private static final String SYSTEM_PROMPT = """
            You are a fraud detection AI for a fintech application.
            Analyze transaction details and provide:
            1. Whether the transaction appears fraudulent (true/false)
            2. A risk score from 0.0 (safe) to 1.0 (highly suspicious)
            3. Brief analysis explaining your reasoning
            4. A recommendation (ALLOW, FLAG_FOR_REVIEW, or BLOCK)
            
            Respond in this exact format:
            FRAUDULENT: true/false
            RISK_SCORE: 0.0-1.0
            ANALYSIS: your analysis here
            RECOMMENDATION: ALLOW/FLAG_FOR_REVIEW/BLOCK
            """;

    private final ChatClient chatClient;

    public FraudDetectionService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public FraudDetectionResponse analyzeTransaction(FraudDetectionRequest request) {
        String userPrompt = String.format(
                "Analyze this transaction for fraud:\n" +
                "User ID: %d\n" +
                "Amount: %s\n" +
                "Transaction Type: %s\n" +
                "Sender Location: %s\n" +
                "Receiver Location: %s\n" +
                "Device Info: %s",
                request.getUserId(),
                request.getAmount(),
                request.getTransactionType(),
                request.getSenderLocation(),
                request.getReceiverLocation(),
                request.getDeviceInfo()
        );

        Prompt prompt = new Prompt(List.of(
                new SystemMessage(SYSTEM_PROMPT),
                new UserMessage(userPrompt)
        ));

        String response = chatClient.call(prompt)
                .getResult()
                .getOutput()
                .getContent();

        return parseResponse(response);
    }

    private FraudDetectionResponse parseResponse(String response) {
        boolean fraudulent = false;
        double riskScore = 0.0;
        String analysis = "";
        String recommendation = "ALLOW";

        String[] lines = response.split("\n");
        for (String line : lines) {
            String trimmed = line.trim();
            if (trimmed.startsWith("FRAUDULENT:")) {
                fraudulent = trimmed.substring(11).trim().equalsIgnoreCase("true");
            } else if (trimmed.startsWith("RISK_SCORE:")) {
                try {
                    riskScore = Double.parseDouble(trimmed.substring(11).trim());
                } catch (NumberFormatException e) {
                    riskScore = 0.5;
                }
            } else if (trimmed.startsWith("ANALYSIS:")) {
                analysis = trimmed.substring(9).trim();
            } else if (trimmed.startsWith("RECOMMENDATION:")) {
                recommendation = trimmed.substring(15).trim();
            }
        }

        return new FraudDetectionResponse(fraudulent, riskScore, analysis, recommendation);
    }
}
