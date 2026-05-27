package com.example.paymentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
public class PaymentController2 {

    @GetMapping("/status")
    public String status() {
        return "Payment successful";
    }
}