package ua.edu.viti.recipeapi.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record RecipeRequest(
        @NotBlank String name,
        @NotBlank String cuisine,
        @Positive int minutes,
        @NotBlank String difficulty,
        String imageUrl,
        @Positive int servings,
        @NotBlank String instructions
) {}
