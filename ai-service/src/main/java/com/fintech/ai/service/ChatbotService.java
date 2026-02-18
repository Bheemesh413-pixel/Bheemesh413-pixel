package com.fintech.ai.service;

import com.fintech.ai.dto.ChatRequest;
import com.fintech.ai.dto.ChatResponse;
import org.springframework.ai.chat.ChatClient;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatbotService {

    private static final String SYSTEM_PROMPT = """
            You are a helpful fintech assistant for a PhonePe-like digital payments app.
            You help users with:
            - Mobile recharge queries and plan recommendations
            - Money transfer assistance
            - Gift card purchases and redemptions
            - Movie ticket booking help
            - General account and wallet queries
            - Transaction history inquiries
            Be concise, helpful, and professional. Always prioritize user safety for financial transactions.
            """;

    private final ChatClient chatClient;

    public ChatbotService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public ChatResponse chat(ChatRequest request) {
        String userMessage = request.getMessage();
        if (request.getContext() != null) {
            userMessage = "Context: " + request.getContext() + "\n\nUser: " + userMessage;
        }

        Prompt prompt = new Prompt(List.of(
                new SystemMessage(SYSTEM_PROMPT),
                new UserMessage(userMessage)
        ));

        String response = chatClient.call(prompt)
                .getResult()
                .getOutput()
                .getContent();

        String intent = detectIntent(request.getMessage());
        return new ChatResponse(response, intent);
    }

    private String detectIntent(String message) {
        String lower = message.toLowerCase();
        if (lower.contains("recharge") || lower.contains("mobile") || lower.contains("prepaid")) {
            return "RECHARGE";
        } else if (lower.contains("transfer") || lower.contains("send money") || lower.contains("pay")) {
            return "TRANSFER";
        } else if (lower.contains("gift card") || lower.contains("gift") || lower.contains("voucher")) {
            return "GIFT_CARD";
        } else if (lower.contains("movie") || lower.contains("ticket") || lower.contains("book")) {
            return "MOVIE_TICKET";
        } else if (lower.contains("balance") || lower.contains("wallet") || lower.contains("account")) {
            return "WALLET";
        }
        return "GENERAL";
    }
}
