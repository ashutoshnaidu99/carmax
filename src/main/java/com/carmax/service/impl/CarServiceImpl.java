package com.carmax.service.impl;

import com.carmax.entity.Car;
import com.carmax.entity.CarCondition;
import com.carmax.entity.CarStatus;
import com.carmax.repository.CarRepository;
import com.carmax.service.CarService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CarServiceImpl implements CarService {

    private final CarRepository carRepository;

    @Override
    public Car addCar(Car car) {
        car.setStatus(CarStatus.AVAILABLE);
        return carRepository.save(car);
    }

    @Override
    public Page<Car> getAvailableCars(Pageable pageable) {
        return carRepository.findByStatus(CarStatus.AVAILABLE, pageable);
    }

    @Override
    public Page<Car> searchCars(String make,
                                String model,
                                CarCondition condition,
                                double minPrice,
                                double maxPrice,
                                Pageable pageable) {

        return carRepository
                .findByMakeContainingIgnoreCaseAndModelContainingIgnoreCaseAndConditionAndPriceBetween(
                        make == null ? "" : make,
                        model == null ? "" : model,
                        condition,
                        minPrice,
                        maxPrice,
                        pageable
                );
    }
}
