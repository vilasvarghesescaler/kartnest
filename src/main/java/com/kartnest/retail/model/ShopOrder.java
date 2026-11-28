package com.kartnest.retail.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
@Entity @Table(name="shop_orders")
public class ShopOrder {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String customerName;
 private String email;
 private String address;
 private Instant createdAt=Instant.now();
 @Column(precision=12,scale=2) private BigDecimal total;
 @Enumerated(EnumType.STRING) private OrderStatus status=OrderStatus.PLACED;
 @OneToMany(mappedBy="order",cascade=CascadeType.ALL,orphanRemoval=true) private List<OrderLine> items=new ArrayList<>();
 public void addItem(OrderLine item){items.add(item);item.setOrder(this);}
 public Long getId(){return id;} public String getCustomerName(){return customerName;} public void setCustomerName(String v){customerName=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getAddress(){return address;} public void setAddress(String v){address=v;}
 public Instant getCreatedAt(){return createdAt;} public BigDecimal getTotal(){return total;} public void setTotal(BigDecimal v){total=v;}
 public OrderStatus getStatus(){return status;} public void setStatus(OrderStatus v){status=v;}
 public List<OrderLine> getItems(){return items;}
}
