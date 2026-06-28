package model;

import service.Deliverable;

// This is the abstract parent class for all furniture items.
// It implements the Deliverable interface, so all furniture items must have a delivery cost.
public abstract class FurnitureItem implements Deliverable {
    private final String itemName;
    private final double price;
    private final String material;

    // Constructor that sets the common information for every furniture item.
    public FurnitureItem(String itemName, double price, String material) {
        this.itemName = itemName;
        this.price = price;
        this.material = material;
    }

    // Returns the name of the furniture item.
    public String getItemName() {
        return itemName;
    }

    // Returns the price of the furniture item.
    public double getPrice() {
        return price;
    }

    // Returns the material of the furniture item.
    public String getMaterial() {
        return material;
    }

    // Abstract method that each child class must define.
    // This allows each furniture item to have its own description.
    public abstract String getDescription();

    // This method returns a simple text version of the furniture item.
    @Override
    public String toString() {
        return itemName + " | Material: " + material + " | Price: $" + String.format("%.2f", price);
    }
}