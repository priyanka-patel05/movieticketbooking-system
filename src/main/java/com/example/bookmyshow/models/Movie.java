package com.example.bookmyshow.models;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
//4
@Getter
@Setter
@Entity
public class Movie extends BaseModel{
    private String title;
    private String director;

@ElementCollection
    private List<String> actors;
    private String genre;
    private String year;

    @Enumerated(value = EnumType.STRING)
    @ElementCollection
    private List<Language>languages;

    private LocalDate releaseDate;
    private double length;
}
