package edu.iutcs.cr.ui;

import edu.iutcs.cr.domain.*;
import edu.iutcs.cr.factory.VehicleFactory;
import edu.iutcs.cr.service.OrderService;
import edu.iutcs.cr.service.PersonService;
import edu.iutcs.cr.service.VehicleService;

import java.util.Set;

public class MenuController {
    private final ConsoleUI ui;
    private final VehicleService vehicleService;
    private final PersonService<Buyer> buyerService;
    private final PersonService<Seller> sellerService;
    private final OrderService orderService;

    public MenuController(ConsoleUI ui,
            VehicleService vehicleService,
            PersonService<Buyer> buyerService,
            PersonService<Seller> sellerService,
            OrderService orderService) {
        this.ui = ui;
        this.vehicleService = vehicleService;
        this.buyerService = buyerService;
        this.sellerService = sellerService;
        this.orderService = orderService;
        start();
    }

    public void start() {
        ui.printMessage("Welcome to Car Hut");
        ui.printMessage("System loaded successfully.\n");

        boolean running = true;
        while (running) {
            ui.printNewline();
            ui.printNewline();
            int choice = showMainMenu();

            switch (choice) {
                case 1:
                    addSeller();
                    break;
                case 2:
                    addBuyer();
                    break;
                case 3:
                    addVehicle();
                    break;
                case 4:
                    showInventory();
                    break;
                case 5:
                    showSellerList();
                    break;
                case 6:
                    showBuyerList();
                    break;
                case 7:
                    createOrder();
                    break;
                case 8:
                    showInvoices();
                    break;
                case 9:
                    ui.printMessage("Saving and Exiting system...");
                    running = false;
                    break;
                default:
                    ui.printMessage("Invalid choice. Please try again.");
            }
        }
    }

    private int showMainMenu() {
        ui.printMessage("Please enter the type of operation [1-9]: ");
        ui.printMessage("1. Add new seller");
        ui.printMessage("2. Add new customer");
        ui.printMessage("3. Add car");
        ui.printMessage("4. View inventory");
        ui.printMessage("5. View seller list");
        ui.printMessage("6. View buyer list");
        ui.printNewline();
        ui.printMessage("7. Add new order");
        ui.printMessage("8. View all invoices");
        ui.printNewline();
        ui.printMessage("9. Save System and Exit");

        return ui.readInt("Enter your choice: ");
    }

    private void addSeller() {
        ui.printNewline();
        ui.printMessage("Add new seller");
        String id = ui.readString("Enter id: ");
        String name = ui.readString("Enter name: ");
        String email = ui.readString("Enter email: ");
        sellerService.addPerson(new Seller(id, name, email));
        promptToViewMainMenu();
    }

    private void addBuyer() {
        ui.printNewline();
        ui.printMessage("Add new customer");
        String id = ui.readString("Enter id: ");
        String name = ui.readString("Enter name: ");
        String email = ui.readString("Enter email: ");
        buyerService.addPerson(new Buyer(id, name, email));
        promptToViewMainMenu();
    }

    private void addVehicle() {
        ui.printNewline();
        ui.printMessage("Please enter the type of vehicle [1-5]: ");
        ui.printMessage("1. Bus");
        ui.printMessage("2. Car");
        ui.printMessage("3. Hatchback");
        ui.printMessage("4. Sedan");
        ui.printMessage("5. SUV");

        int typeChoice = ui.readInt("Enter your choice: ");
        while (typeChoice < 1 || typeChoice > 5) {
            ui.printMessage("Enter a valid vehicle type!");
            typeChoice = ui.readInt("Enter your choice: ");
        }

        VehicleType type = VehicleType.values()[typeChoice - 1];

        String regNo = ui.readString("Enter registration number: ");
        String make = ui.readString("Enter make: ");
        String model = ui.readString("Enter model: ");
        String year = ui.readString("Enter year: ");
        double price = ui.readDouble("Enter price: ");

        Vehicle vehicle = VehicleFactory.createVehicle(type, regNo, make, model, year, price);
        vehicleService.addVehicle(vehicle);
        ui.printMessage("Vehicle successfully registered!");

        promptToViewMainMenu();
    }

    private void showInventory() {
        ui.printNewline();
        ui.printMessage("Inventory list");
        Set<Vehicle> vehicles = vehicleService.getAllVehicles();
        if (vehicles.isEmpty()) {
            ui.printMessage("No vehicles present in system.");
        } else {
            vehicles.forEach(v -> ui.printMessage(v.toString()));
        }
        promptToViewMainMenu();
    }

    private void showSellerList() {
        ui.printNewline();
        ui.printMessage("Seller's list");
        Set<Seller> sellers = sellerService.getAll();
        if (sellers.isEmpty()) {
            ui.printMessage("No sellers present in system.");
        } else {
            sellers.forEach(s -> ui.printMessage(s.toString()));
        }
        promptToViewMainMenu();
    }

    private void showBuyerList() {
        ui.printNewline();
        ui.printMessage("Customer's list");
        Set<Buyer> buyers = buyerService.getAll();
        if (buyers.isEmpty()) {
            ui.printMessage("No buyers present in system.");
        } else {
            buyers.forEach(b -> ui.printMessage(b.toString()));
        }
        promptToViewMainMenu();
    }

    private void createOrder() {
        ui.printNewline();
        ui.printMessage("Create order");

        ShoppingCart cart = new ShoppingCart();
        boolean orderInProgress = true;

        while (orderInProgress) {
            ui.printMessage("Please enter the type of operation: [1-5]");
            ui.printMessage("1. Add new vehicle to cart");
            ui.printMessage("2. Remove vehicle from cart");
            ui.printMessage("3. View cart");
            ui.printMessage("4. Confirm purchase");
            ui.printNewline();
            ui.printMessage("5. Return to main menu");

            int op = ui.readInt("Enter choice: ");
            while (op < 1 || op > 5) {
                ui.printMessage("Please select a valid operation: ");
                op = ui.readInt("Enter choice: ");
            }

            switch (op) {
                case 1:
                    String regNo = ui.readString("Enter registration number of vehicle: ");
                    Vehicle v = vehicleService.findByRegistrationNumber(regNo);
                    if (v == null || !v.isAvailable()) {
                        ui.printMessage("Vehicle not available or does not exist.");
                    } else {
                        cart.addVehicle(v);
                        ui.printMessage("Added to cart.");
                    }
                    break;
                case 2:
                    String delRegNo = ui.readString("Enter the registration number of the vehicle: ");
                    cart.removeVehicle(delRegNo);
                    ui.printMessage("Removed from cart.");
                    break;
                case 3:
                    ui.printNewline();
                    ui.printMessage("Shopping cart");
                    if (cart.isEmpty()) {
                        ui.printMessage("Cart is empty");
                    } else {
                        cart.getVehicles().forEach(vehicle -> ui.printMessage(vehicle.toString()));
                    }
                    break;
                case 4:
                    finalizePurchase(cart);
                    orderInProgress = false;
                    break;
                case 5:
                    orderInProgress = false;
                    break;
            }
        }
    }

    private void finalizePurchase(ShoppingCart cart) {
        if (cart.isEmpty()) {
            ui.printMessage("Cart is empty. Purchase cannot be finalized.");
            return;
        }

        Buyer buyer = null;
        while (buyer == null) {
            String bId = ui.readString("Enter buyer id: ");
            buyer = buyerService.findById(bId);
            if (buyer == null)
                ui.printMessage("Buyer not found. Try again!");
        }

        Seller seller = null;
        while (seller == null) {
            String sId = ui.readString("Enter seller id: ");
            seller = sellerService.findById(sId);
            if (seller == null)
                ui.printMessage("Seller not found. Try again!");
        }

        boolean paid = ui.readBoolean("Is payment done (true/false): ");
        Invoice invoice = orderService.createInvoice(buyer, seller, cart, paid);

        ui.printMessage("Purchase successful!");
        printInvoiceDetails(invoice);
    }

    private void showInvoices() {
        ui.printNewline();
        ui.printMessage("Invoice list");
        Set<Invoice> invoices = orderService.getAllInvoices();
        if (invoices.isEmpty()) {
            ui.printMessage("No invoices found in system.");
        } else {
            invoices.forEach(inv -> {
                printInvoiceDetails(inv);
                ui.printNewline();
            });
        }
        promptToViewMainMenu();
    }

    private void printInvoiceDetails(Invoice inv) {
        ui.printMessage("Buyer: " + inv.getBuyer());
        ui.printMessage("Seller: " + inv.getSeller());
        ui.printMessage("Payment Status: " + (inv.isPaid() ? "Paid" : "Due"));
        ui.printMessage("Date: " + inv.getDateTime().toLocalDate() + " Time: " + inv.getDateTime().toLocalTime());
        ui.printMessage("Items:");
        inv.getShoppingCart().getVehicles().forEach(v -> ui.printMessage(" - " + v.toString()));
    }

    private void promptToViewMainMenu() {
        ui.printNewline();
        int val = -1;
        while (val != 0) {
            val = ui.readInt("Enter 0 to view main menu: ");
        }
    }
}
