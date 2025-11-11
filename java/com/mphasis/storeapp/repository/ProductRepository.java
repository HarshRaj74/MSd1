package com.mphasis.storeapp.repository;

import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mphasis.storeapp.domain.Product;

@Repository(value="productRepository")
@Scope(value="singleton")
public interface ProductRepository extends JpaRepository<Product, Long>{
	List<Product> findByName(String name);
	List<Product> findByBrand(String Brand);
	List<Product> findByPrice(double price);
	
}
