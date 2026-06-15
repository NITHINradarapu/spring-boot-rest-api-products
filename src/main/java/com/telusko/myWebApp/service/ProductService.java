package com.telusko.myWebApp.service;

import java.util.*;
import com.telusko.myWebApp.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class ProductService {

    List<Product> products = new ArrayList<>(Arrays.asList(
            new Product(101, "Laptop", 50000),
            new Product(102, "Mobile", 25000),
            new Product(103, "Headphones", 2000)));


    public List<Product> getProducts(){
        return products;

    }

    public Product getProductById(int prodId){
        return products.stream()
                .filter(p -> p.getProdId() == prodId)
                .findFirst().get();
    }

    public void addProduct(Product prod){
        products.add(prod);
    }

}
