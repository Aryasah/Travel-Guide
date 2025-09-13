package com.example.demo.entity;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class PlaceRequest {
    private List<PlaceAvailability> places;

    // getters, setters
}
