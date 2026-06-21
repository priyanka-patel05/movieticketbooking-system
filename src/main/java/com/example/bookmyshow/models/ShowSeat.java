package com.example.bookmyshow.models;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ShowSeat extends BaseModel {
    private Seat seat;
    private ShowSeatStatus showSeatStatus;

}
