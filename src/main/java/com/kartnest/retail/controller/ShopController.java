package com.kartnest.retail.controller;
import com.kartnest.retail.dto.*;
import com.kartnest.retail.model.*;
import com.kartnest.retail.service.ShopService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api")
public class ShopController {
 private final ShopService service;
 public ShopController(ShopService service){this.service=service;}
 @GetMapping("/products") public List<Product> products(@RequestParam(required=false) String search){return service.products(search);}
 @GetMapping("/products/{id}") public Product product(@PathVariable Long id){return service.product(id);}
 @PostMapping("/products") public ResponseEntity<Product> add(@Valid @RequestBody Product product){return ResponseEntity.status(HttpStatus.CREATED).body(service.createProduct(product));}
 @PutMapping("/products/{id}/stock") public Product stock(@PathVariable Long id,@Valid @RequestBody StockRequest request){return service.updateStock(id,request.stock());}
 @PostMapping("/orders") public ResponseEntity<ShopOrder> checkout(@Valid @RequestBody CheckoutRequest request){return ResponseEntity.status(HttpStatus.CREATED).body(service.checkout(request));}
 @GetMapping("/orders") public List<ShopOrder> orders(){return service.orders();}
 @GetMapping("/orders/{id}") public ShopOrder order(@PathVariable Long id){return service.order(id);}
 @GetMapping("/health") public Map<String,String> health(){return Map.of("status","UP");}
}
