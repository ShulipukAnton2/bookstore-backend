package ua.edu.viti.recipeapi.web.dto;

public record RecipeDetailDto(Long id, String name, String cuisine, int minutes, String difficulty,
                              String imageUrl, int servings, String instructions) {}
