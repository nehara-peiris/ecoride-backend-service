package com.ecoride.vehicle_service.repository;

import com.ecoride.vehicle_service.entity.VehiclePing;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface VehiclePingRepository extends MongoRepository<VehiclePing, String> {
    List<VehiclePing> findByVehicleCode(String vehicleCode);
}