package com.example.tourtravel.service;

import com.example.tourtravel.entity.Tour;

import java.util.List;

public interface TourService {
    Tour createTour(Tour tour);
    List<Tour> getAllTours();
    Tour getTourById(Long id);
}
