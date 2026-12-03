package ua.edu.viti.recipeapi.service.mapper;

import org.springframework.stereotype.Component;
import ua.edu.viti.recipeapi.domain.Recipe;
import ua.edu.viti.recipeapi.web.dto.RecipeCardDto;
import ua.edu.viti.recipeapi.web.dto.RecipeDetailDto;
import ua.edu.viti.recipeapi.web.dto.RecipeRequest;

@Component
public class RecipeMapper {
    public RecipeCardDto toCard(Recipe r) {
        return new RecipeCardDto(r.getId(), r.getName(), r.getCuisine(), r.getMinutes(), r.getDifficulty());
    }
    public RecipeDetailDto toDetail(Recipe r) {
        return new RecipeDetailDto(r.getId(), r.getName(), r.getCuisine(), r.getMinutes(), r.getDifficulty(),
                r.getImageUrl(), r.getServings(), r.getInstructions());
    }
    public Recipe toDomain(RecipeRequest request) {
        return new Recipe(null, request.name(), request.cuisine(), request.minutes(), request.difficulty(),
                request.imageUrl(), request.servings(), request.instructions());
    }
}
