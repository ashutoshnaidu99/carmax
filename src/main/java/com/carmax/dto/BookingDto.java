package com.carmax.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class BookingDto {
    private Long carId;
    private LocalDateTime bookingDateTime;
}
