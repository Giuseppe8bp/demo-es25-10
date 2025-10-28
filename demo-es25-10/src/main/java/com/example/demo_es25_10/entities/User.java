package com.example.demo_es25_10;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class User {
    @Id
    @GeneratedValue
    public Long id;
    public String nome;
    public String cognome;

}

