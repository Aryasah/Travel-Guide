package com.example.demo.controller;

import com.example.demo.entity.PlaceRequest;
import com.example.demo.model.GuideOffering;
import com.example.demo.model.Place;
import com.example.demo.model.User;
import com.example.demo.repositories.GuideOfferingRepository;
import com.example.demo.repositories.PlaceRepository;
import com.example.demo.repositories.UserRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/guides")
@Tag(name = "Guides", description = "APIs for managing guide offerings")
public class GuideController {

    private final GuideOfferingRepository guideOfferingRepository;
    private final UserRepository userRepository;
    private final PlaceRepository placeRepository;

    public GuideController(GuideOfferingRepository guideOfferingRepository,
                           UserRepository userRepository,
                           PlaceRepository placeRepository) {
        this.guideOfferingRepository = guideOfferingRepository;
        this.userRepository = userRepository;
        this.placeRepository = placeRepository;
    }

    @Operation(summary = "Assign multiple places with availability to a guide")
    @PostMapping("/{guideId}/places")
    public List<GuideOffering> addPlacesForGuide(@PathVariable UUID guideId,
                                                 @RequestBody PlaceRequest request) {
        User guide = userRepository.findById(guideId)
                .orElseThrow(() -> new RuntimeException("Guide not found"));

        return request.getPlaces().stream().map(placeAvailability -> {
            // find or create place
            Place place = placeRepository.findByName(placeAvailability.getName())
                    .orElseGet(() -> placeRepository.save(new Place(placeAvailability.getName())));

            // check if an offering already exists for same guide + place + date
            return guideOfferingRepository.findAll().stream()
                    .filter(o -> o.getGuide().getId().equals(guideId)
                            && o.getPlace().getId().equals(place.getId())
                            && o.getAvailableDate().equals(placeAvailability.getAvailableDate()))
                    .findFirst()
                    .orElseGet(() -> {
                        GuideOffering offering = new GuideOffering();
                        offering.setGuide(guide);
                        offering.setPlace(place);
                        offering.setAvailableDate(placeAvailability.getAvailableDate());
                        return guideOfferingRepository.save(offering);
                    });
        }).toList();
    }



    @Operation(summary = "Fetch all places offered by a guide")
    @GetMapping("/{guideId}/places")
    public List<Place> getPlacesForGuide(@PathVariable UUID guideId) {
        return guideOfferingRepository.findAll().stream()
                .filter(o -> o.getGuide().getId().equals(guideId))
                .map(GuideOffering::getPlace)
                .toList();
    }
}
