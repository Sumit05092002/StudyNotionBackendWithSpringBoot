package com.example.StudyNotionBackend.Controller;

import com.example.StudyNotionBackend.DTOS.PaymentRequest;
import com.example.StudyNotionBackend.Service.PaymentService;
import com.razorpay.Order;
import com.razorpay.RazorpayException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class PaymentController {

    @Autowired
    PaymentService service;

    @PostMapping("/Student/createOrder")
    public ResponseEntity<Order> createOrder(@Valid @RequestBody PaymentRequest req) throws RazorpayException {
        Order order =service.createOrder(req);
        return ResponseEntity.status(HttpStatus.OK).body(order);
    }

    @PostMapping("/verifyPaymentSignature")
    public ResponseEntity<String> verifyPaymentSignature(@RequestBody Map<String,String> data) throws RazorpayException {
        String signature = data.get("razorpay_signature");
        String order_id = data.get("razorpay_order_id");
        String payment_id = data.get("razorpay_payment_id");

        service.verifyPaymentSignature(signature,order_id,payment_id);
        return ResponseEntity.status(HttpStatus.OK).body("Payment verified and user enrolled in the course");
    }
}
