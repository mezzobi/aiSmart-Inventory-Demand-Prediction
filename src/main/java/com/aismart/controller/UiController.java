package com.aismart.controller;
import com.aismart.entity.*; import com.aismart.service.*;
import org.springframework.stereotype.Controller; import org.springframework.ui.Model; import org.springframework.web.bind.annotation.*;
import java.util.Map;

@Controller
public class UiController {
    private final AnalyticsService analytics; private final ProductService products; private final RestockService restock;
    private final SupplierService supplier; private final PurchaseService purchases; private final PredictionService predictions;
    public UiController(AnalyticsService a,ProductService p,RestockService r,SupplierService s,PurchaseService pu,PredictionService pr){analytics=a;products=p;restock=r;supplier=s;purchases=pu;predictions=pr;}
    @GetMapping("/") public String dashboard(Model m){m.addAttribute("stats",analytics.dashboard()); return "dashboard";}
    @GetMapping("/products") public String products(@RequestParam(defaultValue="")String q,@RequestParam(defaultValue="0")int page,Model m){m.addAttribute("page",products.search(q,page,10));m.addAttribute("categories",products.categories());m.addAttribute("suppliers",products.suppliers());return "products";}
    @PostMapping("/products") public String save(Product p,@RequestParam(required=false)Long categoryId,@RequestParam(required=false)Long supplierId){if(categoryId!=null)p.setCategory(products.categories().stream().filter(c->c.getId().equals(categoryId)).findFirst().orElse(null));if(supplierId!=null)p.setSupplier(products.suppliers().stream().filter(s->s.getId().equals(supplierId)).findFirst().orElse(null));products.save(p);return "redirect:/products";}
    @GetMapping("/inventory") public String inventory(Model m){m.addAttribute("products",products.all());return "inventory";}
    @GetMapping("/restock") public String restock(Model m){m.addAttribute("recommendations",restock.generate());return "restock";}
    @GetMapping("/suppliers") public String suppliers(Model m){m.addAttribute("suppliers",supplier.all());return "suppliers";}
    @PostMapping("/suppliers") public String saveSupplier(Supplier s){supplier.save(s);return "redirect:/suppliers";}
    @GetMapping("/purchases") public String purchases(Model m){m.addAttribute("purchases",purchases.all());m.addAttribute("suppliers",supplier.all());m.addAttribute("products",products.all());return "purchases";}
    @GetMapping("/predictions") public String predictions(Model m){m.addAttribute("products",products.all());m.addAttribute("predictions",predictions.all());return "predictions";}
    @GetMapping("/analytics") public String analytics(Model m){m.addAttribute("stats",analytics.dashboard());return "analytics";}
    @GetMapping("/assistant") public String assistant(){return "assistant";}
}
