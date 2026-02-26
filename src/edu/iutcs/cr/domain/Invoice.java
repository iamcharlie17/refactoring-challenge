package edu.iutcs.cr.domain;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Invoice implements Serializable {
    private final Buyer buyer;
    private final Seller seller;
    private final ShoppingCart shoppingCart;
    private boolean isPaid;
    private final LocalDateTime dateTime;

    public Invoice(Buyer buyer, Seller seller, ShoppingCart shoppingCart, boolean isPaid) {
        this.buyer = buyer;
        this.seller = seller;
        this.shoppingCart = shoppingCart;
        this.isPaid = isPaid;
        this.dateTime = LocalDateTime.now();

        // Mark vehicles as unavailable when invoiced
        for (Vehicle vehicle : shoppingCart.getVehicles()) {
            vehicle.setAvailable(false);
        }
    }

    public Buyer getBuyer() {
        return buyer;
    }

    public Seller getSeller() {
        return seller;
    }

    public ShoppingCart getShoppingCart() {
        return shoppingCart;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public void setPaid(boolean paid) {
        isPaid = paid;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }
}
