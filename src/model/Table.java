package model;

// Table is a child class of FurnitureItem.
// It gives specific details for a coffee table.
public class Table extends FurnitureItem {

    // Constructor that sends table details to the parent class.
    public Table() {
        super("Coffee Table", 149.99, "Oak");
    }

    // This method comes from the Deliverable interface.
    // The table has its own delivery cost.
    @Override
    public double calculateDeliveryCost() {
        return 25.00;
    }

    // This method gives a description for the table.
    @Override
    public String getDescription() {
        return "An oak coffee table for a living room.";
    }
}