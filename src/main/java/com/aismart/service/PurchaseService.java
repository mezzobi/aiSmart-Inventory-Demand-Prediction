package com.aismart.service;
import com.aismart.entity.*; import com.aismart.repository.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
public class PurchaseService {
    private final PurchaseRepository purchases; private final InventoryService inventory;
    public PurchaseService(PurchaseRepository p,InventoryService i){purchases=p;inventory=i;}
    public Purchase save(Purchase p){p.setPurchaseNumber("PO-"+System.currentTimeMillis()); return purchases.save(p);}
    @Transactional
    public Purchase receive(Long id){
        Purchase p=purchases.findById(id).orElseThrow();
        if(p.getStatus()!=Purchase.Status.PENDING) throw new IllegalArgumentException("Purchase is not pending");
        for(PurchaseItem item:p.getItems()) inventory.adjust(item.getProduct().getId(),item.getQuantity(),StockTransaction.Type.PURCHASE,"Purchase "+p.getPurchaseNumber());
        p.setStatus(Purchase.Status.RECEIVED); return purchases.save(p);
    }
    public java.util.List<Purchase> all(){return purchases.findAll();}
}
