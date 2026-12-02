package com.aismart.repository;
import com.aismart.entity.Product; import org.springframework.data.jpa.repository.JpaRepository; import org.springframework.data.domain.*;
import java.util.*;
public interface ProductRepository extends JpaRepository<Product,Long>{
 Page<Product> findByNameContainingIgnoreCase(String name,Pageable pageable);
 List<Product> findByAvailableStockLessThanEqual(Integer stock);
 List<Product> findByAvailableStock(int stock);
 Optional<Product> findBySku(String sku);
}
