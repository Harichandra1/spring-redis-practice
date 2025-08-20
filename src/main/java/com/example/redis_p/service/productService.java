package com.example.redis_p.service;

import com.example.redis_p.entity.Product;
import com.example.redis_p.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class productService {

    @Autowired
    private ProductRepo productRepo;

    @Cacheable(value = "products", key = "#id")
    public Product getById(long id){
        try {
            System.out.println("Fetching product " + id + " from the database... THIS IS SLOW!");
            // Pause the execution for 3000 milliseconds (3 seconds)
            Thread.sleep(3000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return productRepo.findById(id)
                    .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public List<Product> getAll(){
        return productRepo.findAll();
    }

    public Product createProduct(Product p){
        return productRepo.save(p);
    }
}
