package model;

import service.AppUtility;
import service.Deliverable;

// This is the abstract parent class for all furniture items.
// It implements the Deliverable interface, so all furniture items must have a delivery cost.
public abstract class FurnitureItem implements Deliverable {
    private static int itemCounter = 0;

    private final String itemName;
    private final double price;
    private final String material;

    // Constructor that sets the common information for every furniture item.
    public FurnitureItem(String itemName, double price, String material) {
        this.itemName = itemName;
        this.price = price;
        this.material = material;
        itemCounter++;
    }

    // Static method that returns the number of furniture item objects created.
    public static int getItemCounter() {
        return itemCounter;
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
    public abstract String getDescription();

    // This method controls how each furniture item appears in the combo box.
    @Override
    public String toString() {
        return itemName + " | " + material + " | " + AppUtility.formatMoney(price);
    }
}