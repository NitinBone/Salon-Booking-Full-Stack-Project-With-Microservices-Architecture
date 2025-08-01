package com.nb.controller;


import com.nb.dto.BookingDto;
import com.nb.dto.NotificationDto;
import com.nb.mapper.NotificationMapper;
import com.nb.modal.Notification;
import com.nb.service.NotificationService;
import com.nb.service.client.BookingFeignClient;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/notifications/salon-owner")
@RequiredArgsConstructor
public class SalonNotificationController {

    private final NotificationService notificationService;
    private final BookingFeignClient bookingFeignClient;

    @GetMapping("/salon/{salonId}")
    public ResponseEntity<List<NotificationDto>> getNotificationsBySalonId(
            @PathVariable Long salonId
    ) throws Exception {

        List<Notification> notifications=notificationService.getAllNotificationBySalonId(salonId);
        if (notifications==null){
            throw new Exception("notification are not comes");
        }

        List<NotificationDto> notificationDtos= notifications.stream()
                .map((notification)->{
                    BookingDto bookingDto= null;
                    try {
                        bookingDto = bookingFeignClient.getBookingById(notification.getBookingId()).getBody();
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }

                    return NotificationMapper.toDto(notification,bookingDto);
                }).collect(Collectors.toList());
        return ResponseEntity.ok(notificationDtos);
    }
}
