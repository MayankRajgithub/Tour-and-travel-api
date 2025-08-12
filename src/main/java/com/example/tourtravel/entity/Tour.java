package com.example.tourtravel.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
@Table(name = "tours")
public class Tour {


    @Id
    private Long id;

    @NotBlank(message = "Image URL is required")
    private String image;

    @NotBlank(message = "Discount percentage is required")
    private String discountInPercentage;

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Description is required")
    @Column(length = 1000)
    private String description;

    @NotBlank(message = "Duration is required")
    private String duration;

    @NotBlank(message = "Actual price is required")
    private String actualPrice;

    @NotBlank(message = "Discounted price is required")
    private String discountedPrice;
}
