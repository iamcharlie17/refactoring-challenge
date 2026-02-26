package edu.iutcs.cr.domain;

public class SUV extends Vehicle {
    public SUV(String registrationNumber, String make, String model, String year, double price) {
        super(registrationNumber, make, model, year, price);
    }

    public SUV(String registrationNumber) {
        super(registrationNumber);
    }

    @Override
    public VehicleType getType() {
        return VehicleType.SUV;
    }
}
