package ua.edu.viti.recipeapi.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import ua.edu.viti.recipeapi.exception.RecipeNotFoundException;
import ua.edu.viti.recipeapi.service.RecipeService;
import ua.edu.viti.recipeapi.web.dto.RecipeCardDto;
import ua.edu.viti.recipeapi.web.dto.RecipeDetailDto;
import ua.edu.viti.recipeapi.web.dto.RecipeRequest;
import java.util.List;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(RecipeController.class)
class RecipeControllerTest {
    @Autowired MockMvc mockMvc;
    @Autowired ObjectMapper objectMapper;
    @MockBean RecipeService service;

    @Test
    void listReturnsRecipeCards() throws Exception {
        when(service.findAll(null)).thenReturn(List.of(new RecipeCardDto(1L, "Borshch", "Ukrainian", 90, "Medium")));

        mockMvc.perform(get("/api/recipes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Borshch"));
    }

    @Test
    void getReturnsRecipeDetails() throws Exception {
        when(service.findById(1L)).thenReturn(details(1L));

        mockMvc.perform(get("/api/recipes/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.instructions").value("Cook vegetables"));
    }

    @Test
    void missingRecipeReturnsStructured404() throws Exception {
        when(service.findById(404L)).thenThrow(new RecipeNotFoundException(404L));

        mockMvc.perform(get("/api/recipes/404"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").value("Recipe with id 404 was not found"));
    }

    @Test
    void validPostReturnsCreated() throws Exception {
        when(service.create(any(RecipeRequest.class))).thenReturn(details(2L));

        mockMvc.perform(post("/api/recipes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(2));
    }

    @Test
    void invalidPostReturnsStructured400() throws Exception {
        String invalidRequest = """
                {"name":" ","cuisine":"Ukrainian","minutes":0,"difficulty":"","servings":0,"instructions":" "}
                """;

        mockMvc.perform(post("/api/recipes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidRequest))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.details").isArray());
    }

    @Test
    void validPutReturnsUpdatedRecipe() throws Exception {
        when(service.update(eq(1L), any(RecipeRequest.class))).thenReturn(details(1L));

        mockMvc.perform(put("/api/recipes/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Borshch"));
    }

    @Test
    void missingRecipePutReturnsStructured404() throws Exception {
        when(service.update(eq(404L), any(RecipeRequest.class))).thenThrow(new RecipeNotFoundException(404L));

        mockMvc.perform(put("/api/recipes/404")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request())))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void deleteReturnsNoContent() throws Exception {
        mockMvc.perform(delete("/api/recipes/1"))
                .andExpect(status().isNoContent());
        verify(service).delete(1L);
    }

    @Test
    void missingRecipeDeleteReturnsStructured404() throws Exception {
        doThrow(new RecipeNotFoundException(404L)).when(service).delete(404L);

        mockMvc.perform(delete("/api/recipes/404"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    private static RecipeDetailDto details(Long id) {
        return new RecipeDetailDto(id, "Borshch", "Ukrainian", 90, "Medium", "borshch.jpg", 4, "Cook vegetables");
    }

    private static RecipeRequest request() {
        return new RecipeRequest("Borshch", "Ukrainian", 90, "Medium", "borshch.jpg", 4, "Cook vegetables");
    }
}
