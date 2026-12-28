package dev.everton.myfavoritemovies.controller;

import dev.everton.myfavoritemovies.controller.request.CategoryRequest;
import dev.everton.myfavoritemovies.controller.response.CategoryResponse;
import dev.everton.myfavoritemovies.entity.Category;
import dev.everton.myfavoritemovies.mapper.CategoryMapper;
import dev.everton.myfavoritemovies.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController()
@RequestMapping("/myfavoritemovies/category")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping
    public ResponseEntity<List<CategoryResponse>> getCategory() {
        return ResponseEntity.ok(categoryService.getAllCategory()
                .stream()
                .map(CategoryMapper::toCategoryresponse)
                .toList()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponse> getCategoryById(@PathVariable() Long id) {
        return categoryService.getCategoryById(id)
                .map(category -> ResponseEntity.ok(CategoryMapper.toCategoryresponse(category)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<CategoryResponse> createCategory(@RequestBody CategoryRequest request) {
        Category newCategory = CategoryMapper.toCategory(request);
        Category savedCategory = categoryService.createCategory(newCategory);
        return ResponseEntity.status(HttpStatus.CREATED).body(CategoryMapper.toCategoryresponse(savedCategory));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> DeleCategoryById(@PathVariable Long id) {
        categoryService.DeleCategoryById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }


}
