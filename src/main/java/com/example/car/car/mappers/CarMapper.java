package com.example.car.car.mappers;

import com.example.car.car.dtos.CarRequest;
import com.example.car.car.dtos.CarResponse;
import com.example.car.car.entities.Car;

public class CarMapper {

    // Converte um DTO de request (entrada) em uma entidade Car
    public static Car toEntity(CarRequest request) {
        Car car = new Car();
        car.setModel(request.model());
        car.setBrand(request.brand());
        car.setpublicationYear(request.publicationYear());
        car.setColor(request.color());
        car.setPrice(request.price());
        car.setFuelType(request.fuelType());
        return car;
    }

    // Converte uma entidade Car em um DTO de response (saída)
    public static CarResponse toDTO(Car car) {
        return new CarResponse(
            car.getId(),
            car.getModel(),
            car.getBrand(),
            car.getpublicationYear(),
            car.getColor(),
            car.getPrice(),
            car.getFuelType()
        );
    }
}
