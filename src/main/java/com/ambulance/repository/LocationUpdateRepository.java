package com.ambulance.repository;

import com.ambulance.model.LocationUpdate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LocationUpdateRepository extends JpaRepository<LocationUpdate, Long> {
    Optional<LocationUpdate> findTopByDriverIdOrderByTimestampDesc(Long driverId);
    List<LocationUpdate> findByDriverIdOrderByTimestampDesc(Long driverId);
}
