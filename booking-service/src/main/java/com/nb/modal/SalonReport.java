package com.nb.modal;

import lombok.Data;

@Data
public class SalonReport {

    private Long salonId;
    private String saloneName;
    private Double totalEarnings;
    private Integer totalBookings;
    private Integer cancelBookings;
    private Double totalRefund;
}
