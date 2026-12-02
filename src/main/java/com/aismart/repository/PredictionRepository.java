package com.aismart.repository;
import com.aismart.entity.DemandPrediction; import org.springframework.data.jpa.repository.JpaRepository;
public interface PredictionRepository extends JpaRepository<DemandPrediction,Long>{}
