package com.vigita.hotel.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="Hotels")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Hotel {

    @Id @Column
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long  hotelId;
    @Column
    private String name;
    @Column
    private String location;

}
