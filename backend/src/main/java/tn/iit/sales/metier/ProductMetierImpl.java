package tn.iit.sales.metier;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.iit.sales.dto.ProductDto;
import tn.iit.sales.entities.Category;
import tn.iit.sales.entities.Product;
import tn.iit.sales.exception.ConflictException;
import tn.iit.sales.exception.ResourceNotFoundException;
import tn.iit.sales.repository.CategoryRepository;
import tn.iit.sales.repository.InvoiceLineRepository;
import tn.iit.sales.repository.ProductRepository;

import java.util.List;

@Service
@Transactional
public class ProductMetierImpl implements ProductMetier {
    private final ProductRepository products;
    private final CategoryRepository categories;
    private final InvoiceLineRepository lines;
    public ProductMetierImpl(ProductRepository products, CategoryRepository categories,
                             InvoiceLineRepository lines) {
        this.products = products;
        this.categories = categories;
        this.lines = lines;
    }
    public List<ProductDto> findAll() {
        return products.findAll().stream().map(this::toDto).toList();
    }
    public ProductDto create(ProductDto d) {
        return toDto(products.save(new Product(d.name(), d.price(), d.stockQuantity(),
                category(d.categoryId()))));
    }
    public ProductDto update(Long id, ProductDto d) {
        Product p = get(id);
        p.setName(d.name()); p.setPrice(d.price());
        p.setStockQuantity(d.stockQuantity()); p.setCategory(category(d.categoryId()));
        return toDto(p);
    }
    public void delete(Long id) {
        Product p = get(id);
        if (lines.existsByProductId(id)) throw new ConflictException("Product is on an invoice");
        products.delete(p);
    }
    private Product get(Long id) {
        return products.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Product " + id + " not found"));
    }
    private Category category(Long id) {
        return categories.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Category " + id + " not found"));
    }
    private ProductDto toDto(Product p) {
        return new ProductDto(p.getId(), p.getName(), p.getPrice(), p.getStockQuantity(),
                p.getCategory().getId(), p.getCategory().getName());
    }
}