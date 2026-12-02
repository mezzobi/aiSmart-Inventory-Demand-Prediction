package com.aismart.service;
import com.aismart.entity.Supplier; import com.aismart.repository.SupplierRepository; import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class SupplierService {
    private final SupplierRepository suppliers;
    public SupplierService(SupplierRepository suppliers){this.suppliers=suppliers;}
    public List<Supplier> all(){return suppliers.findAll();}
    public Supplier save(Supplier supplier){return suppliers.save(supplier);}
    public void delete(Long id){suppliers.deleteById(id);}
}
