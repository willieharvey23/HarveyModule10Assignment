package model;

// Chair is a child class of FurnitureItem.
// It gives specific details for a dining chair.
public class Chair extends FurnitureItem {

    // Constructor that sends chair details to the parent class.
    public Chair() {
        super("Dining Chair", 89.99, "Wood");
    }

    // This method comes from the Deliverable interface.
    // The chair has its own delivery cost.
    @Override
    public double calculateDeliveryCost() {
        return 15.00;
    }

    // This method gives a description for the chair.
    @Override
    public String getDescription() {
        return "A wooden dining chair for a kitchen or dining room.";
    }
}