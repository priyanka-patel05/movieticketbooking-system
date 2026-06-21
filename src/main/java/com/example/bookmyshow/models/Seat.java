package com.example.bookmyshow.models;

import lombok.Getter;
import lombok.Setter;

//7
@Getter
@Setter
public class Seat {
      private String seatNumber;
      private int row;
      private int col;
      private SeatType seatType;
}
