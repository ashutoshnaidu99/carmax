package com.carmax.repository;

import com.carmax.entity.Car;
import com.carmax.entity.CarCondition;
import com.carmax.entity.CarStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarRepository extends JpaRepository<Car, Long> {

    Page<Car> findByStatus(CarStatus status, Pageable pageable);

    Page<Car> findByMakeContainingIgnoreCaseAndModelContainingIgnoreCaseAndConditionAndPriceBetween(
            String make,
            String model,
            CarCondition condition,
            double minPrice,
            double maxPrice,
            Pageable pageable
    );
}
