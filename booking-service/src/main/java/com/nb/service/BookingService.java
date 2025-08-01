package com.nb.service;

import com.nb.domain.BookingStatus;
import com.nb.dto.BookingRequest;
import com.nb.dto.SalonDto;
import com.nb.dto.ServiceDto;
import com.nb.dto.UserDto;
import com.nb.modal.Booking;
import com.nb.modal.SalonReport;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface BookingService {

    Booking createBooking(BookingRequest booking,
                          UserDto user,
                          SalonDto salon,
                          Set<ServiceDto> serviceDtoSet) throws Exception;

    List<Booking> getBookingsByCustomer(Long customerId);

    List<Booking> getBookkingBySalon(Long salonId);

    Booking getBookingById(Long id) throws Exception;

    Booking updateBooking(BookingStatus status, Long id) throws Exception;

    List<Booking> getBookingByDate(LocalDate date,Long salonId);

    SalonReport getSalonReport(Long salonId);
}
