package com.carmax.dto;

import com.carmax.entity.CarCondition;
import lombok.Data;

import java.util.List;

@Data
public class CarDto {
    private String make;
    private String model;
    private int year;
    private double price;
    private double mileage;
    private CarCondition condition;
    private List<String> imageUrls;
}
