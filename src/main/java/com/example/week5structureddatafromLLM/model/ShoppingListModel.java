package com.example.week5structureddatafromLLM.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;

public class ShoppingListModel {

    public record Item(
            @JsonPropertyDescription("The name of the item") String name,
            @JsonPropertyDescription("The category or section of the item") String category,
            @JsonPropertyDescription("The quantity with unit (e.g., '2', '1-liter', '500g')") String quantity) {
    }

    public record ShoppingList(
            @JsonPropertyDescription("The list of shopping items") List<Item> items) {
    }

}
