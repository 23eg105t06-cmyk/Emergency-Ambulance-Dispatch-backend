package com.ambulance.controller;

import com.ambulance.dto.LocationDto;
import com.ambulance.service.LocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/location")
public class LocationController {

    private final LocationService locationService;

    @Autowired
    public LocationController(LocationService locationService) {
        this.locationService = locationService;
    }

    @PostMapping("/update")
    public ResponseEntity<Void> updateLocation(@RequestBody LocationDto.UpdateLocationRequest request) {
        locationService.updateDriverLocation(request);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/driver/{driverId}")
    public ResponseEntity<LocationDto.LocationResponse> getDriverLocation(@PathVariable Long driverId) {
        return ResponseEntity.ok(locationService.getDriverLocation(driverId));
    }
}
