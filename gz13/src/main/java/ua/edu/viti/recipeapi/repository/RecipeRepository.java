package ua.edu.viti.recipeapi.repository;

import ua.edu.viti.recipeapi.domain.Recipe;
import java.util.List;
import java.util.Optional;

public interface RecipeRepository {
    List<Recipe> findAll();
    List<Recipe> findByCuisine(String cuisine);
    Optional<Recipe> findById(Long id);
    Recipe save(Recipe entity);
    boolean deleteById(Long id);
}
