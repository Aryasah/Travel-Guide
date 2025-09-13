package com.example.demo.repositories;
import com.example.demo.model.TripRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface TripRequestRepository extends JpaRepository<TripRequest, UUID> {
    List<TripRequest> findByTravellerId(UUID travellerId);
}

