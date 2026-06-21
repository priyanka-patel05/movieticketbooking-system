package com.example.bookmyshow.models;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
//3
@Getter
@Setter
public class Screen extends BaseModel {
    private String name;
    private List<Seat> seats;
    private List<Feature> feature;
    private Theatre theatre;
    int dim;

}
