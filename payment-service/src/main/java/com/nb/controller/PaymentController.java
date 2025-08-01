package com.nb.controller;

import com.nb.domain.PaymentMethod;
import com.nb.modal.PaymentOrder;
import com.nb.payload.Responce.PaymentLinkResponse;
import com.nb.payload.dto.BookingDto;
import com.nb.payload.dto.UserDto;
import com.nb.service.PaymentService;
import com.nb.service.client.UserFeignClient;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;
    private final UserFeignClient userFeignClient;

    @PostMapping("/create")
    public ResponseEntity<PaymentLinkResponse> createPaymentLinkResponse(
            @RequestHeader("Authorization") String jwt,
            @RequestBody BookingDto booking,
            @RequestParam PaymentMethod paymentMethod
            ) throws Exception {
        UserDto user =userFeignClient.getUserProfile(jwt).getBody();

        PaymentLinkResponse res=paymentService.createOrder(user,booking,paymentMethod);

        return ResponseEntity.ok(res);
    }

    @GetMapping("/{paymentOrderId}")
    public ResponseEntity<PaymentOrder> getPaymentOrderById(
            @PathVariable Long paymentOrderId
    ) throws Exception {

        PaymentOrder paymentOrder=paymentService.getPaymentOrderById(paymentOrderId);

        return ResponseEntity.ok(paymentOrder);
    }


    @PatchMapping("/proceed")
    public ResponseEntity<Boolean> proceedPayment(
            @RequestParam String paymentId,
            @RequestParam String paymentLinkId
    ) throws Exception {

        PaymentOrder paymentOrder=paymentService.getPaymentOrderByPaymentId(paymentLinkId);

        Boolean res=paymentService.proceedPayment(paymentOrder,paymentId,paymentLinkId);

        return ResponseEntity.ok(res);
    }
}
