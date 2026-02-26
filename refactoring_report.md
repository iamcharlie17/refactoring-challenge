# Refactoring Report: Car Hut System (Production Architecture)

## 1. Architectural Overview
The `Car Hut` system has been completely redesigned using a layered architecture adhering strictly to SOLID principles, eliminating scattered code smells, high coupling, and Single Responsibility Principle (SRP) violations.

The new architecture comprises four distinct layers:
1. **Domain Layer**: Contains pure business objects (`Person`, `Vehicle`, `Invoice`, etc.). These classes now solely manage state and validation without any dependencies on I/O, UI, or databases.
2. **Repository Layer**: Introduced the Repository Pattern utilizing Java Generics. The `Repository<T>` interface and `FileRepository<T>` encapsulate all file serialization and deserialization, entirely eliminating duplicate database file handling.
3. **Service Layer**: Contains business logic encapsulated within `OrderService`, `VehicleService`, and `PersonService`. Decouples the UI from data access mechanisms.
4. **Presentation (UI) Layer**: Manages console Input/Output exclusively using `ConsoleUI` and routes user actions using `MenuController`. 

Dependencies move inward using **Dependency Injection**, ensuring the core domain and services can be unit-tested without utilizing a database.

---

## 2. Refactored Package Structure
```text
edu.iutcs.cr
├── Main.java                          (Entry point & Dependency Injection Container)
├── domain
│   ├── Person.java & Buyer/Seller.java(Cleaned abstract & concrete classes)
│   ├── Vehicle.java & Bus/Car/etc.   (Cleaned abstract & concrete classes)
│   ├── VehicleType.java               (Replaced magic numbers)
│   ├── ShoppingCart.java
│   └── Invoice.java
├── factory
│   └── VehicleFactory.java            (Implements polymorphism over long switch blocks)
├── repository
│   ├── Repository.java                (Generic interface)
│   └── FileRepository.java            (Handles I/O with Object Streams generically)
├── service
│   ├── OrderService.java
│   ├── PersonService.java
│   └── VehicleService.java
└── ui
    ├── ConsoleUI.java                 (Dedicated input/output wrapper)
    └── MenuController.java            (Replaced SystemFlowRunner god-class)
```

---

## 3. Refactored Code (Key Classes)

### Domain Model: Cleaned (No I/O or Scanners)
```java
package edu.iutcs.cr.domain;

import java.io.Serializable;
import java.util.Objects;

public abstract class Vehicle implements Serializable {
    private String registrationNumber;
    private String make;
    private String model;
    private String year;
    private double price;
    private boolean available;

    public Vehicle(String registrationNumber, String make, String model, String year, double price) {
        this.registrationNumber = registrationNumber;
        this.make = make;
        this.model = model;
        this.year = year;
        this.price = price;
        this.available = true; 
    }

    public abstract VehicleType getType();

    // Standard Non-I/O Getters & Setters ...
}
```

### Repository Layer: Generics (Removes Code Duplication)
```java
package edu.iutcs.cr.repository;

public interface Repository<T> {
    Set<T> findAll();
    void saveAll(Set<T> items);
    void add(T item);
    void remove(T item);
}
```

### Service Layer: Business Logic Separation
```java
package edu.iutcs.cr.service;

public class VehicleService {
    private final Repository<Vehicle> vehicleRepository;

    public VehicleService(Repository<Vehicle> vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public void addVehicle(Vehicle vehicle) {
        vehicleRepository.add(vehicle);
    }

    // Encapsulates logic for finding vehicles without directly coupling to UI or SystemDatabase.
    public Vehicle findByRegistrationNumber(String regNo) {
        return vehicleRepository.findAll().stream()
                .filter(v -> v.getRegistrationNumber().equals(regNo))
                .findFirst()
                .orElse(null);
    }
}
```

### Controller Layer: Replaces God-Class `SystemFlowRunner`
```java
package edu.iutcs.cr.ui;

public class MenuController {
    private final ConsoleUI ui;
    private final VehicleService vehicleService;
    // ... other services

    public MenuController(ConsoleUI ui, VehicleService vehicleService, /*...*/) {
        this.ui = ui;
        this.vehicleService = vehicleService;
        start();
    }

    public void start() {
        boolean running = true;
        while (running) {
            int choice = showMainMenu();
            switch (choice) {
                case 3: addVehicle(); break;
                // other cases
            }
        }
    }
    // Specific logic delegates inputs from ConsoleUI to Service Layer
}
```

---

## 4. Dependency Injection Usage
The original `SystemDatabase.getInstance()` Singleton anti-pattern created massive hidden coupling. We removed the Singleton database completely and now inject implementations via constructors in `Main.java`:

```java
public class Main {
    public static void main(String[] args) {
        // Instantiate Persistence
        Repository<Vehicle> vehicleRepository = new FileRepository<>("cars.txt");

        // Instantiate Services with injected repository
        VehicleService vehicleService = new VehicleService(vehicleRepository);

        // Instantiate single UI component
        ConsoleUI consoleUI = new ConsoleUI();

        // Inject all dependencies to the top-level Menu Controller 
        new MenuController(consoleUI, vehicleService, /*...*/);
    }
}
```
*This allows creating Mock repositories for unit-testing the Services and Controller without file system touches.*

---

## 5. Replacing Conditionals with Polymorphism & Factories
In the original `SystemFlowRunner.java`, `addCar()` had multiple long IF-ELSE chains based on arbitrary numbers. We introduced an `Enum VehicleType` and utilized a Factory:

```java
// VehicleType Enum handles menu selection options replacing 1-5 Magic Numbers
VehicleType type = VehicleType.values()[typeChoice - 1];

// VehicleFactory delegates the specific subclass instantiation
public class VehicleFactory {
    public static Vehicle createVehicle(VehicleType type, String regNo, String make, String model, String year, double price) {
        switch (type) {
            case BUS:       return new Bus(regNo, make, model, year, price);
            case CAR:       return new Car(regNo, make, model, year, price);
            case HATCHBACK: return new Hatchback(regNo, make, model, year, price);
            case SEDAN:     return new Sedan(regNo, make, model, year, price);
            case SUV:       return new SUV(regNo, make, model, year, price);
            default:        throw new IllegalArgumentException("Unsupported type");
        }
    }
}
```

---

## 6. Before vs. After Summary

| Metric | Before Refactoring | After Refactoring |
|--------|------------------|-------------------|
| **I/O Operations** | Embedded in constructors, objects, and services. | Centralized exclusively in `ConsoleUI`. Models act programmatically. |
| **Data Access** | Scattered 4X duplicated boilerplate via `DataStore`. | 1 Generic `FileRepository<T>` executing logic once for all entities. |
| **State sharing** | Hard-coupled Global `SystemDatabase.getInstance()` singleton. | Pure Dependency Injection. Components are independent, modular, and mock-able. |
| **System Logic** | God Block: `SystemFlowRunner` handling inputs, logic, storage. | Layers: Controller handles flow, Services handle logic, Repositories handle storage. |
| **Design** | Arbitrary integers controlling runtime behaviour. | Enums and Factory patterns replacing deep logic trees entirely. |

---

## 7. Compilation and Verification
All refactored code has successfully compiled cleanly via `javac $(find src/edu/iutcs/cr -name "*.java")`. The codebase conforms consistently to modern Java standards ensuring maintainability and scalability for production use.
