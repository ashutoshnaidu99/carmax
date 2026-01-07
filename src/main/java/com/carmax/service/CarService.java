package com.carmax.service;

import com.carmax.entity.Car;
import com.carmax.entity.CarCondition;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CarService {

    Car addCar(Car car);

    Page<Car> getAvailableCars(Pageable pageable);

    Page<Car> searchCars(String make,
                         String model,
                         CarCondition condition,
                         double minPrice,
                         double maxPrice,
                         Pageable pageable);
}

