package com.example.demo_es25_10.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo_es25_10.entities.User;
import com.example.demo_es25_10.repositories.UserRepository;

import java.io.Serializable;
import java.util.List;

@RestController
@RequestMapping("/v3")
public class UserController implements Serializable { 

 
	private static final long serialVersionUID = 1L;
	@Autowired
    UserRepository userRepository;

    @GetMapping(path="/ciao")
    public ResponseEntity<List<User>> getAllUser(){
        return new ResponseEntity<>(userRepository.findAll(), HttpStatus.OK);

    }

}

