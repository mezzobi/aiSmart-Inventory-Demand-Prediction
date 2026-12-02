package com.aismart.repository;
import com.aismart.entity.RestockRecommendation; import org.springframework.data.jpa.repository.JpaRepository;
public interface RestockRepository extends JpaRepository<RestockRecommendation,Long>{}
