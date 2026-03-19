package com.NearPro.NearPro.controller;

import com.NearPro.NearPro.dto.ReviewDTO;
import com.NearPro.NearPro.entity.Review;
import com.NearPro.NearPro.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/reviews")
public class ReviewController {

    @Autowired
    ReviewService reviewService;

    @PostMapping
    public ReviewDTO createReview(@RequestBody Review review) {
        return reviewService.createReview(review);
    }

    @GetMapping("/provider/{providerId}")
    public List<ReviewDTO> getProviderReviews(
            @PathVariable int providerId) {
        return reviewService.getProviderReviews(providerId);
    }
}