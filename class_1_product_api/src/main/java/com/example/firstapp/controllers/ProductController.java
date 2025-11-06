package com.example.firstapp.controllers;

import com.example.firstapp.dto.CreateProductDTO;
import com.example.firstapp.dto.ProductDto;
import com.example.firstapp.models.ProductModel;
import com.example.firstapp.stores.ProductStore;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private ProductStore store = new ProductStore();

    @GetMapping
    public List<ProductDto> getAllProducts() {
        return store
                .getAll()
                .stream()
                .map(p -> new ProductDto(p.getId(), p.getName(), p.getPrice(), p.getCategory()))
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProductById(final @PathVariable long id) {
        ProductModel product = store.getById(id);
        if (product == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    Map.of(
                            "error", "Product not found"
                    )
            );
        }

        return ResponseEntity.ok(new ProductDto(product.getId(), product.getName(), product.getPrice(), product.getCategory()));
    }

    @PostMapping
    public ResponseEntity<ProductDto> createProduct(final @RequestBody CreateProductDTO createProductDTO)
    {
        ProductModel product = store.add(createProductDTO);
        ProductDto dto = new ProductDto(product);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                dto
        );
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<?> deleteProduct(final @PathVariable long productId)
    {
        ProductModel deletedProduct = store.delete(productId);

        if (deletedProduct == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    Map.of(
                            "error", "Product not found"
                    )
            );
        } else {
            return ResponseEntity.status(HttpStatus.OK).body(
                    new ProductDto(deletedProduct)
            );
        }
    }
}
