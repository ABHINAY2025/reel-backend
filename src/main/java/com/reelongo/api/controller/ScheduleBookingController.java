package com.reelongo.api.controller;

import com.reelongo.api.model.ScheduleBooking;
import com.reelongo.api.service.ScheduleBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/schedule")
public class ScheduleBookingController {

    @Autowired
    private ScheduleBookingService service;

    @PostMapping("/create")
    public ResponseEntity<?> createSchedule(@RequestBody ScheduleBooking booking) {
        try {
            return ResponseEntity.ok(service.createScheduledBooking(booking));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.getMessage());
        }
    }

    @GetMapping("/{bookingId}")
    public ResponseEntity<?> getBooking(@PathVariable String bookingId) {
        try {
            ScheduleBooking booking = service.getScheduledBooking(bookingId);
            return booking != null ? ResponseEntity.ok(booking)
                    : ResponseEntity.status(404).body("Not found");
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.getMessage());
        }
    }
    @GetMapping("/test")
    public String test() {
        return "test successful";
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getByUser(@PathVariable String userId) {
        try {
            return ResponseEntity.ok(service.getBookingsByUser(userId));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.getMessage());
        }
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllSchedules() {
        try {
            return ResponseEntity.ok(service.getAllScheduledBookings());
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.getMessage());
        }
    }
}
