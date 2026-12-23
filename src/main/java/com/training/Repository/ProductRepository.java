package com.training.Repository;

import com.training.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("SELECT p FROM Product p WHERE p.category = 'Laptop' " +
            "AND p.stockQuantity < 10 " +
            "AND p.supplier.city = 'Chennai'")
    List<Product> findLowStockLaptops();
}