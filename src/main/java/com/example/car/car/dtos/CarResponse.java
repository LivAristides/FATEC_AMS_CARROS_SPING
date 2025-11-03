package com.example.car.car.dtos;


public record CarResponse (
        Long id,
        String model,
        String brand,
        Integer publicationYear,
        String color,
        Double price,
        String fuelType
){}
