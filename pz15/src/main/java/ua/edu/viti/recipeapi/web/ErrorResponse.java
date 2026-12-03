package ua.edu.viti.recipeapi.web;

import java.util.List;

public record ErrorResponse(int status, String error, String message, List<String> details) { }
