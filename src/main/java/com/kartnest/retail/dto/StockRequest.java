package com.kartnest.retail.dto;
import jakarta.validation.constraints.Min;
public record StockRequest(@Min(0) int stock) {}
