package model;

// This class represents one item inside an order.
// It stores the furniture item and the quantity ordered.
public class OrderItem {
    private final FurnitureItem item;
    private final int quantity;

    // Constructor that creates an order item with a furniture item and quantity.
    public OrderItem(FurnitureItem item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    // Calculates the total price for this item before tax and delivery.
    public double getItemTotal() {
        return item.getPrice() * quantity;
    }

    // Calculates the delivery total for this item.
    // This uses polymorphism because each furniture item has its own delivery cost.
    public double getDeliveryTotal() {
        return item.calculateDeliveryCost() * quantity;
    }

    // Returns one readable line for the receipt.
    public String getOrderLine() {
        return quantity + " x " + item.getItemName()
                + " | Item Total: $" + String.format("%.2f", getItemTotal())
                + " | Delivery: $" + String.format("%.2f", getDeliveryTotal());
    }
}