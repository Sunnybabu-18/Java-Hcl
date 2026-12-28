package com.hcl.spring_demo.controller;


import com.hcl.spring_demo.model.Product;
import com.hcl.spring_demo.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//dependency is obkect another class need
@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @PostMapping

    public Product save(@RequestBody Product product) {

         return productRepository.save(product);
    }

    //getall the data
    @GetMapping
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    //get by id
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Integer id) {
        return productRepository.findById(id).orElse(null);
    }

    //update
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Integer id, @RequestBody Product product) {

        Product existingProduct = productRepository.findById(id).orElse(null);

        if(existingProduct == null) {
            return null;
        }
        existingProduct.setName(product.getName());
        existingProduct.setQty(product.getQty());
        existingProduct.setPrice(product.getPrice());
        return productRepository.save(existingProduct);
    }

    @DeleteMapping("/{id}")
    public String deleteProductById(@PathVariable Integer id) {
        Product existingProduct = productRepository.findById(id).orElse(null);

        if(existingProduct == null) {
            return "product not found";
        }
        productRepository.delete(existingProduct);
        return "product deleted";

    }



}