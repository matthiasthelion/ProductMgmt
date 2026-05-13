package com.example.product_management.controller;

import com.example.product_management.model.Product;
import com.example.product_management.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/api/products")
    public ResponseEntity<List<Product>> getAllProducts() {
        return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.OK) ;
    }

    @PostMapping("/api/products")
    public ResponseEntity<String> addProduct(@RequestBody Product product) {
        return new ResponseEntity<>("New Product ID: "+productService.addProduct(product), HttpStatus.OK);
    }
    @GetMapping("/api/products/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable String id) {
        return new ResponseEntity<>(productService.getProductById(id), HttpStatus.OK);
    }
    @PutMapping("/api/products/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable String id, @RequestBody Product product) {
        productService.deleteProduct(id);
        return new ResponseEntity<>("Product "+productService.addProduct(product) + "updated successfully", HttpStatus.OK);
    }
    @DeleteMapping("/api/products/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable String id) {
        productService.deleteProduct(id);
        return new ResponseEntity<>("", HttpStatus.NO_CONTENT);
    }

}
