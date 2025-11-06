package com.example.firstapp.stores;

import com.example.firstapp.dto.CreateProductDTO;
import com.example.firstapp.dto.ProductDto;
import com.example.firstapp.models.ProductModel;
import com.example.firstapp.utils.SequentialIdGenerator;

import java.util.ArrayList;
import java.util.List;

public class ProductStore {
    private final List<ProductModel> store = new ArrayList<>();
    private final SequentialIdGenerator idGenerator = new SequentialIdGenerator();

    public ProductStore() {
        // Add some sample products
        store.add(new ProductModel(idGenerator.getOne(), "Maruti Suzuki", 870000, "Vehicles"));
        store.add(new ProductModel(idGenerator.getOne(), "Toyota", 570000, "Vehicles"));
    }

    public List<ProductModel> getAll()
    {
        return store;
    }

    public ProductModel getById(final long id)
    {
        for (final ProductModel p : store) {
            if (p.getId() == id) return p;
        }

        return null;
    }

    public ProductModel add(final CreateProductDTO createProductDTO)
    {
        ProductModel dto = new ProductModel(idGenerator.getOne(), createProductDTO.getName(), createProductDTO.getPrice(), createProductDTO.getCategory());
        store.add(dto);

        return dto;
    }

    public ProductModel delete(final long id)
    {
        ProductModel deletedProduct = null;
        for (final ProductModel product : store) {
            if (product.getId() == id) {
                deletedProduct = product;
                store.remove(product);
                break;
            }
        }

        return deletedProduct;
    }
}
