package edu.iutcs.cr.domain;

public class Car extends Vehicle {
    public Car(String registrationNumber, String make, String model, String year, double price) {
        super(registrationNumber, make, model, year, price);
    }

    public Car(String registrationNumber) {
        super(registrationNumber);
    }

    @Override
    public VehicleType getType() {
        return VehicleType.CAR;
    }
}
