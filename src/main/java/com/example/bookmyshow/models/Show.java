package com.example.bookmyshow.models;

import jakarta.persistence.ManyToOne;

import java.util.Date;
import java.util.List;

public class Show extends BaseModel{
    @ManyToOne
    private Movie movie;
    private Date startTime;
    private int duration;
    @ManyToOne
    private Screen screen;
    private List<ShowSeat> showSeat;
    private List<ShowSeatType> showSeatTpe;
}
