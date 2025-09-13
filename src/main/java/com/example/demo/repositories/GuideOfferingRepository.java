package com.example.demo.repositories;
import com.example.demo.model.GuideOffering;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface GuideOfferingRepository extends JpaRepository<GuideOffering, UUID> {
    List<GuideOffering> findByPlaceIdAndAvailableDate(UUID placeId, LocalDate availableDate);

}
