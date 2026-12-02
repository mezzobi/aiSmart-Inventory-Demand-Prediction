package com.aismart.repository;
import com.aismart.entity.StockTransaction; import org.springframework.data.jpa.repository.JpaRepository;
public interface StockTransactionRepository extends JpaRepository<StockTransaction,Long>{}
