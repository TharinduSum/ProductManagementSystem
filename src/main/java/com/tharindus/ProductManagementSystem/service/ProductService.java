package com.tharindus.ProductManagementSystem.service;

import com.tharindus.ProductManagementSystem.model.Product;
import com.tharindus.ProductManagementSystem.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    //get All Products
    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    //get product by id
    public Optional<Product> getProductbyId(Long id){
        return productRepository.findById(id);
    }

    //create new product
    public Product createNewProduct(Product product){
        return productRepository.save(product);
    }

    //edit product
    public Product editProduct(Long id, Product product){
        Product editProduct = productRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("No product found for:"+ id));
        editProduct.setName(product.getName());
        editProduct.setDescription(product.getDescription());
        editProduct.setPrice(product.getPrice());

        return productRepository.save(editProduct);
    }

    //delete product
    public void deleteProduct(Long id){
        productRepository.deleteById(id);
    }
}
