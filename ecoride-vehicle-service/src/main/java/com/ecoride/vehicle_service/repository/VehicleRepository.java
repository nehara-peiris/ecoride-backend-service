package com.ecoride.vehicle_service.repository;

import com.ecoride.vehicle_service.entity.Vehicle;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface VehicleRepository extends MongoRepository<Vehicle, String> {
    Optional<Vehicle> findByVehicleCode(String vehicleCode);
}