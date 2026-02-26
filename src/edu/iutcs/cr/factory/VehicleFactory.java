package edu.iutcs.cr.factory;

import edu.iutcs.cr.domain.*;

public class VehicleFactory {
    public static Vehicle createVehicle(VehicleType type, String regNo, String make, String model, String year,
            double price) {
        switch (type) {
            case BUS:
                return new Bus(regNo, make, model, year, price);
            case CAR:
                return new Car(regNo, make, model, year, price);
            case HATCHBACK:
                return new Hatchback(regNo, make, model, year, price);
            case SEDAN:
                return new Sedan(regNo, make, model, year, price);
            case SUV:
                return new SUV(regNo, make, model, year, price);
            default:
                throw new IllegalArgumentException("Unsupported vehicle type: " + type);
        }
    }
}
