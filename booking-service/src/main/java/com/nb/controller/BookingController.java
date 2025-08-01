package com.nb.controller;

import com.nb.domain.BookingStatus;
import com.nb.domain.PaymentMethod;
import com.nb.dto.*;
import com.nb.mapper.BookingMapper;
import com.nb.modal.Booking;
import com.nb.modal.SalonReport;
import com.nb.responce.PaymentLinkResponse;
import com.nb.service.BookingService;
import com.nb.service.client.PaymentFeignClient;
import com.nb.service.client.SalonFeignClient;
import com.nb.service.client.ServiceOfferingFeignClient;
import com.nb.service.client.UserFeignClient;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;
    private final SalonFeignClient salonFeignClient;
    private final UserFeignClient userFeignClient;
    private final ServiceOfferingFeignClient serviceOfferingFeignClient;
    private final PaymentFeignClient paymentFeignClient;

    @PostMapping
    public ResponseEntity<PaymentLinkResponse> creteBooking(
            @RequestParam Long salonId,
            @RequestParam PaymentMethod paymentMethod,
            @RequestBody BookingRequest bookingRequest,
            @RequestHeader("Authorization") String jwt
    ) throws Exception {

        UserDto userDto=userFeignClient.getUserProfile(jwt).getBody();

        SalonDto salonDto =salonFeignClient.getSalonById(salonId).getBody();




        Set<ServiceDto> serviceDtoSet=serviceOfferingFeignClient.getServicesByIds(bookingRequest.getServiceIds()).getBody();
        if(serviceDtoSet.isEmpty()){
            throw new Exception("service not found");
        }
        Booking booking=bookingService.createBooking(bookingRequest,
                userDto,
                salonDto,
                serviceDtoSet);
        BookingDto bookingDto=BookingMapper.toDto(booking);
        PaymentLinkResponse  res=paymentFeignClient.createPaymentLink(
                jwt,bookingDto,paymentMethod
        ).getBody();

        return new ResponseEntity<>(res, HttpStatus.CREATED);
    }

    @GetMapping("/customer")
    public ResponseEntity<Set<BookingDto>> getBookingByCustomer(
            @RequestHeader("Authorization") String jwt
    ) throws Exception {
        UserDto userDto=userFeignClient.getUserProfile(jwt).getBody();
if(userDto==null || userDto.getId()==null){
    throw new Exception("user not found");
}
        List<Booking> bookings=bookingService.getBookingsByCustomer(1L);
        return ResponseEntity.ok(getBookingDtos(bookings));
    }

    @GetMapping("/salon")
    public ResponseEntity<Set<BookingDto>> getBookingBySalonId(
 @RequestHeader("Authorization") String jwt
    ) throws Exception {

        SalonDto salonDto=salonFeignClient.getSalonByOwnerId(jwt).getBody();

        List<Booking> bookings=bookingService.getBookkingBySalon(salonDto.getId());
        return ResponseEntity.ok(getBookingDtos(bookings));
    }

    private Set<BookingDto> getBookingDtos(List<Booking> bookings){
        return bookings.stream().map(booking->{
                    return BookingMapper.toDto(booking);
                }).collect(Collectors.toSet());
    }


    @GetMapping("/{bookingId}")
    public ResponseEntity<BookingDto> getBookingById(@PathVariable Long bookingId) throws Exception {
        Booking booking=bookingService.getBookingById(bookingId);
        return ResponseEntity.ok(BookingMapper.toDto(booking));
    }


    @PutMapping("/{bookingId}/status")
    public ResponseEntity<BookingDto> getBookingById(@PathVariable Long bookingId,
                                                     @RequestParam BookingStatus status) throws Exception {
        Booking booking=bookingService.updateBooking(status,bookingId);
        return ResponseEntity.ok(BookingMapper.toDto(booking));
    }

    @GetMapping("/slots/salon/{salonId}/date/{date}")
    public ResponseEntity<List<BookingSlotDto>> getBookedSlots(
            @PathVariable Long salonId,
            @RequestParam(required = false) LocalDate date
            ) throws Exception {
        List<Booking> bookings=bookingService.getBookingByDate(date,salonId);


        List<BookingSlotDto> slotDtos=bookings.stream().map((booking)->{
           BookingSlotDto bookingSlotDto=new BookingSlotDto();
           bookingSlotDto.setStartTime(booking.getStartTime());
           bookingSlotDto.setEndTime(booking.getEndTime());
           return bookingSlotDto;
       }).collect(Collectors.toList());
        return ResponseEntity.ok(slotDtos);
    }

    @GetMapping("/report/{salonId}")
    public ResponseEntity<SalonReport> getSalonReport(@RequestHeader("Authorization") String jwt
    ) throws Exception {

        SalonDto salonDto=salonFeignClient.getSalonByOwnerId(jwt).getBody();
        if(salonDto==null){
            throw new Exception("salon not found");
        }
        SalonReport salonReport=bookingService.getSalonReport(salonDto.getId());
        return ResponseEntity.ok(salonReport);
    }


}
