package com.example.bookmyshow.models;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;
//2

@Getter
@Setter
public class Booking  extends BaseModel{
    private BookingStatus bookingStaus;
    private List <Payment> payments;
    private User bookedby;
    private Date bookingdate;
    private List<ShowSeat> showSeats;
}
