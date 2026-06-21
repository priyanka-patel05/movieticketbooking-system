package com.example.bookmyshow.models;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
//5
@Getter
@Setter
public class Region  extends BaseModel{
    private String name;
    private List<Theatre> theatreList;

}
