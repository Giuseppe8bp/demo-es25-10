package com.example.demo_es25_10;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


    @Repository
    public interface CarRepository extends JpaRepository<Car,Long> {

    }

