package com.example.week5structureddatafromLLM.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.week5structureddatafromLLM.model.ShoppingListModel.ShoppingList;

@RestController
public class ShoppingListController {

    private final ChatClient openaiChatClient;
    private final ChatClient ollamaChatClient;

    @Value("classpath:/prompts/shopping-list.st")
    private Resource shoppingListPromptResource;

    public ShoppingListController(@Qualifier("openaiChatClient") ChatClient openaiChatClient,
            @Qualifier("ollamaChatClient") ChatClient ollamaChatClient) {
        this.openaiChatClient = openaiChatClient;
        this.ollamaChatClient = ollamaChatClient;
    }

    @GetMapping("/openai/shopping-list")
    public ShoppingList getShoppingListOpenAI(
            @RequestParam(value = "input", defaultValue = "I need 2 apples from the fruit section and a 1-liter milk from dairy") String input) {

        System.out.println("OpenAI - Received input: " + input);

        BeanOutputConverter<ShoppingList> converter = new BeanOutputConverter<>(ShoppingList.class);

        return openaiChatClient.prompt()
                .user(u -> u.text(shoppingListPromptResource)
                        .param("input", input)
                        .param("format", converter.getFormat()))
                .call()
                .entity(converter);
    }

    @GetMapping("/ollama/shopping-list")
    public ShoppingList getShoppingListOllama(
            @RequestParam(value = "input", defaultValue = "I need 2 apples from the fruit section and a 1-liter milk from dairy") String input) {

        System.out.println("Ollama - Received input: " + input);

        BeanOutputConverter<ShoppingList> converter = new BeanOutputConverter<>(ShoppingList.class);

        return ollamaChatClient.prompt()
                .user(u -> u.text(shoppingListPromptResource)
                        .param("input", input)
                        .param("format", converter.getFormat()))
                .call()
                .entity(converter);
    }

}
