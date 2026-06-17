package com.example.ecommerce.service;

import com.example.ecommerce.entity.Product;
import com.example.ecommerce.dao.ProductRepo;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepo productRepo;

    // constructor injection (preferred over @Autowired on the field)
    public ProductService(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }

    public void saveProduct(Product product) {
        productRepo.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    public void deleteProduct(Long id) {        // was int
        productRepo.deleteById(id);
    }

    public Optional<Product> getProductById(Long id) {   // was int
        return productRepo.findById(id);
    }
}