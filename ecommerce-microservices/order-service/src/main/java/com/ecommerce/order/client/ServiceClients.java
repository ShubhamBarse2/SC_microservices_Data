package com.ecommerce.order.client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

@FeignClient(name = "customer-service")
interface CustomerClient {
    @GetMapping("/api/customers/{id}")
    CustomerDto getCustomer(@PathVariable("id") Long id);
    record CustomerDto(Long id, String name, String email) {}
}

@FeignClient(name = "product-service")
interface ProductClient {
    @GetMapping("/api/products/{id}")
    ProductDto getProduct(@PathVariable("id") Long id);
    @PostMapping("/api/products/{id}/reserve")
    ProductDto reserveStock(@PathVariable("id") Long id, @RequestParam("quantity") Integer quantity);
    @PostMapping("/api/products/{id}/release")
    ProductDto releaseStock(@PathVariable("id") Long id, @RequestParam("quantity") Integer quantity);
    record ProductDto(Long id, String sku, String name, BigDecimal price, Integer stockQuantity) {}
}

@FeignClient(name = "payment-service")
interface PaymentClient {
    @PostMapping("/api/payments")
    PaymentResponseDto processPayment(@RequestBody PaymentRequestDto request);
    record PaymentRequestDto(Long orderId, Long customerId, BigDecimal amount, String paymentMethod) {}
    record PaymentResponseDto(Long id, Long orderId, String status, String transactionReference) {}
}
