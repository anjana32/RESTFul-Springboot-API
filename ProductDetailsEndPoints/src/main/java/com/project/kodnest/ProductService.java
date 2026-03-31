package com.project.kodnest;

import java.util.List;

public interface ProductService {
    Product addProduct(Product product, int categoryId);
    List<Product> getByCategory(int categoryId);
    void deleteProduct(int productId);
    Category getProductAndCategory(int categoryId);
}
