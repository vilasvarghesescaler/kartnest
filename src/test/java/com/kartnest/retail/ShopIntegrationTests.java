package com.kartnest.retail;
import com.kartnest.retail.dto.CheckoutRequest;
import com.kartnest.retail.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;
@SpringBootTest(webEnvironment=SpringBootTest.WebEnvironment.RANDOM_PORT)
class ShopIntegrationTests {
 @LocalServerPort int port;
 @Autowired ProductRepository products;
 @Test void catalogIsAvailable() throws Exception {
  try(var client=java.net.http.HttpClient.newHttpClient()){
   var request=java.net.http.HttpRequest.newBuilder(java.net.URI.create("http://localhost:"+port+"/api/products")).GET().build();
   var response=client.send(request,java.net.http.HttpResponse.BodyHandlers.ofString());
   assertThat(response.statusCode()).isEqualTo(200);
   assertThat(response.body()).contains("Wireless Headphones");
  }
 }
 @Test void checkoutCreatesOrder() throws Exception {
  Long id=products.findAll().getFirst().getId();
  var body="{\"customerName\":\"Test Customer\",\"email\":\"test@example.com\",\"address\":\"12 Demo Street\",\"items\":[{\"productId\":"+id+",\"quantity\":1}]}";
  try(var client=java.net.http.HttpClient.newHttpClient()){
   var request=java.net.http.HttpRequest.newBuilder(java.net.URI.create("http://localhost:"+port+"/api/orders")).header("Content-Type","application/json").POST(java.net.http.HttpRequest.BodyPublishers.ofString(body)).build();
   var response=client.send(request,java.net.http.HttpResponse.BodyHandlers.ofString());
   assertThat(response.statusCode()).isEqualTo(201);
   assertThat(response.body()).contains("Test Customer");
  }
 }
}
