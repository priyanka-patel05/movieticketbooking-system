package com.example.bookmyshow.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Theatre extends BaseModel{
    private String address;
    private String name;

    @OneToMany(mappedBy = "theatre")
    private List<Screen> screens;

    @ManyToMany
    private List<Movie> movies;

    @ManyToOne
    private Region region;
}
