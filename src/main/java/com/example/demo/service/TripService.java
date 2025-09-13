package com.example.demo.service;

import com.example.demo.model.*;
import com.example.demo.repositories.*;
import com.example.demo.utils.TripAllocationStatus;
import com.example.demo.utils.TripRequestStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
@Service
public class TripService {

    private final TripRequestRepository tripRequestRepository;
    private final GuideOfferingRepository guideOfferingRepository;
    private final UserRepository userRepository;
    private final PlaceRepository placeRepository;
    private final TripAllocationRepository tripAllocationRepository;

    public TripService(TripRequestRepository tripRequestRepository,
                       GuideOfferingRepository guideOfferingRepository,
                       UserRepository userRepository,
                       PlaceRepository placeRepository,
                       TripAllocationRepository tripAllocationRepository) {
        this.tripRequestRepository = tripRequestRepository;
        this.guideOfferingRepository = guideOfferingRepository;
        this.userRepository = userRepository;
        this.placeRepository = placeRepository;
        this.tripAllocationRepository = tripAllocationRepository;
    }

    /** Traveller creates a trip request */
    public TripRequest createTripRequest(UUID travellerId, UUID placeId, LocalDate requestedDate) {
        User traveller = userRepository.findById(travellerId)
                .orElseThrow(() -> new RuntimeException("Traveller not found"));

        Place place = placeRepository.findById(placeId)
                .orElseThrow(() -> new RuntimeException("Place not found"));

        TripRequest request = new TripRequest();
        request.setTraveller(traveller);
        request.setPlace(place);
        request.setRequestedDate(requestedDate);
        request.setStatus(TripRequestStatus.PENDING);

        return tripRequestRepository.save(request);
    }

    /** ✅ Find matching guides based on place + available date */
    public List<GuideOffering> findMatchingGuides(UUID placeId, LocalDate requestedDate) {
        return guideOfferingRepository.findAll().stream()
                .filter(offering -> offering.getPlace().getId().equals(placeId)
                        && offering.getAvailableDate() != null
                        && offering.getAvailableDate().equals(requestedDate))
                .toList();
    }

    public TripRequest getTripRequest(UUID requestId) {
        return tripRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Trip request not found"));
    }

    /** Guide accepts a trip */
    public TripAllocation acceptTripRequest(UUID requestId, UUID guideId) {
        TripRequest request = getTripRequest(requestId);
        User guide = userRepository.findById(guideId)
                .orElseThrow(() -> new RuntimeException("Guide not found"));

        TripAllocation allocation = new TripAllocation();
        allocation.setTripRequest(request);
        allocation.setGuide(guide);
        allocation.setStatus(TripAllocationStatus.CONFIRMED);

        request.setStatus(TripRequestStatus.CONFIRMED);
        tripRequestRepository.save(request);

        return tripAllocationRepository.save(allocation);
    }

    /** Guide rejects a trip */
    public TripRequest rejectTripRequest(UUID requestId, UUID guideId) {
        TripRequest request = getTripRequest(requestId);
        request.setStatus(TripRequestStatus.REJECTED);
        return tripRequestRepository.save(request);
    }
}
