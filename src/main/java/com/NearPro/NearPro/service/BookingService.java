package com.NearPro.NearPro.service;

import com.NearPro.NearPro.dto.BookingDTO;
import com.NearPro.NearPro.dto.UserDTO;
import com.NearPro.NearPro.entity.Booking;
import com.NearPro.NearPro.exception.NotFoundException;
import com.NearPro.NearPro.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {

    @Autowired
    BookingRepository bookingRepo;

    public BookingDTO convertToDTO(Booking b) {
        BookingDTO dto = new BookingDTO();
        dto.setId(b.getId());
        dto.setServiceType(b.getServiceType());
        dto.setSlotTime(b.getSlotTime());
        dto.setStatus(b.getStatus());
        dto.setPrice(b.getPrice());

        if (b.getCustomer() != null) {
            UserDTO customerDTO = new UserDTO();
            customerDTO.setId(b.getCustomer().getId());
            customerDTO.setName(b.getCustomer().getName());
            customerDTO.setEmail(b.getCustomer().getEmail());
            customerDTO.setPhone(b.getCustomer().getPhone());
            dto.setCustomer(customerDTO);
        }

        if (b.getProvider() != null) {
            UserDTO providerDTO = new UserDTO();
            providerDTO.setId(b.getProvider().getId());
            providerDTO.setName(b.getProvider().getName());
            providerDTO.setEmail(b.getProvider().getEmail());
            providerDTO.setPhone(b.getProvider().getPhone());
            dto.setProvider(providerDTO);
        }

        return dto;
    }

    public BookingDTO createBooking(Booking booking) {
        booking.setStatus("PENDING");
        Booking saved = bookingRepo.save(booking);
        return convertToDTO(saved);
    }

    public List<BookingDTO> getCustomerBookings(int customerId) {
        return bookingRepo.findByCustomerId(customerId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<BookingDTO> getProviderBookings(int providerId) {
        return bookingRepo.findByProviderId(providerId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public BookingDTO updateStatus(int id, String status) {
        Booking booking = bookingRepo.findById(id)
                .orElseThrow(() ->
                new NotFoundException(
                "Booking not found with id: " + id));
        booking.setStatus(status);
        return convertToDTO(bookingRepo.save(booking));
    }

    public List<BookingDTO> getAllBookings() {
        return bookingRepo.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
}
