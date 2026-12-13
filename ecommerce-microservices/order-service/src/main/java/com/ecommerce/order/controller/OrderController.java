package com.ecommerce.order.controller;
import com.ecommerce.order.client.*;
import com.ecommerce.order.entity.Order;
import com.ecommerce.order.repository.OrderRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderRepository orderRepository;
    private final CustomerClient customerClient;
    private final ProductClient productClient;
    private final PaymentClient paymentClient;

    public OrderController(OrderRepository orderRepository, CustomerClient customerClient, ProductClient productClient, PaymentClient paymentClient) {
        this.orderRepository = orderRepository;
        this.customerClient = customerClient;
        this.productClient = productClient;
        this.paymentClient = paymentClient;
    }

    public record CreateOrderRequest(Long customerId, Long productId, Integer quantity, String paymentMethod) {}

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody CreateOrderRequest req) {
        if (req.quantity() == null || req.quantity() <= 0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid quantity");
        customerClient.getCustomer(req.customerId());
        var product = productClient.getProduct(req.productId());
        productClient.reserveStock(req.productId(), req.quantity());

        BigDecimal total = product.price().multiply(BigDecimal.valueOf(req.quantity()));
        Order order = new Order();
        order.setCustomerId(req.customerId());
        order.setProductId(req.productId());
        order.setQuantity(req.quantity());
        order.setTotalAmount(total);
        order.setOrderStatus("PENDING_PAYMENT");
        order = orderRepository.save(order);

        try {
            var paymentRes = paymentClient.processPayment(new PaymentClient.PaymentRequestDto(
                    order.getId(), req.customerId(), total, req.paymentMethod() != null ? req.paymentMethod() : "CARD"));
            order.setPaymentStatus(paymentRes.status());
            order.setOrderStatus("COMPLETED".equalsIgnoreCase(paymentRes.status()) ? "CONFIRMED" : "FAILED");
        } catch (Exception ex) {
            productClient.releaseStock(req.productId(), req.quantity());
            order.setPaymentStatus("FAILED");
            order.setOrderStatus("CANCELLED");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(orderRepository.save(order));
    }

    @GetMapping
    public List<Order> findAll() { return orderRepository.findAll(); }

    @GetMapping("/{id}")
    public Order findById(@PathVariable Long id) {
        return orderRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));
    }
}
