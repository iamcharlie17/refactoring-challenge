package edu.iutcs.cr.domain;

public class Hatchback extends Vehicle {
    public Hatchback(String registrationNumber, String make, String model, String year, double price) {
        super(registrationNumber, make, model, year, price);
    }

    public Hatchback(String registrationNumber) {
        super(registrationNumber);
    }

    @Override
    public VehicleType getType() {
        return VehicleType.HATCHBACK;
    }
}
