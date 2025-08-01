package com.nb.service.iml;

import com.nb.domain.BookingStatus;
import com.nb.dto.BookingRequest;
import com.nb.dto.SalonDto;
import com.nb.dto.ServiceDto;
import com.nb.dto.UserDto;
import com.nb.modal.Booking;
import com.nb.modal.SalonReport;
import com.nb.repository.BookingRepository;
import com.nb.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;

    @Override
    public Booking createBooking(BookingRequest booking,
                                 UserDto user,
                                 SalonDto salon,
                                 Set<ServiceDto> serviceDtoSet) throws Exception {

        int totalDuration = serviceDtoSet.stream()
                .mapToInt(ServiceDto::getDuration)
                .sum();
        LocalDateTime bookingStartTime=booking.getStartTime();
        LocalDateTime bookingEndTime=bookingStartTime.plusMinutes(totalDuration);

        Boolean slotAvailable=isTimeSlotAvailable(salon,bookingStartTime,bookingEndTime);

        int totalPrice = serviceDtoSet.stream()
                .mapToInt(ServiceDto::getPrice)
                .sum();

        Set<Long> idList=serviceDtoSet.stream()
                .map(ServiceDto::getId)
                .collect(Collectors.toSet());

        Booking newBooking=new Booking();
        newBooking.setCustomerId(user.getId());
        newBooking.setSalonId(salon.getId());
        newBooking.setServiceIds(idList);
        newBooking.setStatus(BookingStatus.PENDING);
        newBooking.setStartTime(bookingStartTime);
        newBooking.setEndTime(bookingEndTime);
        newBooking.setTotalPrice(totalPrice);

        return bookingRepository.save(newBooking);
    }

    public Boolean isTimeSlotAvailable(SalonDto salon,
                                       LocalDateTime bookingStartTime,
                                       LocalDateTime bookingEndTime) throws Exception {
        List<Booking> existingBookings = getBookkingBySalon(salon.getId());

        LocalDateTime salonOpenTime = salon.getOpenTime().atDate(bookingStartTime.toLocalDate());
        LocalDateTime salonCloseTime = salon.getCloseTime().atDate(bookingStartTime.toLocalDate());

        if (bookingStartTime.isBefore(salonOpenTime)
                || bookingEndTime.isAfter(salonCloseTime)) {
            throw new Exception("Booking time must be within salon's open hours.");
            //return false;

        }

        for (Booking existingBooking : existingBookings) {
            LocalDateTime existingStartTime = existingBooking.getStartTime();
            LocalDateTime existingEndTime = existingBooking.getEndTime();

            // Check if new booking's time overlaps with any existing booking
            if ((bookingStartTime.isBefore(existingEndTime)
                    && bookingEndTime.isAfter(existingStartTime)) ||
                    bookingStartTime.isEqual(existingStartTime) || bookingEndTime.isEqual(existingEndTime)) {
                throw new Exception("slot not available, choose different time.");
                //return false;
            }
        }
        return true;
    }

    @Override
    public List<Booking> getBookingsByCustomer(Long customerId) {
        return bookingRepository.findByCustomerId(customerId);
    }

    @Override
    public List<Booking> getBookkingBySalon(Long salonId) {
        return bookingRepository.findBySalonId(salonId);
    }

    @Override
    public Booking getBookingById(Long id) throws Exception {
        Booking booking=bookingRepository.findById(id).orElseThrow(null);
        if(booking==null){
            throw new Exception("Booking not found");
        }
        return booking;
    }

    @Override
    public Booking updateBooking(BookingStatus status, Long id) throws Exception {
        Booking booking=getBookingById(id);
        booking.setStatus(status);
        return bookingRepository.save(booking);
    }

    @Override
    public List<Booking> getBookingByDate(LocalDate date, Long salonId) {
       List<Booking> allBookings=getBookkingBySalon(salonId);
       if(date==null){
           return allBookings;
       }
       return allBookings.stream().filter(booking-> isSameDate(booking.getStartTime(),date)
       || isSameDate(booking.getEndTime(),date)).collect(Collectors.toList());
    }

    private boolean isSameDate(LocalDateTime dateTime,LocalDate date){
        return dateTime.toLocalDate().isEqual(date);
    }

    @Override
    public SalonReport getSalonReport(Long salonId) {
       List<Booking> bookings=getBookkingBySalon(salonId);
       Double totalEarnings=bookings.stream()
               .mapToDouble(Booking::getTotalPrice)
               .sum();

       Integer totalBooking=bookings.size();

       List<Booking> cancelledBooking=bookings.stream()
               .filter(booking -> booking.getStatus().equals(BookingStatus.CANCEL))
               .collect(Collectors.toList());

       Double totalRefund=cancelledBooking.stream()
               .mapToDouble(Booking::getTotalPrice)
               .sum();

       SalonReport report=new SalonReport();
       report.setSalonId(salonId);
       report.setCancelBookings(cancelledBooking.size());
       report.setTotalBookings(totalBooking);
       report.setTotalEarnings(totalEarnings);
       report.setTotalRefund(totalRefund);

        return report;
    }
}
