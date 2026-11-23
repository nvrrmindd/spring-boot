package kz.kbtu.dastarkhan.exception;

public class RecipeNotFoundException extends RuntimeException {
    public RecipeNotFoundException(Long id) {
        super("рецепт с id " + id + " не найден, видимо его уже съели");
    }
}
