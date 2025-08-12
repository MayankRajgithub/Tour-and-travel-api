package com.example.tourtravel.controller;

import com.example.tourtravel.entity.Tour;
import com.example.tourtravel.service.TourService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tours")
public class TourController {

    public TourController(TourService tourService) {
        this.tourService = tourService;
    }

    private final TourService tourService;


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Tour createTour(@Valid @RequestBody Tour tour) {
        return tourService.createTour(tour);
    }


    @GetMapping
    public List<Tour> getAllTours() {
        return tourService.getAllTours();
    }


    @GetMapping("/{id}")
    public Tour getTourById(@PathVariable Long id) {
        return tourService.getTourById(id);
    }
}
