package com.kartnest.retail.config;
import com.kartnest.retail.model.Product;
import com.kartnest.retail.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.math.BigDecimal;
import java.util.List;
@Configuration
public class SampleData {
 @Bean CommandLineRunner seed(ProductRepository repo){return args->{if(repo.count()==0)repo.saveAll(List.of(
  new Product("Wireless Headphones","Electronics","Comfortable over-ear wireless headphones",new BigDecimal("2499.00"),18,"🎧"),
  new Product("Travel Backpack","Accessories","Durable everyday backpack with laptop compartment",new BigDecimal("1599.00"),24,"🎒"),
  new Product("Coffee Mug","Home","Ceramic mug for your morning coffee",new BigDecimal("399.00"),45,"☕"),
  new Product("Running Shoes","Fashion","Lightweight running shoes",new BigDecimal("2999.00"),12,"👟"),
  new Product("Smart Watch","Electronics","Fitness tracking smartwatch",new BigDecimal("3999.00"),10,"⌚"),
  new Product("Desk Lamp","Home","Adjustable LED desk lamp",new BigDecimal("899.00"),28,"💡")
 ));};}
}
