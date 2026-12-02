package com.aismart.repository;
import com.aismart.entity.Purchase; import org.springframework.data.jpa.repository.JpaRepository;
public interface PurchaseRepository extends JpaRepository<Purchase,Long>{}
