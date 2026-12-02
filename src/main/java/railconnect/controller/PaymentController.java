package railconnect.controller;

import railconnect.entity.Payment;
import railconnect.service.PaymentService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/{bookingId}")
    public Payment processPayment(
            @PathVariable int bookingId,
            @RequestParam String method) {

        return paymentService.processPayment(bookingId, method);
    }
}