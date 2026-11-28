package com.kartnest.retail.repository;
import com.kartnest.retail.model.ShopOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import java.util.List;
import java.util.Optional;
public interface OrderRepository extends JpaRepository<ShopOrder,Long> {
 @EntityGraph(attributePaths="items") List<ShopOrder> findAllByOrderByCreatedAtDesc();
 @Override @EntityGraph(attributePaths="items") Optional<ShopOrder> findById(Long id);
}
