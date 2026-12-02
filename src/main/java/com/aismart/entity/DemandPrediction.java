package com.aismart.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity @Table(name="demand_predictions")
public class DemandPrediction {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false) private Product product;
    private Integer horizonDays;
    private Double predictedQuantity;
    private String status;
    private LocalDate predictedFor;
    private LocalDateTime createdAt=LocalDateTime.now();
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public Product getProduct(){return product;} public void setProduct(Product v){product=v;}
    public Integer getHorizonDays(){return horizonDays;} public void setHorizonDays(Integer v){horizonDays=v;}
    public Double getPredictedQuantity(){return predictedQuantity;} public void setPredictedQuantity(Double v){predictedQuantity=v;}
    public String getStatus(){return status;} public void setStatus(String v){status=v;}
    public LocalDate getPredictedFor(){return predictedFor;} public void setPredictedFor(LocalDate v){predictedFor=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
}
