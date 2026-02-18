package com.fintech.ai.service;

import com.fintech.ai.dto.RecommendationRequest;
import com.fintech.ai.dto.RecommendationResponse;
import org.springframework.ai.chat.ChatClient;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class RecommendationService {

    private static final String SYSTEM_PROMPT = """
            You are a smart recommendation engine for a fintech app.
            Based on user preferences and category, provide personalized recommendations.
            Categories include: RECHARGE_PLANS, GIFT_CARDS, MOVIES, OFFERS.
            
            Respond with a numbered list of 5 recommendations, each on a new line.
            After the list, provide a brief summary starting with "SUMMARY:".
            """;

    private final ChatClient chatClient;

    public RecommendationService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public RecommendationResponse getRecommendations(RecommendationRequest request) {
        String userPrompt = String.format(
                "Provide recommendations for:\n" +
                "User ID: %d\n" +
                "Category: %s\n" +
                "Preferences: %s",
                request.getUserId(),
                request.getCategory() != null ? request.getCategory() : "GENERAL",
                request.getPreferences() != null ? request.getPreferences() : "No specific preferences"
        );

        Prompt prompt = new Prompt(List.of(
                new SystemMessage(SYSTEM_PROMPT),
                new UserMessage(userPrompt)
        ));

        String response = chatClient.call(prompt)
                .getResult()
                .getOutput()
                .getContent();

        return parseRecommendations(response);
    }

    public RecommendationResponse getMovieRecommendations(Long userId, String genre, String language) {
        String userPrompt = String.format(
                "Recommend 5 movies for a user who likes:\n" +
                "Genre: %s\n" +
                "Language: %s\n" +
                "Provide movie titles with brief descriptions.",
                genre != null ? genre : "Any",
                language != null ? language : "Any"
        );

        Prompt prompt = new Prompt(List.of(
                new SystemMessage(SYSTEM_PROMPT),
                new UserMessage(userPrompt)
        ));

        String response = chatClient.call(prompt)
                .getResult()
                .getOutput()
                .getContent();

        return parseRecommendations(response);
    }

    public RecommendationResponse getRechargePlanRecommendations(String operator, String usage) {
        String userPrompt = String.format(
                "Recommend the best mobile recharge plans for:\n" +
                "Operator: %s\n" +
                "Usage Pattern: %s\n" +
                "Provide plan suggestions with data, validity, and price details.",
                operator != null ? operator : "Any",
                usage != null ? usage : "Average usage"
        );

        Prompt prompt = new Prompt(List.of(
                new SystemMessage(SYSTEM_PROMPT),
                new UserMessage(userPrompt)
        ));

        String response = chatClient.call(prompt)
                .getResult()
                .getOutput()
                .getContent();

        return parseRecommendations(response);
    }

    private RecommendationResponse parseRecommendations(String response) {
        String summary = "";
        List<String> recommendations;

        int summaryIndex = response.indexOf("SUMMARY:");
        if (summaryIndex != -1) {
            summary = response.substring(summaryIndex + 8).trim();
            String recPart = response.substring(0, summaryIndex).trim();
            recommendations = Arrays.asList(recPart.split("\n"));
        } else {
            recommendations = Arrays.asList(response.split("\n"));
            summary = "Personalized recommendations based on your preferences.";
        }

        recommendations = recommendations.stream()
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();

        return new RecommendationResponse(recommendations, summary);
    }
}
