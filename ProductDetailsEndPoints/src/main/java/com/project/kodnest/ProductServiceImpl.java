package com.project.kodnest;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepo productRepo;
    private final CategoryRepo categoryRepo;

    public ProductServiceImpl(ProductRepo productRepo, CategoryRepo categoryRepo) {
        this.productRepo = productRepo;
        this.categoryRepo = categoryRepo;
    }

    @Override
    public Product addProduct(Product product, int categoryId) {
        Category category = categoryRepo.findById(categoryId).orElse(null);

        product.setCategory(category);   // ✅ IMPORTANT FIX

        return productRepo.save(product);
    }
    @Override
    public List<Product> getByCategory(int categoryId) {
        return productRepo.findByCategory_CategoryId(categoryId);
    }

    @Override
    public void deleteProduct(int productId) {
        productRepo.deleteById(productId);
    }

    @Override
    public Category getProductAndCategory(int categoryId) {
        return categoryRepo.findById(categoryId).orElse(null);
    }
}