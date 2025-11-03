package com.example.car.car.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.car.car.entities.Car;


public interface CarRepository extends JpaRepository<Car, Long> {
    
}
