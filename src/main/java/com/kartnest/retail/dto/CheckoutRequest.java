package com.kartnest.retail.dto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.List;
public record CheckoutRequest(
 @NotBlank String customerName,
 @NotBlank @Email String email,
 @NotBlank String address,
 @NotEmpty List<@Valid Item> items
){ public record Item(@NotNull Long productId,@Min(1) int quantity){} }
