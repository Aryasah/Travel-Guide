package com.example.demo.model;
import com.example.demo.utils.TripAllocationStatus;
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
@Table(name = "trip_allocations")
public class TripAllocation {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "request_id", nullable = false)
    private TripRequest tripRequest;

    @ManyToOne
    @JoinColumn(name = "guide_id", nullable = false)
    private User guide;

    @Enumerated(EnumType.STRING)
    private TripAllocationStatus status = TripAllocationStatus.CONFIRMED;

    // Constructors, getters, setters
}

