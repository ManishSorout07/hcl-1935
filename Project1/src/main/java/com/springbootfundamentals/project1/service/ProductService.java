package com.springbootfundamentals.project1.service;
import com.springbootfundamentals.project1.model.Product;
import com.springbootfundamentals.project1.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo repo;
    public List<Product> getAllProducts(){
     return repo.findAll();
    }
}