package com.example.bookmyshow.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;
//2

@Getter
@Setter
@Entity
public class Booking  extends BaseModel{
    private int amount;
    @Enumerated(value = EnumType.STRING)
    private BookingStatus bookingStaus;
    @OneToMany
    private List <Payment> payments;
    @ManyToOne
    private User bookedby;
    private Date bookingdate;
    @OneToMany
    private List<ShowSeat> showSeats;
}
