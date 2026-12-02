package com.aismart.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity @Table(name="sale_items")
public class SaleItem {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false) private Sale sale;
    @ManyToOne(optional=false) private Product product;
    private Integer quantity;
    @Column(precision=12,scale=2) private BigDecimal unitPrice;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public Sale getSale(){return sale;} public void setSale(Sale v){sale=v;}
    public Product getProduct(){return product;} public void setProduct(Product v){product=v;}
    public Integer getQuantity(){return quantity;} public void setQuantity(Integer v){quantity=v;}
    public BigDecimal getUnitPrice(){return unitPrice;} public void setUnitPrice(BigDecimal v){unitPrice=v;}
}
