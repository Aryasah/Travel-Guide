package com.example.demo.controller;

import com.example.demo.model.GuideOffering;
import com.example.demo.model.TripAllocation;
import com.example.demo.model.TripRequest;
import com.example.demo.service.TripService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/trips")
@Tag(name = "Trips", description = "APIs for requesting and allocating trips")
public class TripController {

    private final TripService tripService;

    public TripController(TripService tripService) {
        this.tripService = tripService;
    }

    @Operation(summary = "Traveller creates a trip request")
    @PostMapping("/requests")
    public TripRequest createRequest(@RequestParam UUID travellerId,
                                     @RequestParam UUID placeId,
                                     @RequestParam String requestedDate) {
        return tripService.createTripRequest(
                travellerId,
                placeId,
                LocalDate.parse(requestedDate)
        );
    }

    @Operation(summary = "Find guides that match a trip request")
    @GetMapping("/requests/{requestId}/guides")
    public List<GuideOffering> findMatchingGuides(@PathVariable UUID requestId) {
        TripRequest request = tripService.getTripRequest(requestId);
        return tripService.findMatchingGuides(
                request.getPlace().getId(),
                request.getRequestedDate()
        );
    }

    @Operation(summary = "Guide accepts a trip request")
    @PostMapping("/requests/{requestId}/accept")
    public TripAllocation acceptRequest(@PathVariable UUID requestId,
                                        @RequestParam UUID guideId) {
        return tripService.acceptTripRequest(requestId, guideId);
    }

    @Operation(summary = "Guide rejects a trip request")
    @PostMapping("/requests/{requestId}/reject")
    public TripRequest rejectRequest(@PathVariable UUID requestId,
                                     @RequestParam UUID guideId) {
        return tripService.rejectTripRequest(requestId, guideId);
    }
}
