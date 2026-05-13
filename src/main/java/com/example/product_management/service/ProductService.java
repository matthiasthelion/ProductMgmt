package com.example.product_management.service;

import com.example.product_management.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private List<Product> products = new ArrayList<>(List.of(
            new Product("128C749F", "Deli Ballpoint Pen", 20.0),
            new Product("38FM849C", "Casio fx-991CW Advanced Scientific Calculator", 100.0),
            new Product("1840VCT7", "Staedtler Rubber", 5.0)
    ));
    public List<Product> getAllProducts() {
        return products;
    }
    public Product getProductById(String id) {
        return products.stream().filter(p -> p.getId().equals(id)).findFirst().orElse(null);
    }
    public String addProduct(Product product) {
        products.add(product);
        return product.getId();
    }
    public void deleteProduct(String id) {
        products.removeIf(p -> p.getId().equals(id));
    }
}
