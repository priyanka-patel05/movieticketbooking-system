package com.example.bookmyshow.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
//3
@Getter
@Setter
@Entity
public class Screen extends BaseModel {
    private String name;
    @OneToMany(mappedBy = "screen")
    private List<Seat> seats;

      @Enumerated(EnumType.STRING)
      @ElementCollection
    private List<Feature> features;

    @ManyToOne
    private Theatre theatre;
    int dimension;

}
