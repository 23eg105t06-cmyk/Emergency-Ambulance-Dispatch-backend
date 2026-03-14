package com.ambulance.repository;

import com.ambulance.model.Driver;
import com.ambulance.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {
    Optional<Driver> findByUser(User user);
    Optional<Driver> findByUserId(Long userId);
    List<Driver> findByStatus(Driver.DriverStatus status);

    @Query("SELECT d FROM Driver d WHERE d.status = 'AVAILABLE' AND d.currentLat IS NOT NULL AND d.currentLng IS NOT NULL")
    List<Driver> findAvailableDriversWithLocation();

    @Query(value = """
        SELECT d.* FROM drivers d
        WHERE d.status = 'AVAILABLE'
        AND d.current_lat IS NOT NULL
        AND d.current_lng IS NOT NULL
        ORDER BY (
            6371 * acos(
                cos(radians(:lat)) * cos(radians(d.current_lat)) *
                cos(radians(d.current_lng) - radians(:lng)) +
                sin(radians(:lat)) * sin(radians(d.current_lat))
            )
        ) ASC
        LIMIT 5
    """, nativeQuery = true)
    List<Driver> findNearestAvailableDrivers(Double lat, Double lng);
}
