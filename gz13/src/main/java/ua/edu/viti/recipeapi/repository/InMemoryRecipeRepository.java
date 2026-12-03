package ua.edu.viti.recipeapi.repository;

import org.springframework.stereotype.Repository;
import ua.edu.viti.recipeapi.domain.Recipe;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryRecipeRepository implements RecipeRepository {
    private final ConcurrentHashMap<Long, Recipe> recipes = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    @Override public List<Recipe> findAll() {
        return recipes.values().stream().sorted(Comparator.comparing(Recipe::getId)).toList();
    }
    @Override public List<Recipe> findByCuisine(String cuisine) {
        return findAll().stream().filter(r -> r.getCuisine().equalsIgnoreCase(cuisine)).toList();
    }
    @Override public Optional<Recipe> findById(Long id) { return Optional.ofNullable(recipes.get(id)); }
    @Override public Recipe save(Recipe entity) {
        if (entity.getId() == null) entity.setId(nextId.getAndIncrement());
        recipes.put(entity.getId(), entity);
        return entity;
    }
    @Override public boolean deleteById(Long id) { return recipes.remove(id) != null; }
}
