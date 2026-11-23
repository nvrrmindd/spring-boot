package kz.kbtu.dastarkhan.service;

import kz.kbtu.dastarkhan.dto.RecipeRequest;
import kz.kbtu.dastarkhan.dto.RecipeResponse;
import kz.kbtu.dastarkhan.exception.RecipeNotFoundException;
import kz.kbtu.dastarkhan.model.Recipe;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class RecipeService {

    private final Map<Long, Recipe> recipes = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong();

    public RecipeService() {
        save(new Recipe(null, "Баурсаки", "Зауре",
                "пышные, золотистые", 90, 8));
        save(new Recipe(null, "Бешбармак по-воскресениям", "Дядя Ерлан",
                "Тесто тонкое, мяса много", 240, 10));
    }

    public List<RecipeResponse> getAll() {
        return recipes.values().stream().map(RecipeResponse::from).toList();
    }

    public RecipeResponse getById(Long id) {
        return RecipeResponse.from(find(id));
    }

    public RecipeResponse create(RecipeRequest req) {
        Recipe recipe = new Recipe(null, req.title(), req.author(), req.description(), req.cookingMinutes(), req.servings());
        return RecipeResponse.from(save(recipe));
    }

    public RecipeResponse update(Long id, RecipeRequest req) {
        Recipe recipe = find(id);
        recipe.setTitle(req.title());
        recipe.setAuthor(req.author());
        recipe.setDescription(req.description());
        recipe.setCookingMinutes(req.cookingMinutes());
        recipe.setServings(req.servings());
        return RecipeResponse.from(recipe);
    }

    public void delete(Long id) {
        find(id); // если нет — кинет 404
        recipes.remove(id);
    }

    private Recipe find(Long id) {
        Recipe recipe = recipes.get(id);
        if (recipe == null) throw new RecipeNotFoundException(id);
        return recipe;
    }

    private Recipe save(Recipe r) {
        long id = idCounter.incrementAndGet();
        Recipe withId = new Recipe(id, r.getTitle(), r.getAuthor(), r.getDescription(),
                r.getCookingMinutes(), r.getServings());
        recipes.put(id, withId);
        return withId;
    }
}
