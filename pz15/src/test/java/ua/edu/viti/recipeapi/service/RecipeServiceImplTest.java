package ua.edu.viti.recipeapi.service;

import org.junit.jupiter.api.Test;
import ua.edu.viti.recipeapi.domain.Recipe;
import ua.edu.viti.recipeapi.exception.RecipeNotFoundException;
import ua.edu.viti.recipeapi.repository.RecipeRepository;
import ua.edu.viti.recipeapi.service.mapper.RecipeMapper;
import ua.edu.viti.recipeapi.web.dto.RecipeDetailDto;
import ua.edu.viti.recipeapi.web.dto.RecipeRequest;
import java.util.Optional;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class RecipeServiceImplTest {
    private final RecipeRepository repository = mock(RecipeRepository.class);
    private final RecipeMapper mapper = mock(RecipeMapper.class);
    private final RecipeServiceImpl service = new RecipeServiceImpl(repository, mapper);

    @Test
    void findByIdReturnsDetailsForExistingRecipe() {
        Recipe recipe = recipe(5L);
        RecipeDetailDto details = details(5L);
        when(repository.findById(5L)).thenReturn(Optional.of(recipe));
        when(mapper.toDetail(recipe)).thenReturn(details);

        assertThat(service.findById(5L)).isEqualTo(details);
    }

    @Test
    void findByIdThrowsForMissingRecipe() {
        when(repository.findById(404L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.findById(404L))
                .isInstanceOf(RecipeNotFoundException.class)
                .hasMessage("Recipe with id 404 was not found");
    }

    @Test
    void createSavesRecipeAndReturnsAssignedId() {
        RecipeRequest request = request();
        Recipe draft = recipe(null);
        Recipe saved = recipe(12L);
        RecipeDetailDto details = details(12L);
        when(mapper.toDomain(request)).thenReturn(draft);
        when(repository.save(draft)).thenReturn(saved);
        when(mapper.toDetail(saved)).thenReturn(details);

        assertThat(service.create(request)).isEqualTo(details);
        verify(repository).save(draft);
    }

    private static Recipe recipe(Long id) {
        return new Recipe(id, "Borshch", "Ukrainian", 90, "Medium", "borshch.jpg", 4, "Cook vegetables");
    }

    private static RecipeDetailDto details(Long id) {
        return new RecipeDetailDto(id, "Borshch", "Ukrainian", 90, "Medium", "borshch.jpg", 4, "Cook vegetables");
    }

    private static RecipeRequest request() {
        return new RecipeRequest("Borshch", "Ukrainian", 90, "Medium", "borshch.jpg", 4, "Cook vegetables");
    }
}
