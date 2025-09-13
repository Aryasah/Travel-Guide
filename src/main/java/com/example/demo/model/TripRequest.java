package com.example.demo.model;
import com.example.demo.utils.TripRequestStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "trip_requests")
public class TripRequest {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "traveller_id", nullable = false)
    private User traveller;

    @ManyToOne
    @JoinColumn(name = "place_id", nullable = false)
    private Place place;

    private LocalDate requestedDate;

    @Enumerated(EnumType.STRING)
    private TripRequestStatus status = TripRequestStatus.PENDING;

    // Constructors, getters, setters
}
