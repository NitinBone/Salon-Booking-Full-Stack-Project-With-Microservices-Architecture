package com.nb.service.impl;

import com.nb.domain.PaymentMethod;
import com.nb.domain.PaymentOrderStatus;
import com.nb.modal.PaymentOrder;
import com.nb.payload.Responce.PaymentLinkResponse;
import com.nb.payload.dto.BookingDto;
import com.nb.payload.dto.UserDto;
import com.nb.repository.PaymentOrderRepository;
import com.nb.service.PaymentService;
import com.razorpay.Payment;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentOrderRepository paymentOrderRepository;

    @Value("${stripe.api.secret}")
    private String stripeSecretKey;

    @Value("${razorpay.api.key}")
    private String razorpayApiKey;

    @Value("${razorpay.api.secret}")
    private String razorpayApiSecretKey;

    /* Initialise Stripe once */
    @PostConstruct
    void initStripe() {
        Stripe.apiKey = stripeSecretKey;
    }

    @Override
    public PaymentLinkResponse createOrder(UserDto user,
                                           BookingDto booking,
                                           PaymentMethod paymentMethod) throws RazorpayException, StripeException {
       Long amount=(long) booking.getTotalPrice();
       PaymentOrder order=new PaymentOrder();
       order.setAmount(amount);
       order.setPaymentMethod(paymentMethod);
       order.setBookingId(booking.getId());
       order.setSalonId(booking.getSalonId());
       order.setUserId(user.getId());
       PaymentOrder savedOrder=paymentOrderRepository.save(order);

       PaymentLinkResponse PaymentLinkResponse=new PaymentLinkResponse();

       if(paymentMethod.equals(PaymentMethod.RAZORPAY)){
           PaymentLink payment =createRazorpayPaymnetLink(user,
                   savedOrder.getAmount(),
                   savedOrder.getId());

           String paymentUrl=payment.get("short_url");
           String paymentUrlId=payment.get("id");
           PaymentLinkResponse.setPayment_link_url(paymentUrl);
           PaymentLinkResponse.setPayment_link_id(paymentUrlId);
           savedOrder.setPaymentLinkId(paymentUrlId);

           paymentOrderRepository.save(savedOrder);
       }else{
           String paymentUrl=createStripePaymentLink(user,
                   savedOrder.getAmount(),
                   savedOrder.getId());
           PaymentLinkResponse.setPayment_link_url(paymentUrl);
       }

        return PaymentLinkResponse;
    }

    @Override
    public PaymentOrder getPaymentOrderById(Long id) throws Exception {
        PaymentOrder paymentOrder=paymentOrderRepository.findById(id).orElseThrow(null);
        if (paymentOrder==null){
            throw new Exception("Payment order not found");
        }
        return paymentOrder;
    }

    @Override
    public PaymentOrder getPaymentOrderByPaymentId(String paymentId) {
        return paymentOrderRepository.findByPaymentLinkId(paymentId);
    }

    @Override
    public PaymentLink createRazorpayPaymnetLink(UserDto user,
                                                 Long Amount,
                                                 Long orderId) throws RazorpayException {
       Long amount = Amount*100;
           RazorpayClient razorpay=new RazorpayClient(razorpayApiKey,razorpayApiSecretKey);
        JSONObject paymentLinkRequest=new JSONObject();
        paymentLinkRequest.put("amount",amount);
        paymentLinkRequest.put("currency","INR");

        JSONObject customer=new JSONObject();
        customer.put("name",user.getFullname());
        customer.put("email",user.getEmail());

        paymentLinkRequest.put("customer",customer);

        JSONObject notify=new JSONObject();
        notify.put("email",true);


        paymentLinkRequest.put("notify",notify);
        paymentLinkRequest.put("reminder_enable",true);

        paymentLinkRequest.put("callback_url","http://localhost:3000/payment-success/"+orderId);

        paymentLinkRequest.put("callback_method","get");

        return razorpay.paymentLink.create(paymentLinkRequest);

    }

    @Override
    public String createStripePaymentLink(UserDto user,
                                          Long amount,
                                          Long orderId) throws StripeException {

        Stripe.apiKey = stripeSecretKey;

        SessionCreateParams params = SessionCreateParams.builder()
                .addPaymentMethodType(SessionCreateParams.PaymentMethodType.CARD)
                .setMode(SessionCreateParams.Mode.PAYMENT)
                .setSuccessUrl("http://localhost:3000/payment-success/"+orderId)
                .setCancelUrl("http://localhost:3000/payment/cancel")
                .addLineItem(SessionCreateParams.LineItem.builder()
                        .setQuantity(1L)
                        .setPriceData(SessionCreateParams.LineItem.PriceData.builder()
                                .setCurrency("usd")
                                .setUnitAmount(amount*100)
                                .setProductData(SessionCreateParams
                                        .LineItem
                                        .PriceData
                                        .ProductData
                                        .builder()
                                        .setName("Top up wallet")
                                        .build()
                                ).build()
                        ).build()
                ).build();

        Session session = Session.create(params);

        return session.getUrl();
    }

    @Override
    public Boolean proceedPayment(PaymentOrder paymentOrder, String paymentId, String paymentLinkId) throws RazorpayException {
       if(paymentOrder.getStatus().equals(PaymentOrderStatus.PENDING)){
           if(paymentOrder.getPaymentMethod().equals(PaymentMethod.RAZORPAY)){
               RazorpayClient razorpay=new RazorpayClient(razorpayApiKey,razorpayApiSecretKey);
               Payment payment=razorpay.payments.fetch(paymentId);
               Integer amount=payment.get("amount");
               String status=payment.get("status");

               if(status.equals("captured")){
                   // produce kafka event
                   paymentOrder.setStatus(PaymentOrderStatus.SUCCESS);
                   paymentOrderRepository.save(paymentOrder);
                   return true;
               }
               return false;
           }
           else{
               paymentOrder.setStatus(PaymentOrderStatus.SUCCESS);
               paymentOrderRepository.save(paymentOrder);
               return true;
           }
       }
        return false;
    }
}
