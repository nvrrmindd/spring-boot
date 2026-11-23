package kz.kbtu.dastarkhan.controller;

import jakarta.validation.Valid;
import kz.kbtu.dastarkhan.dto.RecipeRequest;
import kz.kbtu.dastarkhan.dto.RecipeResponse;
import kz.kbtu.dastarkhan.service.RecipeService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recipes")
public class RecipeController {

    private final RecipeService service;

    public RecipeController(RecipeService service) {
        this.service = service;
    }

    @GetMapping                                   // 200
    public List<RecipeResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")                          // 200 или 404
    public RecipeResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)           // 201 или 400
    public RecipeResponse create(@Valid @RequestBody RecipeRequest request) {
        return service.create(request);
    }

    @PutMapping("/{id}")                          // 200, 400 или 404
    public RecipeResponse update(@PathVariable Long id, @Valid @RequestBody RecipeRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)        // 204 или 404
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
