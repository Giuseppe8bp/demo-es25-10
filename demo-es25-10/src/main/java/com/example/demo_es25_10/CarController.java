package com.example.demo_es25_10;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cars")
public class CarController {

    @Autowired
    CarRepository carRepository;

    @PostMapping(path="/addCar")
    public ResponseEntity<Car> createCar(@RequestBody Car carRequest){
        return new ResponseEntity<>(carRepository.save(carRequest), HttpStatus.OK);
    }
}