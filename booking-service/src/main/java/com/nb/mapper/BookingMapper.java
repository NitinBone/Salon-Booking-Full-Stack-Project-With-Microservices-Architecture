package com.nb.mapper;

import com.nb.dto.BookingDto;
import com.nb.modal.Booking;

public class BookingMapper {

    public static BookingDto toDto(Booking booking){
        BookingDto bookingDto=new BookingDto();
        bookingDto.setId(booking.getId());
        bookingDto.setCustomerId(booking.getCustomerId());
        bookingDto.setStatus(booking.getStatus());
        bookingDto.setStartTime(booking.getStartTime());
        bookingDto.setServiceIds(booking.getServiceIds());
        bookingDto.setEndTime(booking.getEndTime());
        bookingDto.setSalonId(booking.getSalonId());
        bookingDto.setTotalPrice(booking.getTotalPrice());

        return bookingDto;
    }
}
