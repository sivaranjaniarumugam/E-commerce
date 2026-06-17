package com.example.ecommerce.controller;

import com.example.ecommerce.entity.Product;
import com.example.ecommerce.service.ProductService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/home")
    public String home() {
        return "index";
    }

    @PostMapping("/products/add")
    public String addProduct(@Valid Product product, BindingResult result) {
        if (result.hasErrors()) {
            return "index";               // show the add form again with errors
        }
        productService.saveProduct(product);
        return "redirect:/products";
    }

    @GetMapping("/products")
    public String listProducts(Model model,
                               org.springframework.security.core.Authentication auth) {
        model.addAttribute("products", productService.getAllProducts());
        boolean isAdmin = auth != null && auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        model.addAttribute("isAdmin", isAdmin);
        return "productlist";
    }

    @GetMapping("/product/{id}")
    public String productDetail(@PathVariable Long id, Model model) {
        Optional<Product> product = productService.getProductById(id);
        if (product.isPresent()) {
            model.addAttribute("product", product.get());
            return "partproduct";
        }
        return "error";
    }

    // delete is now POST, not GET
    @PostMapping("/product/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "redirect:/products";       // refresh the list
    }

    @GetMapping("/product/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Optional<Product> product = productService.getProductById(id);
        if (product.isPresent()) {
            model.addAttribute("product", product.get());
            return "update";
        }
        return "error";
    }

    // THE MISSING HANDLER — actually saves the edited product
    @PostMapping("/product/edit/{id}")
    public String updateProduct(@PathVariable Long id,
                                @Valid Product product,
                                BindingResult result) {
        if (result.hasErrors()) {
            return "update";
        }
        product.setId(id);                 // same ID → updates instead of inserting
        productService.saveProduct(product);
        return "redirect:/products";
    }

    @GetMapping("/addtocart/{id}")
    public String addToCart(@PathVariable Long id, HttpSession session) {
        Optional<Product> product = productService.getProductById(id);
        @SuppressWarnings("unchecked")
        List<Product> cart = (List<Product>) session.getAttribute("cart");
        if (cart == null) {
            cart = new ArrayList<>();
        }
        product.ifPresent(cart::add);
        session.setAttribute("cart", cart);
        return "redirect:/viewcart";
    }

    @GetMapping("/viewcart")
    public String viewCart(HttpSession session, Model model) {
        @SuppressWarnings("unchecked")
        List<Product> cart = (List<Product>) session.getAttribute("cart");
        model.addAttribute("cart", cart);
        return "cart";
    }
}