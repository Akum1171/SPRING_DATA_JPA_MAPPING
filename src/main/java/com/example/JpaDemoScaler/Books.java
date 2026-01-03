package com.example.JpaDemoScaler;

import jakarta.persistence.*;

@Entity(name = "Demo-Book")
public class Books {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @ManyToOne
    private Author author;
}
