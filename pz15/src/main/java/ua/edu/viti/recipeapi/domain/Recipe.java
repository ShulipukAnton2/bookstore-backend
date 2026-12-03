package ua.edu.viti.recipeapi.domain;

public class Recipe {
    private Long id;
    private String name;
    private String cuisine;
    private int minutes;
    private String difficulty;
    private String imageUrl;
    private int servings;
    private String instructions;

    public Recipe() {}

    public Recipe(Long id, String name, String cuisine, int minutes, String difficulty,
                  String imageUrl, int servings, String instructions) {
        this.id = id;
        this.name = name;
        this.cuisine = cuisine;
        this.minutes = minutes;
        this.difficulty = difficulty;
        this.imageUrl = imageUrl;
        this.servings = servings;
        this.instructions = instructions;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCuisine() { return cuisine; }
    public void setCuisine(String cuisine) { this.cuisine = cuisine; }
    public int getMinutes() { return minutes; }
    public void setMinutes(int minutes) { this.minutes = minutes; }
    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public int getServings() { return servings; }
    public void setServings(int servings) { this.servings = servings; }
    public String getInstructions() { return instructions; }
    public void setInstructions(String instructions) { this.instructions = instructions; }
}
