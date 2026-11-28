package com.kartnest.retail.repository;
import com.kartnest.retail.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ProductRepository extends JpaRepository<Product,Long> {
 List<Product> findByNameContainingIgnoreCaseOrCategoryContainingIgnoreCaseOrderByIdAsc(String name,String category);
}
