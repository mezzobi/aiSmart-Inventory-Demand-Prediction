package com.aismart.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name="stock_transactions")
public class StockTransaction {
    public enum Type { PURCHASE, SALE, ADJUSTMENT, TRANSFER }
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false) private Product product;
    @Enumerated(EnumType.STRING) @Column(nullable=false) private Type type;
    @Column(nullable=false) private Integer quantity;
    private Integer stockBefore,stockAfter;
    private String referenceNote;
    private LocalDateTime createdAt=LocalDateTime.now();
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public Product getProduct(){return product;} public void setProduct(Product v){product=v;}
    public Type getType(){return type;} public void setType(Type v){type=v;}
    public Integer getQuantity(){return quantity;} public void setQuantity(Integer v){quantity=v;}
    public Integer getStockBefore(){return stockBefore;} public void setStockBefore(Integer v){stockBefore=v;}
    public Integer getStockAfter(){return stockAfter;} public void setStockAfter(Integer v){stockAfter=v;}
    public String getReferenceNote(){return referenceNote;} public void setReferenceNote(String v){referenceNote=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
}
