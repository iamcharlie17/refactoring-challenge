package edu.iutcs.cr.service;

import edu.iutcs.cr.domain.Vehicle;
import edu.iutcs.cr.repository.Repository;

import java.util.Set;

public class VehicleService {
    private final Repository<Vehicle> vehicleRepository;

    public VehicleService(Repository<Vehicle> vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public void addVehicle(Vehicle vehicle) {
        vehicleRepository.add(vehicle);
    }

    public Set<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    public Vehicle findByRegistrationNumber(String regNo) {
        return vehicleRepository.findAll().stream()
                .filter(v -> v.getRegistrationNumber().equals(regNo))
                .findFirst()
                .orElse(null);
    }
}
