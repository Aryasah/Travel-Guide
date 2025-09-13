package com.example.demo.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "places")
public class Place {

    @Id
    @GeneratedValue
    private UUID id;

    private String name;
    private String description;
    private String location;

    public Place(String placeName) {
        this.name = placeName;
        this.description = "A description of " + placeName + ".";
        this.location = "A location of " + placeName + ".";
    }

    // Constructors, getters, setters
}
