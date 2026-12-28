package dev.everton.myfavoritemovies.service;

import dev.everton.myfavoritemovies.entity.Category;
import dev.everton.myfavoritemovies.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<Category> getAllCategory() {
        return categoryRepository.findAll();
    }

    public Optional<Category> getCategoryById(Long id) {
        return categoryRepository.findById(id);
    }

    public Category createCategory(Category category) {
        return categoryRepository.save(category);
    }

    public void DeleCategoryById(Long id) {
        categoryRepository.deleteById(id);
    }
}
