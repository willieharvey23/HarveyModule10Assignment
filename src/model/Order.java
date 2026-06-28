package model;

import java.util.ArrayList;

// This class represents a full customer order.
// It stores the customer, the ordered items, and calculates totals.
public class Order {
    private final Customer customer;
    private final ArrayList<OrderItem> items;

    // This is a final constant because the tax rate should not change during the program.
    private static final double TAX_RATE = 0.07;

    // Constructor that creates an order for one customer.
    public Order(Customer customer) {
        this.customer = customer;
        this.items = new ArrayList<>();
    }

    // Adds a furniture item and quantity to the order.
    public void addItem(FurnitureItem item, int quantity) {
        items.add(new OrderItem(item, quantity));
    }

    // Calculates the subtotal for all ordered furniture items.
    public double calculateSubtotal() {
        double subtotal = 0;

        for (OrderItem orderItem : items) {
            subtotal += orderItem.getItemTotal();
        }

        return subtotal;
    }

    // Calculates the total delivery cost for the full order.
    public double calculateDeliveryTotal() {
        double deliveryTotal = 0;

        for (OrderItem orderItem : items) {
            deliveryTotal += orderItem.getDeliveryTotal();
        }

        return deliveryTotal;
    }

    // Calculates tax using the subtotal and tax rate.
    public double calculateTax() {
        return calculateSubtotal() * TAX_RATE;
    }

    // Calculates the final total including subtotal, tax, and delivery.
    public double calculateGrandTotal() {
        return calculateSubtotal() + calculateTax() + calculateDeliveryTotal();
    }

    // Prints the full receipt for the customer.
    public void printReceipt() {
        System.out.println();
        System.out.println("Furniture Ordering System Receipt");
        System.out.println("--------------------------------");
        System.out.println("Customer: " + customer.getCustomerInfo());
        System.out.println();

        for (OrderItem orderItem : items) {
            System.out.println(orderItem.getOrderLine());
        }

        System.out.println();
        System.out.println("Subtotal: $" + String.format("%.2f", calculateSubtotal()));
        System.out.println("Tax: $" + String.format("%.2f", calculateTax()));
        System.out.println("Delivery Total: $" + String.format("%.2f", calculateDeliveryTotal()));
        System.out.println("Grand Total: $" + String.format("%.2f", calculateGrandTotal()));
    }
}