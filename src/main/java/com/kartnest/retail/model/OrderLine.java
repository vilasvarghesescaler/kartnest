package com.kartnest.retail.model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity @Table(name="order_lines")
public class OrderLine {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="order_id") @JsonIgnore private ShopOrder order;
 private Long productId; private String productName; private int quantity;
 @Column(precision=12,scale=2) private BigDecimal unitPrice;
 @Column(precision=12,scale=2) private BigDecimal lineTotal;
 public OrderLine(){}
 public OrderLine(Long productId,String productName,int quantity,BigDecimal unitPrice){this.productId=productId;this.productName=productName;this.quantity=quantity;this.unitPrice=unitPrice;this.lineTotal=unitPrice.multiply(BigDecimal.valueOf(quantity));}
 public Long getId(){return id;} public Long getProductId(){return productId;} public String getProductName(){return productName;}
 public int getQuantity(){return quantity;} public BigDecimal getUnitPrice(){return unitPrice;} public BigDecimal getLineTotal(){return lineTotal;}
 public ShopOrder getOrder(){return order;} public void setOrder(ShopOrder v){order=v;}
}
