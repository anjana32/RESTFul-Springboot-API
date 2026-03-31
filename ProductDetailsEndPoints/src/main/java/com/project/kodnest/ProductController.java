package com.project.kodnest;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/product")
@CrossOrigin
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // 1. ADD PRODUCT
    @PostMapping("/add")
    public Product addProduct(@RequestBody Product product, @RequestParam int categoryId) {
        return service.addProduct(product, categoryId);
    }

    // 2. GET BY CATEGORY
    @GetMapping("/get")
    public List<Product> getByCategory(@RequestParam int category) {
        return service.getByCategory(category);
    }

    // 3. DELETE PRODUCT
    @DeleteMapping("/delete")
    public String delete(@RequestParam int productId) {
        service.deleteProduct(productId);
        return "Deleted Successfully";
    }

    // 4. GET CATEGORY + PRODUCTS
    @GetMapping("/getproductandCategeory/{id}")
    public Category getAll(@PathVariable int id) {
        return service.getProductAndCategory(id);
    }
}