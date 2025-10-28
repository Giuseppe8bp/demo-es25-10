package com.example.demo_es25_10;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/v3")
public class Controller {

   // @GetMapping(path = "/ciao")
    //public String ciao(
    //) {
      //  return "ciao";
    //}
    @Autowired
    UserRepository userRepository;

    @GetMapping(path="/ciao")
    public ResponseEntity<List<User>> getAllUser(){
        //richiamo il service
        return new ResponseEntity<>(userRepository.findAll(), HttpStatus.OK);

    }

}

