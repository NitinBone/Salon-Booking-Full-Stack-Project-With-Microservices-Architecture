package com.nb.service;

import com.nb.domain.PaymentMethod;
import com.nb.modal.PaymentOrder;
import com.nb.payload.Responce.PaymentLinkResponse;
import com.nb.payload.dto.BookingDto;
import com.nb.payload.dto.UserDto;
import com.nb.payload.Responce.PaymentLinkResponse;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;

public interface PaymentService{

PaymentLinkResponse createOrder(UserDto user,
                                BookingDto booking,
                                PaymentMethod paymentMethod) throws RazorpayException, StripeException;

PaymentOrder getPaymentOrderById(Long id) throws Exception;

PaymentOrder getPaymentOrderByPaymentId(String paymentId);

PaymentLink createRazorpayPaymnetLink(UserDto user,Long amount,Long orderId) throws RazorpayException;

String createStripePaymentLink(UserDto user,Long amount,Long orderId) throws StripeException;

Boolean proceedPayment(PaymentOrder paymentOrder,String paymentId,String paymentLinkId) throws RazorpayException;
}
