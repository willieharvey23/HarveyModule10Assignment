package service;

// This interface is used for anything that can be delivered.
// Each class that implements this interface must provide its own delivery cost.
public interface Deliverable {
    double calculateDeliveryCost();
}