package tn.iit.sales.metier;

import tn.iit.sales.dto.ProductDto;

import java.util.List;

public interface ProductMetier {
    List<ProductDto> findAll();
    ProductDto create(ProductDto dto);
    ProductDto update(Long id, ProductDto dto);
    void delete(Long id);
}