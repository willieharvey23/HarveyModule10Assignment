package model;

import service.AppUtility;

// This class represents one item inside an order.
// It stores the furniture item, quantity, and assembly choice.
public class OrderItem {
    public static final double ASSEMBLY_FEE_PER_ITEM = 25.00;

    private final FurnitureItem item;
    private final int quantity;
    private final boolean assemblyIncluded;

    // Constructor that creates an order item with a furniture item and quantity.
    public OrderItem(FurnitureItem item, int quantity, boolean assemblyIncluded) {
        this.item = item;
        this.quantity = quantity;
        this.assemblyIncluded = assemblyIncluded;
    }

    // Calculates the total price for this item before tax, delivery, and assembly.
    public double getItemTotal() {
        return item.getPrice() * quantity;
    }

    // Calculates the delivery total for this item.
    // This uses polymorphism because each furniture item has its own delivery cost.
    public double getDeliveryTotal() {
        return item.calculateDeliveryCost() * quantity;
    }

    // Calculates the assembly total if the customer selected assembly.
    public double getAssemblyTotal() {
        if (assemblyIncluded) {
            return ASSEMBLY_FEE_PER_ITEM * quantity;
        }

        return 0;
    }

    // Returns one short readable line for the cart list.
    public String getCartLine() {
        String assemblyText = assemblyIncluded ? " with assembly" : "";
        return quantity + " x " + item.getItemName() + assemblyText;
    }

    // Returns one readable line for the final receipt.
    public String getReceiptLine() {
        return quantity + " x " + item.getItemName()
                + " | Items: " + AppUtility.formatMoney(getItemTotal())
                + " | Delivery: " + AppUtility.formatMoney(getDeliveryTotal())
                + " | Assembly: " + AppUtility.formatMoney(getAssemblyTotal());
    }
}