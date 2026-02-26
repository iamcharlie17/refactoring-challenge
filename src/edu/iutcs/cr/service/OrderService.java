package edu.iutcs.cr.service;

import edu.iutcs.cr.domain.Buyer;
import edu.iutcs.cr.domain.Invoice;
import edu.iutcs.cr.domain.Seller;
import edu.iutcs.cr.domain.ShoppingCart;
import edu.iutcs.cr.repository.Repository;

import java.util.Set;

public class OrderService {
    private final Repository<Invoice> invoiceRepository;

    public OrderService(Repository<Invoice> invoiceRepository) {
        this.invoiceRepository = invoiceRepository;
    }

    public Invoice createInvoice(Buyer buyer, Seller seller, ShoppingCart cart, boolean isPaid) {
        Invoice invoice = new Invoice(buyer, seller, cart, isPaid);
        invoiceRepository.add(invoice);
        return invoice;
    }

    public Set<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }
}
