package model;

// This class stores customer information for the order.
public class Customer {
    private final String name;
    private final String phoneNumber;
    private final String address;

    // Constructor that creates a customer with a name, phone number, and address.
    public Customer(String name, String phoneNumber, String address) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    // Returns the customer name.
    public String getName() {
        return name;
    }

    // Returns the customer phone number.
    public String getPhoneNumber() {
        return phoneNumber;
    }

    // Returns the customer delivery address.
    public String getAddress() {
        return address;
    }

    // Returns the customer information in one readable line.
    public String getCustomerInfo() {
        return name + " | Phone: " + phoneNumber + " | Address: " + address;
    }
}