package com.example.JpaDemoScaler;

import jakarta.persistence.*;

@Entity(name = "Demo-License")
public class License {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String licenseNumber;

    @OneToOne
    private Driver driver;

}
