package com.example.bookmyshow.models;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;
//1
@Getter
@Setter
public class BaseModel {
    private int id;
    private Date createdAt;
    private Date updatedAt;

}
