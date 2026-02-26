package edu.iutcs.cr.domain;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

public class ShoppingCart implements Serializable {
    private final Set<Vehicle> vehicles;

    public ShoppingCart() {
        this.vehicles = new HashSet<>();
    }

    public Set<Vehicle> getVehicles() {
        return this.vehicles;
    }

    public void addVehicle(Vehicle vehicle) {
        if (vehicle != null && vehicle.isAvailable()) {
            vehicles.add(vehicle);
        } else {
            throw new IllegalArgumentException("Vehicle is not available or does not exist.");
        }
    }

    public void removeVehicle(String registrationNumber) {
        vehicles.removeIf(v -> v.getRegistrationNumber().equals(registrationNumber));
    }

    public boolean isEmpty() {
        return vehicles.isEmpty();
    }
}
