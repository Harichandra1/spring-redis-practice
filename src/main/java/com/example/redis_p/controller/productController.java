package com.example.redis_p.controller;


import com.example.redis_p.entity.Product;
import com.example.redis_p.service.productService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class productController {

    @Autowired
    private productService productService;

    @GetMapping("/products/{id}")
    public Product getbyID(@PathVariable long id){
        return productService.getById(id);
    }

    @GetMapping("/products")
    public List<Product> getALL(){
        return productService.getAll();
    }

    @PostMapping("/product")
    public Product createProduct(@RequestBody Product p){
        return productService.createProduct(p);
    }





}
