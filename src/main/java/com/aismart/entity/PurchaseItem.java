package com.aismart.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity @Table(name="purchase_items")
public class PurchaseItem {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false) private Purchase purchase;
    @ManyToOne(optional=false) private Product product;
    private Integer quantity;
    @Column(precision=12,scale=2) private BigDecimal unitCost;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public Purchase getPurchase(){return purchase;} public void setPurchase(Purchase v){purchase=v;}
    public Product getProduct(){return product;} public void setProduct(Product v){product=v;}
    public Integer getQuantity(){return quantity;} public void setQuantity(Integer v){quantity=v;}
    public BigDecimal getUnitCost(){return unitCost;} public void setUnitCost(BigDecimal v){unitCost=v;}
}
