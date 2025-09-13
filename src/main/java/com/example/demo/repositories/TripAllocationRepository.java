package com.example.demo.repositories;
import com.example.demo.model.TripAllocation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface TripAllocationRepository extends JpaRepository<TripAllocation, UUID> {
    List<TripAllocation> findByGuideId(UUID guideId);
}

