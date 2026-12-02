package com.aismart.entity;
import jakarta.persistence.*;
import java.math.BigDecimal; import java.time.LocalDateTime; import java.util.*;

@Entity @Table(name="sales")
public class Sale {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    private String invoiceNumber;
    private LocalDateTime soldAt=LocalDateTime.now();
    @Column(precision=14,scale=2) private BigDecimal totalAmount=BigDecimal.ZERO;
    @OneToMany(mappedBy="sale",cascade=CascadeType.ALL,orphanRemoval=true) private List<SaleItem> items=new ArrayList<>();
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public String getInvoiceNumber(){return invoiceNumber;} public void setInvoiceNumber(String v){invoiceNumber=v;}
    public LocalDateTime getSoldAt(){return soldAt;} public void setSoldAt(LocalDateTime v){soldAt=v;}
    public BigDecimal getTotalAmount(){return totalAmount;} public void setTotalAmount(BigDecimal v){totalAmount=v;}
    public List<SaleItem> getItems(){return items;} public void setItems(List<SaleItem> v){items=v;}
}
