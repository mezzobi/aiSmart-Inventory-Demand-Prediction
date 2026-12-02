package com.aismart.service;
import com.aismart.entity.*; import com.aismart.repository.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;

@Service
public class InventoryService {
    private final ProductRepository products; private final StockTransactionRepository transactions;
    public InventoryService(ProductRepository p,StockTransactionRepository t){products=p;transactions=t;}
    @Transactional
    public Product adjust(Long productId,int quantity,StockTransaction.Type type,String note){
        Product p=products.findById(productId).orElseThrow();
        int before=p.getAvailableStock();
        int after=before+quantity;
        if(after<0) throw new IllegalArgumentException("Insufficient stock for product "+p.getName());
        p.setAvailableStock(after); products.save(p);
        StockTransaction tx=new StockTransaction(); tx.setProduct(p); tx.setType(type); tx.setQuantity(quantity);
        tx.setStockBefore(before); tx.setStockAfter(after); tx.setReferenceNote(note); transactions.save(tx);
        return p;
    }
    public java.util.List<StockTransaction> history(){return transactions.findAll(org.springframework.data.domain.Sort.by(org.springframework.data.domain.Sort.Direction.DESC,"createdAt")); }
}
