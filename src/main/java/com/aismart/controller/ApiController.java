package com.aismart.controller;
import com.aismart.entity.*; import com.aismart.service.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController @RequestMapping("/api")
public class ApiController {
    private final ProductService products; private final InventoryService inventory; private final SalesService sales;
    private final PurchaseService purchases; private final PredictionService predictions; private final AnalyticsService analytics;
    private final RestockService restock;
    public ApiController(ProductService p,InventoryService i,SalesService s,PurchaseService pu,PredictionService pr,AnalyticsService a,RestockService r){products=p;inventory=i;sales=s;purchases=pu;predictions=pr;analytics=a;restock=r;}
    @GetMapping("/health") public Map<String,String> health(){return Map.of("status","UP");}
    @GetMapping("/products") public Object productPage(@RequestParam(defaultValue="")String q,@RequestParam(defaultValue="0")int page){return products.search(q,page,20);}
    @PostMapping("/products") public Product product(@RequestBody Product p){return products.save(p);}
    @DeleteMapping("/products/{id}") public void delete(@PathVariable Long id){products.delete(id);}
    @PostMapping("/inventory/{id}/adjust") public Product adjust(@PathVariable Long id,@RequestParam int quantity,@RequestParam(defaultValue="ADJUSTMENT")StockTransaction.Type type,@RequestParam(defaultValue="")String note){return inventory.adjust(id,quantity,type,note);}
    @PostMapping("/sales") public Sale sale(@RequestBody Map<Long,Integer> quantities){return sales.create(quantities);}
    @GetMapping("/sales") public List<Sale> sales(){return sales.all();}
    @PostMapping("/purchases") public Purchase purchase(@RequestBody Purchase p){return purchases.save(p);}
    @PostMapping("/purchases/{id}/receive") public Purchase receive(@PathVariable Long id){return purchases.receive(id);}
    @GetMapping("/purchases") public List<Purchase> purchases(){return purchases.all();}
    @PostMapping("/predictions/{productId}") public List<DemandPrediction> prediction(@PathVariable Long productId,@RequestParam(defaultValue="30")int horizon){return predictions.predict(products.find(productId).orElseThrow(),horizon);}
    @GetMapping("/predictions") public List<DemandPrediction> predictions(){return predictions.all();}
    @GetMapping("/restock") public List<RestockRecommendation> restock(){return restock.generate();}
    @GetMapping("/analytics/dashboard") public Map<String,Object> dashboard(){return analytics.dashboard();}
    @PostMapping("/assistant") public Map<String,Object> assistant(@RequestBody Map<String,String> body){
        Map<String,Object> stats=analytics.dashboard(); String question=body.getOrDefault("question","").toLowerCase();
        String answer="I can summarize inventory using verified database records.";
        if(question.contains("inventory value")) answer="Current inventory value is "+stats.get("inventoryValue");
        else if(question.contains("low")||question.contains("reorder")) answer=stats.get("lowStock")+" products are at or below their minimum stock level.";
        else if(question.contains("out of stock")) answer=stats.get("outOfStock")+" products are out of stock.";
        return Map.of("answer",answer);
    }
}
