package com.example.ecommerce.config;

import com.example.ecommerce.dao.ProductRepo;
import com.example.ecommerce.dao.UserRepository;
import com.example.ecommerce.entity.Product;
import com.example.ecommerce.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserService userService;
    private final UserRepository userRepository;
    private final ProductRepo productRepo;

    public DataInitializer(UserService userService,
                           UserRepository userRepository,
                           ProductRepo productRepo) {
        this.userService = userService;
        this.userRepository = userRepository;
        this.productRepo = productRepo;
    }

    @Override
    public void run(String... args) {
        // create the default admin once
        if (userRepository.findByUsername("admin").isEmpty()) {
            userService.register("admin", "admin123", "ROLE_ADMIN");
        }

        // seed the product catalogue once (only when the table is empty)
        if (productRepo.count() == 0) {
            List<Product> products = List.of(
                new Product("iPhone 13",              10, new BigDecimal("50000.00"), "iPhone 13.jpg"),
                new Product("Samsung Galaxy M32",     15, new BigDecimal("18000.00"), "Samsung Galaxy M32.jpg"),
                new Product("OnePlus Nord CE",        12, new BigDecimal("24000.00"), "OnePlus Nord CE.jpg"),
                new Product("HP Laptop i5",            8, new BigDecimal("55000.00"), "HP Laptop i5.jpg"),
                new Product("Laptop Dell Inspiron",    8, new BigDecimal("60000.00"), "Laptop Dell Inspiron.jpg"),
                new Product("Lenovo ThinkPad",         6, new BigDecimal("75000.00"), "Lenovo ThinkPad.jpg"),
                new Product("Tablet Lenovo",          10, new BigDecimal("16000.00"), "Tablet Lenovo.jpg"),
                new Product("Smart Watch",            20, new BigDecimal("3000.00"),  "Smart Watch.jpg"),
                new Product("Boat Headphones",        25, new BigDecimal("1500.00"),  "Boat Headphones.jpg"),
                new Product("Bluetooth Speaker",      18, new BigDecimal("2500.00"),  "Bluetooth Speaker.jpg"),
                new Product("Mechanical Keyboard",    14, new BigDecimal("3500.00"),  "Mechanical Keyboard.jpg"),
                new Product("Wireless Mouse",         30, new BigDecimal("800.00"),   "Wireless Mouse.jpg"),
                new Product("USB Pendrive 64GB",      40, new BigDecimal("600.00"),   "USB Pendrive 64GB.jpg"),
                new Product("External Hard Disk 1TB", 15, new BigDecimal("4500.00"),  "External Hard Disk 1TB.jpg")
            );
            productRepo.saveAll(products);
        }
    }
}
