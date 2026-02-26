package edu.iutcs.cr.domain;

public class Seller extends Person {
    public Seller(String id, String name, String email) {
        super(id, name, email);
    }

    public Seller(String id) {
        super(id);
    }

    @Override
    public String toString() {
        return "Seller{" + super.toString() + "}";
    }
}
