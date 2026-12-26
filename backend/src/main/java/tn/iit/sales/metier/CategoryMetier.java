package tn.iit.sales.metier;

import tn.iit.sales.dto.CategoryDto;

import java.util.List;

public interface CategoryMetier {
    List<CategoryDto> findAll();
    CategoryDto create(CategoryDto dto);
    CategoryDto update(Long id, CategoryDto dto);
    void delete(Long id);
}