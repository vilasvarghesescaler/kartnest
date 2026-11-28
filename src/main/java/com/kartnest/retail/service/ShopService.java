package com.kartnest.retail.service;
import com.kartnest.retail.dto.CheckoutRequest;
import com.kartnest.retail.model.*;
import com.kartnest.retail.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.util.*;
@Service
public class ShopService {
 private final ProductRepository products; private final OrderRepository orders;
 public ShopService(ProductRepository products,OrderRepository orders){this.products=products;this.orders=orders;}
 @Transactional(readOnly=true) public List<Product> products(String search){return search==null||search.isBlank()?products.findAll():products.findByNameContainingIgnoreCaseOrCategoryContainingIgnoreCaseOrderByIdAsc(search,search);}
 @Transactional(readOnly=true) public Product product(Long id){return products.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found"));}
 @Transactional public Product createProduct(Product input){return products.save(new Product(input.getName(),input.getCategory(),input.getDescription(),input.getPrice(),input.getStock(),input.getImage()));}
 @Transactional public Product updateStock(Long id,int stock){Product p=product(id);p.setStock(stock);return products.save(p);}
 @Transactional public ShopOrder checkout(CheckoutRequest req){
  Map<Long,Integer> quantities=new LinkedHashMap<>();
  for(var item:req.items()) quantities.merge(item.productId(),item.quantity(),Integer::sum);
  ShopOrder order=new ShopOrder();order.setCustomerName(req.customerName());order.setEmail(req.email());order.setAddress(req.address());
  BigDecimal total=BigDecimal.ZERO;
  for(var entry:quantities.entrySet()){
   Product product=product(entry.getKey());int quantity=entry.getValue();
   if(quantity>product.getStock()) throw new ResponseStatusException(HttpStatus.CONFLICT,"Insufficient stock for "+product.getName());
   product.setStock(product.getStock()-quantity);
   OrderLine line=new OrderLine(product.getId(),product.getName(),quantity,product.getPrice());order.addItem(line);
   total=total.add(line.getLineTotal());
  }
  order.setTotal(total);return orders.save(order);
 }
 @Transactional(readOnly=true) public List<ShopOrder> orders(){return orders.findAllByOrderByCreatedAtDesc();}
 @Transactional(readOnly=true) public ShopOrder order(Long id){return orders.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Order not found"));}
}
