package com.ecoride.vehicle_service.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "vehicle_pings")
public class VehiclePing {

    @Id
    private String id;

    private String vehicleCode;
    private double latitude;
    private double longitude;
    private double batteryLevel;
    private double speed;
    private LocalDateTime timestamp;

    public VehiclePing() {
    }

    public VehiclePing(String id, String vehicleCode, double latitude, double longitude,
                       double batteryLevel, double speed, LocalDateTime timestamp) {
        this.id = id;
        this.vehicleCode = vehicleCode;
        this.latitude = latitude;
        this.longitude = longitude;
        this.batteryLevel = batteryLevel;
        this.speed = speed;
        this.timestamp = timestamp;
    }

    public String getId() {
        return id;
    }

    public String getVehicleCode() {
        return vehicleCode;
    }

    public void setVehicleCode(String vehicleCode) {
        this.vehicleCode = vehicleCode;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public double getBatteryLevel() {
        return batteryLevel;
    }

    public void setBatteryLevel(double batteryLevel) {
        this.batteryLevel = batteryLevel;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}