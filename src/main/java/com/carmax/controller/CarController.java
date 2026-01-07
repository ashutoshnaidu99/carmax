package com.carmax.controller;

import com.carmax.entity.Car;
import com.carmax.entity.CarCondition;
import com.carmax.service.CarService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cars")
@RequiredArgsConstructor
public class CarController {

    private final CarService carService;

    @PostMapping
    public Car addCar(@RequestBody Car car) {
        return carService.addCar(car);
    }

    @GetMapping("/search")
    public Object searchCars(
            @RequestParam(required = false) String make,
            @RequestParam(required = false) String model,
            @RequestParam(required = false) CarCondition condition,
            @RequestParam(defaultValue = "0") double minPrice,
            @RequestParam(defaultValue = "100000000") double maxPrice,
            Pageable pageable) {

        return carService.searchCars(make, model, condition, minPrice, maxPrice, pageable);
    }
}
