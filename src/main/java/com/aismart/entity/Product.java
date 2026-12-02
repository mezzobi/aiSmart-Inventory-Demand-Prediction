package com.aismart.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity @Table(name="products")
public class Product {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(unique=true,nullable=false) private String sku;
    @Column(nullable=false) private String name;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="category_id") private Category category;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="supplier_id") private Supplier supplier;
    private String description;
    @Column(nullable=false,precision=12,scale=2) private BigDecimal purchasePrice=BigDecimal.ZERO;
    @Column(nullable=false,precision=12,scale=2) private BigDecimal sellingPrice=BigDecimal.ZERO;
    @Column(nullable=false) private Integer availableStock=0;
    @Column(nullable=false) private Integer minimumStockLevel=0;
    @Column(nullable=false) private Integer maximumStockLevel=1000;
    private LocalDateTime createdAt=LocalDateTime.now();
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public String getSku(){return sku;} public void setSku(String v){sku=v;}
    public String getName(){return name;} public void setName(String v){name=v;}
    public Category getCategory(){return category;} public void setCategory(Category v){category=v;}
    public Supplier getSupplier(){return supplier;} public void setSupplier(Supplier v){supplier=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public BigDecimal getPurchasePrice(){return purchasePrice;} public void setPurchasePrice(BigDecimal v){purchasePrice=v;}
    public BigDecimal getSellingPrice(){return sellingPrice;} public void setSellingPrice(BigDecimal v){sellingPrice=v;}
    public Integer getAvailableStock(){return availableStock;} public void setAvailableStock(Integer v){availableStock=v;}
    public Integer getMinimumStockLevel(){return minimumStockLevel;} public void setMinimumStockLevel(Integer v){minimumStockLevel=v;}
    public Integer getMaximumStockLevel(){return maximumStockLevel;} public void setMaximumStockLevel(Integer v){maximumStockLevel=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
}
