package kz.kbtu.dastarkhan.dto;

import kz.kbtu.dastarkhan.model.Recipe;

public record RecipeResponse(Long id, String title, String author, String description,
                             int cookingMinutes, int servings) {

    public static RecipeResponse from(Recipe r) {
        return new RecipeResponse(r.getId(), r.getTitle(), r.getAuthor(), r.getDescription(),
                r.getCookingMinutes(), r.getServings());
    }
}
