package com.dsbd.project.controller;

import com.dsbd.project.entity.Trip;
import com.dsbd.project.service.ProjectUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/trips")
public class TripController {

    @Autowired
    private ProjectUserService userService;

    @GetMapping
    public Iterable<Trip> list() {
        return userService.listTrips();
    }

    @PostMapping
    public Trip create(@RequestBody Trip trip) {
        return userService.createTrip(trip);
    }

    @PostMapping("/{tripId}/buy")
    public ResponseEntity<?> buy(@AuthenticationPrincipal User principal, @PathVariable Integer tripId) {
        boolean ok = userService.buyTrip(principal.getUsername(), tripId);
        if (ok) return ResponseEntity.ok().build();
        return ResponseEntity.badRequest().body("Cannot buy trip");
    }
}


