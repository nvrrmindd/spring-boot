package kz.kbtu.dastarkhan.model;

public class Recipe {
    private Long id;
    private String title;
    private String author;
    private String description;
    private int cookingMinutes;
    private int servings;

    public Recipe(Long id, String title, String author, String description, int cookingMinutes, int servings) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.description = description;
        this.cookingMinutes = cookingMinutes;
        this.servings = servings;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getDescription() { return description; }
    public int getCookingMinutes() { return cookingMinutes; }
    public int getServings() { return servings; }

    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setDescription(String description) { this.description = description; }
    public void setCookingMinutes(int cookingMinutes) { this.cookingMinutes = cookingMinutes; }
    public void setServings(int servings) { this.servings = servings; }
}
