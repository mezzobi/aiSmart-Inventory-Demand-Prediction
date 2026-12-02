package com.aismart.entity;
import jakarta.persistence.*;
import java.math.BigDecimal; import java.time.LocalDate; import java.util.*;

@Entity @Table(name="purchases")
public class Purchase {
    public enum Status { PENDING, RECEIVED, CANCELLED }
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false) private Supplier supplier;
    private String purchaseNumber;
    private LocalDate orderDate=LocalDate.now();
    private LocalDate expectedDate;
    @Enumerated(EnumType.STRING) private Status status=Status.PENDING;
    @Column(precision=14,scale=2) private BigDecimal totalAmount=BigDecimal.ZERO;
    @OneToMany(mappedBy="purchase",cascade=CascadeType.ALL,orphanRemoval=true) private List<PurchaseItem> items=new ArrayList<>();
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public Supplier getSupplier(){return supplier;} public void setSupplier(Supplier v){supplier=v;}
    public String getPurchaseNumber(){return purchaseNumber;} public void setPurchaseNumber(String v){purchaseNumber=v;}
    public LocalDate getOrderDate(){return orderDate;} public void setOrderDate(LocalDate v){orderDate=v;}
    public LocalDate getExpectedDate(){return expectedDate;} public void setExpectedDate(LocalDate v){expectedDate=v;}
    public Status getStatus(){return status;} public void setStatus(Status v){status=v;}
    public BigDecimal getTotalAmount(){return totalAmount;} public void setTotalAmount(BigDecimal v){totalAmount=v;}
    public List<PurchaseItem> getItems(){return items;} public void setItems(List<PurchaseItem> v){items=v;}
}
