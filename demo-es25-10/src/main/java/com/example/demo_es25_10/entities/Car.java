package com.example.demo_es25_10;

import jakarta.persistence.*;

@Entity
public class Car {
    @Id
    @GeneratedValue
    Long id;
    //@Enumerated(EnumType.STRING)
    @Column(name="TIPO",nullable=false)
    EnumType tipo;
    //@Enumerated(EnumType.STRING)
    @Column(name="COLORE",nullable=false)
    EnumColore colore;
    @Column(name="DESCRIPTION",nullable=true)
    String description;
    @Column(name="MODELNAME",nullable=false)
    String modelName;
}

