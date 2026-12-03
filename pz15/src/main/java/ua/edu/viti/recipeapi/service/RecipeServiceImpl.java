package ua.edu.viti.recipeapi.service;

import org.springframework.stereotype.Service;
import ua.edu.viti.recipeapi.domain.Recipe;
import ua.edu.viti.recipeapi.exception.RecipeNotFoundException;
import ua.edu.viti.recipeapi.repository.RecipeRepository;
import ua.edu.viti.recipeapi.service.mapper.RecipeMapper;
import ua.edu.viti.recipeapi.web.dto.RecipeCardDto;
import ua.edu.viti.recipeapi.web.dto.RecipeDetailDto;
import ua.edu.viti.recipeapi.web.dto.RecipeRequest;
import java.util.List;

@Service
public class RecipeServiceImpl implements RecipeService {
    private final RecipeRepository repository;
    private final RecipeMapper mapper;

    public RecipeServiceImpl(RecipeRepository repository, RecipeMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }
    @Override public List<RecipeCardDto> findAll(String cuisine) {
        List<Recipe> recipes = cuisine == null || cuisine.isBlank()
                ? repository.findAll() : repository.findByCuisine(cuisine);
        return recipes.stream().map(mapper::toCard).toList();
    }
    @Override public RecipeDetailDto findById(Long id) { return mapper.toDetail(getExisting(id)); }
    @Override public RecipeDetailDto create(RecipeRequest request) {
        return mapper.toDetail(repository.save(mapper.toDomain(request)));
    }
    @Override public RecipeDetailDto update(Long id, RecipeRequest request) {
        getExisting(id);
        Recipe updated = mapper.toDomain(request);
        updated.setId(id);
        return mapper.toDetail(repository.save(updated));
    }
    @Override public void delete(Long id) {
        if (!repository.deleteById(id)) throw new RecipeNotFoundException(id);
    }
    private Recipe getExisting(Long id) {
        return repository.findById(id).orElseThrow(() -> new RecipeNotFoundException(id));
    }
}
