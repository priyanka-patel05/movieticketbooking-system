package com.example.bookmyshow.models;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;
//4
@Getter
@Setter
@Entity
public class Movie extends BaseModel{
    private String title;
    private String director;
    private List<String> actors;
    private String genre;
    private String year;
    private List<Language>languages;
    private Date releaseDate;
    private double length;
}
