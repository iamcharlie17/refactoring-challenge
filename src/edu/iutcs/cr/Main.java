package edu.iutcs.cr;

import edu.iutcs.cr.domain.Buyer;
import edu.iutcs.cr.domain.Invoice;
import edu.iutcs.cr.domain.Seller;
import edu.iutcs.cr.domain.Vehicle;
import edu.iutcs.cr.repository.FileRepository;
import edu.iutcs.cr.repository.Repository;
import edu.iutcs.cr.service.OrderService;
import edu.iutcs.cr.service.PersonService;
import edu.iutcs.cr.service.VehicleService;
import edu.iutcs.cr.ui.ConsoleUI;
import edu.iutcs.cr.ui.MenuController;

public class Main {
    public static void main(String[] args) {
        // Core Repository Pattern: Initialize persistence layer
        Repository<Vehicle> vehicleRepository = new FileRepository<>("cars.txt");
        Repository<Buyer> buyerRepository = new FileRepository<>("buyers.txt");
        Repository<Seller> sellerRepository = new FileRepository<>("sellers.txt");
        Repository<Invoice> invoiceRepository = new FileRepository<>("invoices.txt");

        // Core Service Layer: Setup business logic
        VehicleService vehicleService = new VehicleService(vehicleRepository);
        PersonService<Buyer> buyerService = new PersonService<>(buyerRepository);
        PersonService<Seller> sellerService = new PersonService<>(sellerRepository);
        OrderService orderService = new OrderService(invoiceRepository);

        // Core UI Layer: Single point of console interactions
        ConsoleUI consoleUI = new ConsoleUI();

        // Dependency Injection Framework:
        // By passing implementations to MenuController, we eliminate Singleton abuse &
        // tight coupling
        new MenuController(consoleUI, vehicleService, buyerService, sellerService, orderService);
    }
}
