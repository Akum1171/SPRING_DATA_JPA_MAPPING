package com.example.JpaDemoScaler;

import jakarta.persistence.*;

@Entity(name = "Demo-Driver")
public class Driver {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(mappedBy = "driver")// what is mappedBy that means driver foreiegn key will go to other class
    private License license;
}

/*
  Driver to license --> one to one mapping
  and license will also have driver Driver<----> License
 */




