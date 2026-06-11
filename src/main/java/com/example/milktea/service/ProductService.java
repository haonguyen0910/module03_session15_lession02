package com.example.milktea.service;

import com.example.milktea.dto.ProductRequest;
import com.example.milktea.dto.ProductResponse;

import java.util.List;

public interface ProductService {

    ProductResponse create(ProductRequest request);
    ProductResponse update(Long id, ProductRequest request);
    void delete(Long id);
    ProductResponse findById(Long id);
    List<ProductResponse> findAll();
}
