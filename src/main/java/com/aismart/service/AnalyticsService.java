package com.aismart.service;
import com.aismart.entity.*; import com.aismart.repository.*; import org.springframework.stereotype.Service;
import java.math.BigDecimal; import java.util.*;

@Service
public class AnalyticsService {
    private final ProductRepository products; private final SaleRepository sales; private final PurchaseRepository purchases;
    private final SaleItemRepository saleItems;
    public AnalyticsService(ProductRepository p,SaleRepository s,PurchaseRepository po,SaleItemRepository si){products=p;sales=s;purchases=po;saleItems=si;}
    public Map<String,Object> dashboard(){
        List<Product> ps=products.findAll(); Map<String,Object> m=new LinkedHashMap<>();
        m.put("totalProducts",ps.size());
        BigDecimal value=ps.stream().map(p->p.getPurchasePrice().multiply(BigDecimal.valueOf(p.getAvailableStock()))).reduce(BigDecimal.ZERO,BigDecimal::add);
        m.put("inventoryValue",value);
        BigDecimal salesValue=sales.findAll().stream().map(Sale::getTotalAmount).reduce(BigDecimal.ZERO,BigDecimal::add);
        m.put("totalSales",salesValue);
        m.put("lowStock",ps.stream().filter(p->p.getAvailableStock()>0&&p.getAvailableStock()<=p.getMinimumStockLevel()).count());
        m.put("outOfStock",ps.stream().filter(p->p.getAvailableStock()==0).count());
        m.put("pendingPurchases",purchases.findAll().stream().filter(p->p.getStatus()==Purchase.Status.PENDING).count());
        m.put("products",ps); return m;
    }
}
