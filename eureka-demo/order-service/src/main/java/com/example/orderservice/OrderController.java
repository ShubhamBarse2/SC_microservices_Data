package com.example.orderservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/order")
public class OrderController {

    private final RestClient restClient;

    public OrderController(RestClient.Builder builder) {
        this.restClient = builder.build();
    }

    @GetMapping
    public String createOrder() {
        String productInfo = restClient.get()
                .uri("http://product-service/product")
                .retrieve()
                .body(String.class);

        return "Order placed -> " + productInfo;
    }
}
