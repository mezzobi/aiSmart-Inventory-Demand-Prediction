package com.aismart.service;
import com.aismart.entity.*; import com.aismart.repository.*; import org.springframework.stereotype.Service;
import java.time.LocalDate; import java.util.*;

@Service
public class RestockService {
    private final ProductRepository products; private final SaleItemRepository saleItems; private final RestockRepository restocks;
    public RestockService(ProductRepository p,SaleItemRepository s,RestockRepository r){products=p;saleItems=s;restocks=r;}
    public List<RestockRecommendation> generate(){
        restocks.deleteAll(); List<RestockRecommendation> result=new ArrayList<>();
        for(Product p:products.findAll()){
            int sold=saleItems.findByProductId(p.getId()).stream().mapToInt(i->i.getQuantity()).sum();
            double monthlyDemand=Math.max(sold/2.0,0.0);
            int lead=p.getSupplier()==null?7:p.getSupplier().getLeadTimeDays();
            int safety=p.getMinimumStockLevel();
            int target=(int)Math.ceil(monthlyDemand*(lead/30.0)+safety);
            int qty=Math.max(0,target-p.getAvailableStock());
            String action=qty==0?(p.getAvailableStock()>p.getMaximumStockLevel()?"Overstocked":"Stock sufficient"):(p.getAvailableStock()<=p.getMinimumStockLevel()?"Reorder immediately":"Reorder within 3 days");
            String priority=qty==0?"LOW":p.getAvailableStock()==0?"CRITICAL":"HIGH";
            RestockRecommendation r=new RestockRecommendation(); r.setProduct(p); r.setRecommendedQuantity(qty);
            r.setPredictedDemand(monthlyDemand); r.setAction(action); r.setPriority(priority);
            r.setSuggestedDate(LocalDate.now().plusDays(action.equals("Reorder immediately")?0:3)); result.add(restocks.save(r));
        }
        return result;
    }
}
