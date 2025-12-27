package com.example.week5structureddatafromLLM.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.week5structureddatafromLLM.model.MovieInfoModel.MovieInfo;

@RestController
public class MovieController {

    private final ChatClient openaiChatClient;
    private final ChatClient ollamaChatClient;

    @Value("classpath:/prompts/movie.st")
    private Resource systemPromptResource;

    public MovieController(@Qualifier("openaiChatClient") ChatClient openaiChatClient,
            @Qualifier("ollamaChatClient") ChatClient ollamaChatClient) {
        this.openaiChatClient = openaiChatClient;
        this.ollamaChatClient = ollamaChatClient;
    }

    @GetMapping("/openai/movies")
    public MovieInfo getMovieInfo(
            @RequestParam(value = "title", defaultValue = "Rang De Basanti") String title) {

        System.out.println("Received title parameter: " + title);

        BeanOutputConverter<MovieInfo> converter = new BeanOutputConverter<>(MovieInfo.class);

        return openaiChatClient.prompt()
                .user(u -> u.text(systemPromptResource)
                        .param("title", title)
                        .param("format", converter.getFormat()))
                .call()
                .entity(converter);
    }

    @GetMapping("/ollama/movies")
    public MovieInfo getMovieInfoOllama(
            @RequestParam(value = "title", defaultValue = "Rang De Basanti") String title) {

        System.out.println("Received title parameter: " + title);

        BeanOutputConverter<MovieInfo> converter = new BeanOutputConverter<>(MovieInfo.class);

        return ollamaChatClient.prompt()
                .user(u -> u.text(systemPromptResource)
                        .param("title", title)
                        .param("format", converter.getFormat()))
                .call()
                .entity(converter);
    }
}
