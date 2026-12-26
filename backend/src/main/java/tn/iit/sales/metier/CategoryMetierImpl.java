package tn.iit.sales.metier;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.iit.sales.dto.CategoryDto;
import tn.iit.sales.entities.Category;
import tn.iit.sales.exception.ConflictException;
import tn.iit.sales.exception.ResourceNotFoundException;
import tn.iit.sales.repository.CategoryRepository;
import tn.iit.sales.repository.ProductRepository;

import java.util.List;

@Service
@Transactional
public class CategoryMetierImpl implements CategoryMetier {
    private final CategoryRepository categories;
    private final ProductRepository products;
    public CategoryMetierImpl(CategoryRepository categories, ProductRepository products) {
        this.categories = categories; this.products = products;
    }
    public List<CategoryDto> findAll() {
        return categories.findAll().stream().map(this::toDto).toList();
    }
    public CategoryDto create(CategoryDto d) {
        if (categories.existsByNameIgnoreCase(d.name()))
            throw new ConflictException("Category already exists");
        return toDto(categories.save(new Category(d.name())));
    }
    public CategoryDto update(Long id, CategoryDto d) {
        Category c = get(id);
        if (categories.existsByNameIgnoreCaseAndIdNot(d.name(), id))
            throw new ConflictException("Category already exists");
        c.setName(d.name());
        return toDto(c);
    }
    public void delete(Long id) {
        Category c = get(id);
        if (products.existsByCategoryId(id)) throw new ConflictException("Category has products");
        categories.delete(c);
    }
    private Category get(Long id) {
        return categories.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Category " + id + " not found"));
    }
    private CategoryDto toDto(Category c) { return new CategoryDto(c.getId(), c.getName()); }
}
