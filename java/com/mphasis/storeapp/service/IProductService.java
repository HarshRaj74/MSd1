package com.mphasis.storeapp.service;

import java.util.List;

import com.mphasis.storeapp.domain.Product;

public interface IProductService {
	

	    public Product addProduct(Product product);
	    public Product updateProduct(Product product);
	    public List<Product> getAllProducts();
	    public Product getProductById(Long Id);
	    public void deleteProductById(Long Id);
	    public List<Product> findByName(String name);
	    public List<Product> findByBrand(String brand);
	    public List<Product> findByPrice(double price);
	}

