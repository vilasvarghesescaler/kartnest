package com.kartnest.retail.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
@Entity
@Table(name="products")
public class Product {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank private String name;
 @NotBlank private String category;
 @NotBlank @Column(length=1200) private String description;
 @NotNull @DecimalMin("0.00") @Column(precision=12,scale=2) private BigDecimal price;
 @Min(0) private int stock;
 private String image;
 @Version private Long version;
 public Product() {}
 public Product(String name,String category,String description,BigDecimal price,int stock,String image){this.name=name;this.category=category;this.description=description;this.price=price;this.stock=stock;this.image=image;}
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal v){price=v;}
 public int getStock(){return stock;} public void setStock(int v){stock=v;}
 public String getImage(){return image;} public void setImage(String v){image=v;}
 public Long getVersion(){return version;}
}
