package az.edu.itbrains.restoranapp.services.impls;

import az.edu.itbrains.restoranapp.models.Category;
import az.edu.itbrains.restoranapp.repositories.CategoryRepository;
import az.edu.itbrains.restoranapp.services.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }
}
