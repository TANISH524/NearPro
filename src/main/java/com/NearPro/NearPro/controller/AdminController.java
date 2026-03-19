package com.NearPro.NearPro.controller;

import com.NearPro.NearPro.dto.BookingDTO;
import com.NearPro.NearPro.dto.ProviderDTO;
import com.NearPro.NearPro.dto.UserDTO;
import com.NearPro.NearPro.entity.ProviderProfile;
import com.NearPro.NearPro.service.BookingService;
import com.NearPro.NearPro.service.ProviderService;
import com.NearPro.NearPro.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    UserService userService;

    @Autowired
    ProviderService providerService;

    @Autowired
    BookingService bookingService;

    // Sab users dekho
    @GetMapping("/users")
    public List<UserDTO> getAllUsers() {
        return userService.getAllUsers();
    }

    // User delete karo
    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable int id) {
        userService.deleteUser(id);
        return "User Deleted!";
    }

    // Sab providers dekho
    @GetMapping("/providers")
    public List<ProviderDTO> getAllProviders() {
        return providerService.getAllProviders();
    }

    // Provider verify karo
    @PutMapping("/providers/{id}/verify")
    public ProviderProfile verifyProvider(
            @PathVariable int id) {
        ProviderProfile profile = 
            providerService.getProviderById(id) != null ?
            providerService.updateProvider(id, 
            new ProviderProfile()) : null;
        return profile;
    }

    // Sab bookings dekho
    @GetMapping("/bookings")
    public List<BookingDTO> getAllBookings() {
        return bookingService.getAllBookings();
    }
}
