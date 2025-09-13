package com.example.demo.controller;

import com.example.demo.model.Place;
import com.example.demo.repositories.PlaceRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/places")
@Tag(name = "Places", description = "APIs for managing travel places")
public class PlaceController {

    private final PlaceRepository placeRepository;

    public PlaceController(PlaceRepository placeRepository) {
        this.placeRepository = placeRepository;
    }

    @Operation(summary = "Create a place")
    @PostMapping
    public Place createPlace(@RequestBody Place place) {
        return placeRepository.save(place);
    }

    @Operation(summary = "Get all places")
    @GetMapping
    public List<Place> getAllPlaces() {
        return placeRepository.findAll();
    }

    @Operation(summary = "Get a place by ID")
    @GetMapping("/{id}")
    public Place getPlace(@PathVariable UUID id) {
        return placeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Place not found"));
    }
}
