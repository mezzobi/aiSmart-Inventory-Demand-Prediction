package com.aismart.service;
import com.aismart.entity.*; import com.aismart.repository.*; import org.springframework.stereotype.Service;
import org.springframework.data.domain.*;
import java.util.*;

@Service
public class ProductService {
    private final ProductRepository products; private final CategoryRepository categories; private final SupplierRepository suppliers;
    public ProductService(ProductRepository p,CategoryRepository c,SupplierRepository s){products=p;categories=c;suppliers=s;}
    public Page<Product> search(String q,int page,int size){return q==null||q.isBlank()?products.findAll(PageRequest.of(page,size)):products.findByNameContainingIgnoreCase(q,PageRequest.of(page,size));}
    public Optional<Product> find(Long id){return products.findById(id);} public List<Product> all(){return products.findAll();}
    public Product save(Product p){return products.save(p);}
    public void delete(Long id){products.deleteById(id);}
    public List<Category> categories(){return categories.findAll();}
    public List<Supplier> suppliers(){return suppliers.findAll();}
}
