package com.example.demo_es25_10.controller;

import com.example.demo_es25_10.entities.CarType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo_es25_10.entities.Car;
import com.example.demo_es25_10.repositories.CarRepository;

import java.util.List;

@RestController
@RequestMapping("/cars")
public class CarController {

    @Autowired
    CarRepository carRepository;

    @PostMapping(path = "/addCar")
    public ResponseEntity<Car> createCar(@RequestBody Car carRequest) {
        return new ResponseEntity<>(carRepository.save(carRequest), HttpStatus.OK);
    }

    @GetMapping(path = "/getAll")  //in questo caso equivale a SELECT * FROM
    public ResponseEntity<List<Car>> getAllCars() {
        return new ResponseEntity<>(carRepository.findAll(), HttpStatus.OK);
    }

    @GetMapping(path = "/getById/{id}")
    public ResponseEntity<Car> getCarById(@PathVariable("id") Long id) {
        Car car = carRepository.findById(id).orElse(null); // SELECT * FROM CAR WHERE id = 1;
        if (car == null) {
            return new ResponseEntity<>(car, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(car, HttpStatus.OK);

    }

    //UPDATE -> PUT
    //aggiorna type della Car specifica, identificata da id e passando query param -
    //se id non è presente in db (usa existsById()), restituisce 404
    @PutMapping("/updateById/{id}")
    public ResponseEntity<Car> updateById(@PathVariable("id") Long id, @RequestParam CarType type) {
        if (!carRepository.existsById(id)) //se la car con id es. 100 non esiste ritorno codice di errore 404 NOT FOUND
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); //restituisce 404
        }

        Car car = carRepository.findById(id).orElse(null);

        car.setType(type);

        return new ResponseEntity<>(car, HttpStatus.OK);

    }

    //DELETE -> DELETE
    @DeleteMapping(path = "/deleteById/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable("id") Long id) {
        if (carRepository.existsById(id)) //se esiste la car con questo id
        {
            carRepository.deleteById(id); // allora la elimino query che elimina tramite l'id
            return new ResponseEntity<>(HttpStatus.OK); //ho trovato la car l'ho eliminata e ritorno OK
        }
        //se sono arrivato qui non esiste la car che voglio eliminare quindi ritorno 404
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);//restituisce 404

    }

    //DELETE -> DELETE
    @DeleteMapping
    public ResponseEntity<Void> deleteAll() {
        carRepository.deleteAll();
        return new ResponseEntity<>(HttpStatus.OK);//restituisce 404

    }
}