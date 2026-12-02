package com.aismart.service;
import com.aismart.entity.*; import com.aismart.repository.*; import org.springframework.beans.factory.annotation.Value; import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.time.*; import java.util.*;

@Service
public class PredictionService {
    private final PredictionRepository predictions; private final SaleItemRepository saleItems;
    private final RestTemplate rest=new RestTemplate();
    @Value("${ml.api.url:http://localhost:8000}") private String mlUrl;
    public PredictionService(PredictionRepository p,SaleItemRepository s){predictions=p;saleItems=s;}
    public List<DemandPrediction> predict(Product p,int horizon){
        Map<String,Object> request=new HashMap<>();
        request.put("product_id",p.getId()); request.put("horizon_days",horizon);
        request.put("category",p.getCategory()==null?"":p.getCategory().getName());
        request.put("current_inventory",p.getAvailableStock());
        request.put("history",saleItems.findByProductId(p.getId()).stream().map(i->i.getQuantity()).toList());
        Double quantity=null; String status="UNRELIABLE";
        try{
            Map<?,?> response=rest.postForObject(mlUrl+"/api/ml/predict",request,Map.class);
            if(response!=null && response.get("predicted_quantity")!=null){quantity=((Number)response.get("predicted_quantity")).doubleValue();Object statusValue=response.get("status");status=statusValue==null?"ESTIMATED":String.valueOf(statusValue); }
        }catch(Exception ex){ /* Explicit status avoids false ML output */ }
        DemandPrediction result=new DemandPrediction(); result.setProduct(p); result.setHorizonDays(horizon);
        result.setPredictedQuantity(quantity); result.setStatus(status); result.setPredictedFor(LocalDate.now().plusDays(horizon)); predictions.save(result);
        return List.of(result);
    }
    public List<DemandPrediction> all(){return predictions.findAll();}
}
