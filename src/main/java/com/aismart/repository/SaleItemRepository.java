package com.aismart.repository;
import com.aismart.entity.SaleItem; import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface SaleItemRepository extends JpaRepository<SaleItem,Long>{ List<SaleItem> findByProductId(Long productId); }
