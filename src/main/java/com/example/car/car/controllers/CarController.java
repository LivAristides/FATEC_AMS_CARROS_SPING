package com.example.car.car.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.example.car.car.dtos.CarRequest;
import com.example.car.car.dtos.CarResponse;
import com.example.car.car.services.CarService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("cars")
@CrossOrigin
public class CarController {
    
 @Autowired
    private CarService service;

    @GetMapping
    public ResponseEntity<List<CarResponse>> getCars() {
        return ResponseEntity.ok(service.getCars());
    }

    @GetMapping("{id}")
    public ResponseEntity<CarResponse> getCarById(@PathVariable long id) {
        return ResponseEntity.ok(service.getCarById(id));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteCarById(@PathVariable long id)
    {
        service.deleteCarById(id);
        return ResponseEntity.noContent().build();
    }


   @PostMapping
    public ResponseEntity<CarResponse> saveCar(@Valid @RequestBody CarRequest request)
    {
        CarResponse response = service.saveCar(request);
        
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();

        return ResponseEntity.created(location)
                             .body(response);
    }

}
