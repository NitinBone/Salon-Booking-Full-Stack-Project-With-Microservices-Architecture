package com.nb.service.impl;

import com.nb.dto.BookingDto;
import com.nb.dto.NotificationDto;
import com.nb.mapper.NotificationMapper;
import com.nb.modal.Notification;
import com.nb.repository.notificationRepository;
import com.nb.service.NotificationService;
import com.nb.service.client.BookingFeignClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final notificationRepository notificationRepository;

    private final BookingFeignClient bookingFeignClient;

    @Override
    public NotificationDto createNotification(Notification notification) throws Exception {

        Notification savedNotification = notificationRepository.save(notification);

        BookingDto bookingDto =bookingFeignClient.getBookingById(savedNotification.getBookingId()).getBody();
        if(bookingDto==null){
            throw new Exception("Booking id does not exits");
        }

        return NotificationMapper.toDto(notification,bookingDto);
    }

    @Override
    public List<Notification> getAllNotificationsByUserId(Long id) {
        return notificationRepository.findByUserId(id);
    }

    @Override
    public List<Notification> getAllNotificationBySalonId(Long salonId) {
        return notificationRepository.findBySalonId(salonId);
    }

    @Override
    public Notification markNotificationAsRead(Long notificationId) throws Exception {
        return notificationRepository.findById(notificationId).map(
                notification -> {
                    notification.setIsRead(true);
                    return notificationRepository.save(notification);
                }
        ).orElseThrow(()-> new Exception("notification not found"));
    }
}
