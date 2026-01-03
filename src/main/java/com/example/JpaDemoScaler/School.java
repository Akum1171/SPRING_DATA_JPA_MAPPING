package com.example.JpaDemoScaler;

import jakarta.persistence.*;

import java.util.List;

@Entity(name = "Demo-School")
public class School {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany
    @JoinColumn(name = "school_id") // convention -> className_id : school_id
    private List<ClassRoom> classRooms;
}
