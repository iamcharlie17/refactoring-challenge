package edu.iutcs.cr.domain;

public class Sedan extends Vehicle {
    public Sedan(String registrationNumber, String make, String model, String year, double price) {
        super(registrationNumber, make, model, year, price);
    }

    public Sedan(String registrationNumber) {
        super(registrationNumber);
    }

    @Override
    public VehicleType getType() {
        return VehicleType.SEDAN;
    }
}
