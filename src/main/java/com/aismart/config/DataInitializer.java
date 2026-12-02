package com.aismart.config;
import com.aismart.entity.*; import com.aismart.repository.*;
import org.springframework.boot.CommandLineRunner; import org.springframework.context.annotation.Bean; import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.math.BigDecimal;

@Configuration
public class DataInitializer {
    @Bean CommandLineRunner seed(UserRepository users,PasswordEncoder encoder,CategoryRepository categories,SupplierRepository suppliers,ProductRepository products){
        return args->{
            if(users.count()==0){
                User admin=new User(); admin.setUsername("admin"); admin.setEmail("admin@aismart.local"); admin.setFullName("System Administrator"); admin.setRole(User.Role.ADMIN); admin.setPassword(encoder.encode("admin123")); users.save(admin);
            }
            if(categories.count()==0) {Category c=new Category();c.setName("General");categories.save(c);}
            if(suppliers.count()==0) {Supplier s=new Supplier();s.setName("Default Supplier");s.setLeadTimeDays(7);suppliers.save(s);}
            if(products.count()==0){
                Category c=categories.findAll().get(0); Supplier s=suppliers.findAll().get(0);
                for(int i=1;i<=5;i++){Product p=new Product();p.setSku("SKU-"+String.format("%04d",i));p.setName("Inventory Product "+i);p.setCategory(c);p.setSupplier(s);p.setPurchasePrice(BigDecimal.valueOf(10+i));p.setSellingPrice(BigDecimal.valueOf(18+i*2));p.setAvailableStock(i==1?0:20+i*5);p.setMinimumStockLevel(15);p.setMaximumStockLevel(200);products.save(p);}
            }
        };
    }
}
