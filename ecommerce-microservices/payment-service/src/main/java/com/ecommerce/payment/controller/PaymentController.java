package com.ecommerce.payment.controller;
import com.ecommerce.payment.entity.Payment;
import com.ecommerce.payment.repository.PaymentRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    private final PaymentRepository repository;
    public PaymentController(PaymentRepository repository) { this.repository = repository; }

    @PostMapping
    public ResponseEntity<Payment> processPayment(@RequestBody Payment payment) {
        if (payment.getAmount() == null || payment.getAmount().signum() <= 0) {
            payment.setStatus("FAILED");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(repository.save(payment));
        }
        payment.setStatus("COMPLETED");
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(payment));
    }

    @GetMapping
    public List<Payment> findAll() { return repository.findAll(); }

    @GetMapping("/order/{orderId}")
    public Payment findByOrderId(@PathVariable Long orderId) {
        return repository.findByOrderId(orderId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Payment not found"));
    }
}
