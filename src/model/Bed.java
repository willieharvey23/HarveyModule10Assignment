package model;

// Bed is a child class of FurnitureItem.
// It gives specific details for a queen bed frame.
public class Bed extends FurnitureItem {

    // Constructor that sends bed details to the parent class.
    public Bed() {
        super("Queen Bed Frame", 399.99, "Metal");
    }

    // This method comes from the Deliverable interface.
    // The bed has its own delivery cost.
    @Override
    public double calculateDeliveryCost() {
        return 55.00;
    }

    // This method gives a description for the bed.
    @Override
    public String getDescription() {
        return "A queen size metal bed frame for a bedroom.";
    }
}