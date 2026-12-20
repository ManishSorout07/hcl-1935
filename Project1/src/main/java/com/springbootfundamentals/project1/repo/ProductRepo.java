package com.springbootfundamentals.project1.repo;

import com.springbootfundamentals.project1.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ProductRepo extends JpaRepository<Product,Integer> {

}
