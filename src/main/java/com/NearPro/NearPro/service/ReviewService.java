package com.NearPro.NearPro.service;

import com.NearPro.NearPro.dto.ReviewDTO;
import com.NearPro.NearPro.dto.UserDTO;
import com.NearPro.NearPro.entity.Review;
import com.NearPro.NearPro.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReviewService {

    @Autowired
    ReviewRepository reviewRepo;

    // Convert to DTO
    public ReviewDTO convertToDTO(Review r) {
        ReviewDTO dto = new ReviewDTO();
        dto.setId(r.getId());
        dto.setRating(r.getRating());
        dto.setComment(r.getComment());

        if (r.getCustomer() != null) {
            UserDTO customerDTO = new UserDTO();
            customerDTO.setId(r.getCustomer().getId());
            customerDTO.setName(r.getCustomer().getName());
            customerDTO.setEmail(r.getCustomer().getEmail());
            customerDTO.setPhone(r.getCustomer().getPhone());
            dto.setCustomer(customerDTO);
        }

        if (r.getProvider() != null) {
            UserDTO providerDTO = new UserDTO();
            providerDTO.setId(r.getProvider().getId());
            providerDTO.setName(r.getProvider().getName());
            providerDTO.setEmail(r.getProvider().getEmail());
            providerDTO.setPhone(r.getProvider().getPhone());
            dto.setProvider(providerDTO);
        }

        return dto;
    }

    // Review banao
    public ReviewDTO createReview(Review review) {
        Review saved = reviewRepo.save(review);
        return convertToDTO(saved);
    }

    // Provider ki reviews lo
    public List<ReviewDTO> getProviderReviews(int providerId) {
        return reviewRepo.findByProviderId(providerId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
}