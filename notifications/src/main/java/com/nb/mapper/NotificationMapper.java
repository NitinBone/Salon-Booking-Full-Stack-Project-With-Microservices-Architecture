package com.nb.mapper;

import com.nb.dto.BookingDto;
import com.nb.dto.NotificationDto;
import com.nb.modal.Notification;

public class NotificationMapper {

    public static NotificationDto toDto(Notification notification, BookingDto bookingDto){
        NotificationDto notificationDto=new NotificationDto();
        notificationDto.setId(notification.getId());
        notificationDto.setType(notification.getType());
        notificationDto.setDescription(notification.getDescription());
        notificationDto.setIsRead(notification.getIsRead());
        notificationDto.setBookingId(bookingDto.getId());
        notificationDto.setUserId(notification.getUserId());
        notificationDto.setSalonId(notification.getSalonId());
        notificationDto.setCreateAt(notification.getCreateAt());
        return notificationDto;
    }
}
