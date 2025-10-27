package com.vigita.rating.RatingService.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table

public class Rating {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column
    private  Long ratingId;

    private Long userId;

    private Long hotelId;

    private int rating;
}
