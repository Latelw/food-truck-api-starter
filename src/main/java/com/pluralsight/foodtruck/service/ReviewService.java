package com.pluralsight.foodtruck.service;

import com.pluralsight.foodtruck.models.MenuItem;
import com.pluralsight.foodtruck.models.Review;
import com.pluralsight.foodtruck.models.Truck;
import com.pluralsight.foodtruck.repository.MenuItemRepository;
import com.pluralsight.foodtruck.repository.ReviewRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReviewService {
    private final MenuItemRepository menuItemRepository;
    private final ReviewRepository reviewRepository;

    public ReviewService(MenuItemRepository menuItemRepository, ReviewRepository reviewRepository) {
        this.menuItemRepository = menuItemRepository;
        this.reviewRepository = reviewRepository;
    }

    public List<Review> getAll() {
        return reviewRepository.findAll();

    }
    public Review getById(int id) {
        return reviewRepository.findById(id).orElse(null);
    }

    public Review create(Review review) {
        // id 0 means "new": save inserts a row and MySQL gives the id
        review.setReviewId(0);
        return reviewRepository.save(review);
    }

    public void delete(int id) {
        reviewRepository.deleteById(id);
    }
}
