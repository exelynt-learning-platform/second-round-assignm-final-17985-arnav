package com.ecommerce.controller;

import com.ecommerce.dto.ApiResponse;
import com.ecommerce.dto.ProductDTO;
import com.ecommerce.entity.Product;
import com.ecommerce.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    //CREATE PRODUCT
    @PostMapping
    public ResponseEntity<ApiResponse> create(@Valid@RequestBody ProductDTO dto){
        Product product = new Product();
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setStock(dto.getStock());
        product.setImageUrl(dto.getImageUrl());

        Product savedProduct = productService.createProduct(product);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse("Product created successfully", savedProduct));
    }

    //GET ALL PRODUCTS
    @GetMapping
    public ResponseEntity<ApiResponse> getAll() {
        List<Product> products = productService.getAllProducts();

        return ResponseEntity.ok(
                new ApiResponse("Products fetched", products)
        );
    }

    //GET PRODUCT BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> get(@PathVariable Long id,
                                       @RequestBody Product product){
        return ResponseEntity.ok(productService.updateProduct(id,product));
    }

    //DELETE PRODUCT
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable Long id){
        productService.deleteProduct(id);
        return ResponseEntity.ok(
                new ApiResponse("Product deleted", null)
        );
    }
}
