package edu.iutcs.cr.domain;

public class Bus extends Vehicle {
    public Bus(String registrationNumber, String make, String model, String year, double price) {
        super(registrationNumber, make, model, year, price);
    }

    public Bus(String registrationNumber) {
        super(registrationNumber);
    }

    @Override
    public VehicleType getType() {
        return VehicleType.BUS;
    }
}
