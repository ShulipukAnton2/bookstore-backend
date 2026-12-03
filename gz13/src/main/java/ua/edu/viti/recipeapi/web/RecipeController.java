package ua.edu.viti.recipeapi.web;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ua.edu.viti.recipeapi.service.RecipeService;
import ua.edu.viti.recipeapi.web.dto.RecipeCardDto;
import ua.edu.viti.recipeapi.web.dto.RecipeDetailDto;
import ua.edu.viti.recipeapi.web.dto.RecipeRequest;
import java.util.List;

@RestController
@RequestMapping("/api/recipes")
public class RecipeController {
    private final RecipeService service;
    public RecipeController(RecipeService service) { this.service = service; }

    @GetMapping public List<RecipeCardDto> findAll(@RequestParam(required = false) String cuisine) {
        return service.findAll(cuisine);
    }
    @GetMapping("/{id}") public RecipeDetailDto findById(@PathVariable Long id) { return service.findById(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public RecipeDetailDto create(@Valid @RequestBody RecipeRequest request) { return service.create(request); }
    @PutMapping("/{id}") public RecipeDetailDto update(@PathVariable Long id, @Valid @RequestBody RecipeRequest request) {
        return service.update(id, request);
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}
