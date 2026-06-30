package com.example.bookmyshow.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

//7
@Getter
@Setter
@Entity
public class Seat {
      private String seatNumber;
      private int row;
      private int col;
      @ManyToOne
      private SeatType seatType;
}
