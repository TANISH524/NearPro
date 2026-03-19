package com.NearPro.NearPro.controller;

import com.NearPro.NearPro.dto.BookingDTO;
import com.NearPro.NearPro.entity.Booking;
import com.NearPro.NearPro.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    @Autowired
    BookingService bookingService;

    @PostMapping
    public BookingDTO createBooking(@RequestBody Booking booking) {
        return bookingService.createBooking(booking);
    }

    @GetMapping("/customer/{customerId}")
    public List<BookingDTO> getCustomerBookings(
            @PathVariable int customerId) {
        return bookingService.getCustomerBookings(customerId);
    }

    @GetMapping("/provider/{providerId}")
    public List<BookingDTO> getProviderBookings(
            @PathVariable int providerId) {
        return bookingService.getProviderBookings(providerId);
    }

    @PutMapping("/{id}/status")
    public BookingDTO updateStatus(
            @PathVariable int id,
            @RequestParam String status) {
        return bookingService.updateStatus(id, status);
    }

    @GetMapping
    public List<BookingDTO> getAllBookings() {
        return bookingService.getAllBookings();
    }
}
