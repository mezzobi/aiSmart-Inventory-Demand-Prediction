package com.aismart.service;
import com.aismart.entity.*; import com.aismart.repository.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal; import java.util.*;

@Service
public class SalesService {
    private final SaleRepository sales; private final SaleItemRepository saleItems; private final InventoryService inventory;
    public SalesService(SaleRepository s,SaleItemRepository si,InventoryService i){sales=s;saleItems=si;inventory=i;}
    @Transactional
    public Sale create(Map<Long,Integer> quantities){
        Sale sale=new Sale(); sale.setInvoiceNumber("INV-"+System.currentTimeMillis());
        sales.save(sale); BigDecimal total=BigDecimal.ZERO;
        for(Map.Entry<Long,Integer> entry:quantities.entrySet()){
            Product p=inventory.adjust(entry.getKey(),-entry.getValue(),StockTransaction.Type.SALE,"Sale "+sale.getInvoiceNumber());
            SaleItem item=new SaleItem(); item.setSale(sale); item.setProduct(p); item.setQuantity(entry.getValue());
            item.setUnitPrice(p.getSellingPrice()); saleItems.save(item); sale.getItems().add(item);
            total=total.add(p.getSellingPrice().multiply(BigDecimal.valueOf(entry.getValue())));
        }
        sale.setTotalAmount(total); return sales.save(sale);
    }
    public List<Sale> all(){return sales.findAll();}
}
