package com.aismart.entity;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity @Table(name="restock_recommendations")
public class RestockRecommendation {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false) private Product product;
    private Integer recommendedQuantity;
    private String action,priority;
    private Double predictedDemand;
    private LocalDate suggestedDate;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public Product getProduct(){return product;} public void setProduct(Product v){product=v;}
    public Integer getRecommendedQuantity(){return recommendedQuantity;} public void setRecommendedQuantity(Integer v){recommendedQuantity=v;}
    public String getAction(){return action;} public void setAction(String v){action=v;}
    public String getPriority(){return priority;} public void setPriority(String v){priority=v;}
    public Double getPredictedDemand(){return predictedDemand;} public void setPredictedDemand(Double v){predictedDemand=v;}
    public LocalDate getSuggestedDate(){return suggestedDate;} public void setSuggestedDate(LocalDate v){suggestedDate=v;}
}
