package com.example.bookmyshow.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
//2

@Getter
@Setter
@Entity
public class Booking  extends BaseModel{
    private int amount;
    @Enumerated(value = EnumType.STRING)
    private BookingStatus bookingStatus;

    @OneToMany(mappedBy = "booking")
    private List <Payment> payments;

    @ManyToOne
    private User bookedBy;
    private LocalDateTime bookingDate;

    @OneToMany
    @JoinColumn(name = "booking_id")
    private List<ShowSeat> showSeats;
}
