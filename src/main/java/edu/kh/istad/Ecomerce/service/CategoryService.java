package edu.kh.istad.Ecomerce.service;

import edu.kh.istad.Ecomerce.dto.CategoryCreateRequest;
import edu.kh.istad.Ecomerce.dto.CategoryResposne;

import java.util.List;

public interface CategoryService {

    List<CategoryResposne> getAll();

    CategoryResposne getById(Integer id);

    CategoryResposne create(CategoryCreateRequest categoryCreateRequest);

    void deleteById(Integer id);

}