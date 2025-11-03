package com.example.car.car.entities;

import java.io.Serializable;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "TBL_CAR")
public class Car implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

@NotBlank
    private String model; // 1
    
    @NotBlank
    private String brand; // 2
    
    @NotNull
    @Min(value = 1886)
    private Integer publicationYear; // 3
    
    @NotBlank
    private String color; // 4
    
    @NotNull
    @Min(value = 0)
    private Double price; // 5
    
    @NotBlank
    private String fuelType; // 6 (Único e importante para carro)


    public Car() {
    }

    public Car(Long id, String model, String brand, Integer publicationYear, String color, Double price, String fuelType) {
        this.id = id;
        this.model = model;
        this.brand = brand;
        this.publicationYear = publicationYear;
        this.color = color;
        this.price = price;
        this.fuelType = fuelType;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getpublicationYear() {
        return publicationYear;
    }

    public void setpublicationYear(Integer publicationYear) {
        this.publicationYear = publicationYear;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        if (price != null && price < 0) {
            throw new IllegalArgumentException("Price must be non-negative");
        }
        this.price = price;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    // hashCode e equals (baseados no id)
    @Override
    public int hashCode() {
        return (id == null) ? 0 : id.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Car other = (Car) obj;
        return id != null && id.equals(other.id);
    }
}
