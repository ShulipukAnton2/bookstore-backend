package ua.edu.viti.recipeapi.service;

import ua.edu.viti.recipeapi.web.dto.RecipeCardDto;
import ua.edu.viti.recipeapi.web.dto.RecipeDetailDto;
import ua.edu.viti.recipeapi.web.dto.RecipeRequest;
import java.util.List;

public interface RecipeService {
    List<RecipeCardDto> findAll(String cuisine);
    RecipeDetailDto findById(Long id);
    RecipeDetailDto create(RecipeRequest request);
    RecipeDetailDto update(Long id, RecipeRequest request);
    void delete(Long id);
}
