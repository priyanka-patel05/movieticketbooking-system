package com.example.bookmyshow.models;

import java.util.Date;
import java.util.List;

public class Show extends BaseModel{
    private Movie movie;
    private Date startTime;
    private int duration;
    private Screen screen;
    private List<ShowSeat> showSeat;
    private List<ShowSeatType> showSeatTpe;
}
