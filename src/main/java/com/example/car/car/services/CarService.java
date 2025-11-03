package com.example.car.car.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.car.car.dtos.CarRequest;
import com.example.car.car.dtos.CarResponse;
import com.example.car.car.entities.Car;
import com.example.car.car.mappers.CarMapper;
import com.example.car.car.repositories.CarRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class CarService {

    @Autowired
    private CarRepository repository;

    // Retorna todos os carros
    public List<CarResponse> getCars() {
        return repository.findAll()
                .stream()
                .map(CarMapper::toDTO)
                .toList();
    }

    // Busca um carro pelo ID
    public CarResponse getCarById(long id) {
        return repository.findById(id)
                .map(CarMapper::toDTO)
                .orElseThrow(() -> new EntityNotFoundException("Carro não encontrado"));
    }

    // Deleta um carro pelo ID
    public void deleteCarById(long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        } else {
            throw new EntityNotFoundException("Carro não existe");
        }
    }

    // Cria um novo carro
    public CarResponse saveCar(CarRequest request) {
        Car car = CarMapper.toEntity(request);
        Car savedCar = repository.save(car);
        return CarMapper.toDTO(savedCar);
    }

}
