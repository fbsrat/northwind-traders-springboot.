package com.pluralsight.northwind_traders_springboot.Repository;

import com.pluralsight.northwind_traders_springboot.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface productRepository extends JpaRepository <Product, Long>{
    // Search by category
    List<Product> findByCategory(String category);

    // Search by price
    List<Product> findByPrice(BigDecimal price);

    // Search by name
    List<Product> findByName(String name);

    // Search by partial name
    List<Product> findByNameContainingIgnoreCase(String name);

    // Search by price range
    List<Product> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);

    // Search by category and maximum price
    List<Product> findByCategoryAndPriceLessThan(String category, BigDecimal price);

}
