package edu.iutcs.cr.domain;

public class Buyer extends Person {
    public Buyer(String id, String name, String email) {
        super(id, name, email);
    }

    public Buyer(String id) {
        super(id);
    }

    @Override
    public String toString() {
        return "Buyer{" + super.toString() + "}";
    }
}
