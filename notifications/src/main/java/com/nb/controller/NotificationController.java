package com.nb.controller;

import com.nb.dto.BookingDto;
import com.nb.dto.NotificationDto;
import com.nb.mapper.NotificationMapper;
import com.nb.modal.Notification;
import com.nb.service.NotificationService;
import com.nb.service.client.BookingFeignClient;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;
    private final BookingFeignClient bookingFeignClient;

    @PostMapping
    public ResponseEntity<NotificationDto> createNotification(
            @RequestBody Notification notification
            ) throws Exception {
        return ResponseEntity.ok(notificationService.createNotification(notification));
    }



    @GetMapping("/user/{userId}")
    public ResponseEntity<List<NotificationDto>> getNotificationsByUserId(
            @PathVariable Long userId
    ) throws Exception {

        List<Notification> notifications=notificationService.getAllNotificationsByUserId(userId);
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



    @PutMapping("/{notificationId}/read")
    public ResponseEntity<NotificationDto> markNotificationAsRead(
            @PathVariable Long notificationId
    ) throws Exception {
        Notification notification=notificationService.markNotificationAsRead(notificationId);
        BookingDto bookingDto=bookingFeignClient.getBookingById(notificationId).getBody();
        return ResponseEntity.ok(NotificationMapper.toDto(notification,bookingDto));
    }
}
