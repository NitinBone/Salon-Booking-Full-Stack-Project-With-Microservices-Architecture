package com.nb.service;

import com.nb.dto.NotificationDto;
import com.nb.modal.Notification;

import java.util.List;

public interface NotificationService {

    NotificationDto createNotification(Notification notification) throws Exception;
    List<Notification> getAllNotificationsByUserId(Long id);
    List<Notification> getAllNotificationBySalonId(Long salonId);
    Notification markNotificationAsRead(Long notificationId) throws Exception;
}
