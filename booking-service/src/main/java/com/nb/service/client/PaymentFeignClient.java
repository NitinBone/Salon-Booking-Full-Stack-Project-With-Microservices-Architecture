package com.nb.service.client;

import com.nb.domain.PaymentMethod;
import com.nb.dto.BookingDto;
import com.nb.exception.UserException;
import com.nb.modal.Booking;
import com.nb.responce.PaymentLinkResponse;
import com.razorpay.RazorpayException;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;


@FeignClient("PAYMENT-SERVICE")
public interface PaymentFeignClient {

    @PostMapping("/api/payments/create")
    public ResponseEntity<PaymentLinkResponse> createPaymentLink(
            @RequestHeader("Authorization") String jwt,
            @RequestBody BookingDto bookingDto,
            @RequestParam PaymentMethod paymentMethod) throws UserException,
            RazorpayException;
}