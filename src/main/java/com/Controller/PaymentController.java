package com.Controller;

import com.DTO.PaymentRequest;
import com.DTO.PaymentResponse;
import com.Enum.PaymentStatus;
import com.Service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/{appointmentId}")
    public ResponseEntity<PaymentResponse> createPayment(
            @PathVariable Long appointmentId,
            @Valid @RequestBody PaymentRequest paymentRequest
            ){

        return ResponseEntity.ok(paymentService.createPayment(appointmentId,paymentRequest));
    }

    @PatchMapping("/{paymentId}/status")
    public ResponseEntity<PaymentResponse> updateStatus(
            @PathVariable Long paymentId,
            @RequestParam PaymentStatus status
            ){
        return ResponseEntity.ok(paymentService.updateStatus(paymentId,status));
    }
}
