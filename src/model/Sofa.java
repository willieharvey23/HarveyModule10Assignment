package model;

// Sofa is a child class of FurnitureItem.
// It gives specific details for a sectional sofa.
public class Sofa extends FurnitureItem {

    // Constructor that sends sofa details to the parent class.
    public Sofa() {
        super("Sectional Sofa", 799.99, "Fabric");
    }

    // This method comes from the Deliverable interface.
    // The sofa has its own delivery cost because it is larger and heavier.
    @Override
    public double calculateDeliveryCost() {
        return 75.00;
    }

    // This method gives a description for the sofa.
    @Override
    public String getDescription() {
        return "A large fabric sectional sofa for a living room.";
    }
}