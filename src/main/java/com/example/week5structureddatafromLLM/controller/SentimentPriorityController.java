package com.example.week5structureddatafromLLM.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.week5structureddatafromLLM.model.SentimentPriorityModel.FeedbackAnalysis;

@RestController
public class SentimentPriorityController {

    private final ChatClient openaiChatClient;
    private final ChatClient ollamaChatClient;

    @Value("classpath:/prompts/sentiment-priority.st")
    private Resource sentimentPriorityPromptResource;

    public SentimentPriorityController(@Qualifier("openaiChatClient") ChatClient openaiChatClient,
            @Qualifier("ollamaChatClient") ChatClient ollamaChatClient) {
        this.openaiChatClient = openaiChatClient;
        this.ollamaChatClient = ollamaChatClient;
    }

    @GetMapping("/openai/sentiment-priority")
    public FeedbackAnalysis analyzeFeedbackOpenAI(
            @RequestParam(value = "feedback", defaultValue = "Your product is amazing! It solved all my problems.") String feedback) {

        System.out.println("OpenAI - Analyzing feedback: " + feedback);

        BeanOutputConverter<FeedbackAnalysis> converter = new BeanOutputConverter<>(FeedbackAnalysis.class);

        return openaiChatClient.prompt()
                .user(u -> u.text(sentimentPriorityPromptResource)
                        .param("feedback", feedback)
                        .param("format", converter.getFormat()))
                .call()
                .entity(converter);
    }

    @GetMapping("/ollama/sentiment-priority")
    public FeedbackAnalysis analyzeFeedbackOllama(
            @RequestParam(value = "feedback", defaultValue = "Your product is amazing! It solved all my problems.") String feedback) {

        System.out.println("Ollama - Analyzing feedback: " + feedback);

        BeanOutputConverter<FeedbackAnalysis> converter = new BeanOutputConverter<>(FeedbackAnalysis.class);

        return ollamaChatClient.prompt()
                .user(u -> u.text(sentimentPriorityPromptResource)
                        .param("feedback", feedback)
                        .param("format", converter.getFormat()))
                .call()
                .entity(converter);
    }

}
