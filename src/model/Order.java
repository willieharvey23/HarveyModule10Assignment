package model;

import java.util.ArrayList;
import service.AppUtility;

// This class represents a full customer order.
// It stores the customer, ordered items, and calculates totals.
public class Order {
    private final Customer customer;
    private final ArrayList<OrderItem> items;

    // Static final variables are constants that do not change while the program runs.
    private static final double TAX_RATE = 0.07;
    private static final double EXPRESS_DELIVERY_MULTIPLIER = 1.25;

    private boolean expressDelivery;

    // Constructor that creates an order for one customer.
    public Order(Customer customer) {
        this.customer = customer;
        this.items = new ArrayList<>();
        this.expressDelivery = false;
    }

    // Adds a furniture item and quantity to the order.
    public OrderItem addItem(FurnitureItem item, int quantity, boolean assemblyIncluded) {
        OrderItem orderItem = new OrderItem(item, quantity, assemblyIncluded);
        items.add(orderItem);
        return orderItem;
    }

    // Sets whether the customer selected express delivery.
    public void setExpressDelivery(boolean expressDelivery) {
        this.expressDelivery = expressDelivery;
    }

    // Checks if the order has no items.
    public boolean isEmpty() {
        return items.isEmpty();
    }

    // Removes all items from the order.
    public void clearItems() {
        items.clear();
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

        if (expressDelivery) {
            deliveryTotal *= EXPRESS_DELIVERY_MULTIPLIER;
        }

        return deliveryTotal;
    }

    // Calculates the total assembly cost for the full order.
    public double calculateAssemblyTotal() {
        double assemblyTotal = 0;

        for (OrderItem orderItem : items) {
            assemblyTotal += orderItem.getAssemblyTotal();
        }

        return assemblyTotal;
    }

    // Calculates tax using the subtotal and assembly total.
    public double calculateTax() {
        return (calculateSubtotal() + calculateAssemblyTotal()) * TAX_RATE;
    }

    // Calculates the final total including subtotal, assembly, tax, and delivery.
    public double calculateGrandTotal() {
        return calculateSubtotal() + calculateAssemblyTotal() + calculateTax() + calculateDeliveryTotal();
    }

    // Builds and returns the full receipt as a String.
    public String buildReceipt() {
        StringBuilder receipt = new StringBuilder();

        receipt.append("Furniture Ordering System Receipt\n");
        receipt.append("================================\n");
        receipt.append("Customer: ").append(customer.getCustomerInfo()).append("\n");
        receipt.append("Delivery Type: ").append(expressDelivery ? "Express" : "Standard").append("\n");
        receipt.append("\nOrdered Items:\n");

        for (OrderItem orderItem : items) {
            receipt.append(orderItem.getReceiptLine()).append("\n");
        }

        receipt.append("\nSubtotal: ").append(AppUtility.formatMoney(calculateSubtotal())).append("\n");
        receipt.append("Assembly Total: ").append(AppUtility.formatMoney(calculateAssemblyTotal())).append("\n");
        receipt.append("Tax: ").append(AppUtility.formatMoney(calculateTax())).append("\n");
        receipt.append("Delivery Total: ").append(AppUtility.formatMoney(calculateDeliveryTotal())).append("\n");
        receipt.append("Grand Total: ").append(AppUtility.formatMoney(calculateGrandTotal())).append("\n");
        receipt.append("\nCatalog Items Created: ").append(FurnitureItem.getItemCounter()).append("\n");

        return receipt.toString();
    }
}