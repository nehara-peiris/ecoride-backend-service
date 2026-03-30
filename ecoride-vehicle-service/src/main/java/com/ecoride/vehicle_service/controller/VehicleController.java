package com.ecoride.vehicle_service.controller;

import com.ecoride.vehicle_service.entity.Vehicle;
import com.ecoride.vehicle_service.entity.VehiclePing;
import com.ecoride.vehicle_service.service.VehicleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @PostMapping
    public Vehicle createVehicle(@RequestBody Vehicle vehicle) {
        return vehicleService.createVehicle(vehicle);
    }

    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return vehicleService.getAllVehicles();
    }

    @GetMapping("/code/{vehicleCode}")
    public Vehicle getVehicleByCode(@PathVariable String vehicleCode) {
        return vehicleService.getVehicleByCode(vehicleCode);
    }

    @PutMapping("/{id}")
    public Vehicle updateVehicle(@PathVariable String id, @RequestBody Vehicle vehicle) {
        return vehicleService.updateVehicle(id, vehicle);
    }

    @DeleteMapping("/{id}")
    public String deleteVehicle(@PathVariable String id) {
        vehicleService.deleteVehicle(id);
        return "Vehicle deleted successfully";
    }

    @PostMapping("/ping")
    public VehiclePing savePing(@RequestBody VehiclePing ping) {
        return vehicleService.savePing(ping);
    }

    @GetMapping("/code/{vehicleCode}/pings")
    public List<VehiclePing> getPings(@PathVariable String vehicleCode) {
        return vehicleService.getPingsByVehicleCode(vehicleCode);
    }
}