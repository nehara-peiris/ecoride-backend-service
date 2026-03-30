package com.ecoride.vehicle_service.service;

import com.ecoride.vehicle_service.entity.Vehicle;
import com.ecoride.vehicle_service.entity.VehiclePing;
import com.ecoride.vehicle_service.repository.VehiclePingRepository;
import com.ecoride.vehicle_service.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;
    private final VehiclePingRepository vehiclePingRepository;

    public VehicleService(VehicleRepository vehicleRepository, VehiclePingRepository vehiclePingRepository) {
        this.vehicleRepository = vehicleRepository;
        this.vehiclePingRepository = vehiclePingRepository;
    }

    public Vehicle createVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    public Vehicle getVehicleByCode(String vehicleCode) {
        return vehicleRepository.findByVehicleCode(vehicleCode)
                .orElseThrow(() -> new RuntimeException("Vehicle not found: " + vehicleCode));
    }

    public Vehicle updateVehicle(String id, Vehicle vehicle) {
        Vehicle existingVehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        existingVehicle.setVehicleCode(vehicle.getVehicleCode());
        existingVehicle.setModel(vehicle.getModel());
        existingVehicle.setType(vehicle.getType());
        existingVehicle.setStatus(vehicle.getStatus());
        existingVehicle.setBatteryLevel(vehicle.getBatteryLevel());
        existingVehicle.setLatitude(vehicle.getLatitude());
        existingVehicle.setLongitude(vehicle.getLongitude());
        existingVehicle.setSpeed(vehicle.getSpeed());

        return vehicleRepository.save(existingVehicle);
    }

    public void deleteVehicle(String id) {
        vehicleRepository.deleteById(id);
    }

    public VehiclePing savePing(VehiclePing ping) {
        ping.setTimestamp(LocalDateTime.now());
        VehiclePing savedPing = vehiclePingRepository.save(ping);

        Vehicle vehicle = vehicleRepository.findByVehicleCode(ping.getVehicleCode())
                .orElseThrow(() -> new RuntimeException("Vehicle not found: " + ping.getVehicleCode()));

        vehicle.setLatitude(ping.getLatitude());
        vehicle.setLongitude(ping.getLongitude());
        vehicle.setBatteryLevel(ping.getBatteryLevel());
        vehicle.setSpeed(ping.getSpeed());
        vehicleRepository.save(vehicle);

        return savedPing;
    }

    public List<VehiclePing> getPingsByVehicleCode(String vehicleCode) {
        return vehiclePingRepository.findByVehicleCode(vehicleCode);
    }
}