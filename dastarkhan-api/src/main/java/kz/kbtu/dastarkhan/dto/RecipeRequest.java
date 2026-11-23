package kz.kbtu.dastarkhan.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RecipeRequest(

        @NotBlank(message = "у рецепта должно быть названиет")
        @Size(min = 2, max = 100, message = "название от 2 до 100 символов")
        String title,

        @NotBlank(message = "кто автор?")
        String author,

        @Size(max = 500, message = "описание до 500 символов")
        String description,

        @NotNull(message = "укажи время готовки")
        @Min(value = 1, message = "быстрее минуты даже чай не заваришь")
        @Max(value = 1440, message = "больше суток? это уже не готовка, а курт сушить")
        Integer cookingMinutes,

        @NotNull(message = "на сколько человек?")
        @Min(value = 1, message = "минимум на одного")
        @Max(value = 100, message = "больше 100 - это уже той")
        Integer servings
) {}
