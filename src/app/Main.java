package app;

import java.util.ArrayList;
import java.util.Scanner;
import model.Bed;
import model.Chair;
import model.Customer;
import model.FurnitureItem;
import model.Order;
import model.Sofa;
import model.Table;

// Main class starts the Furniture Ordering System program.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // The catalog uses FurnitureItem as the list type.
        // This is polymorphism because the list can store Chair, Table, Sofa, and Bed objects.
        ArrayList<FurnitureItem> catalog = new ArrayList<>();
        catalog.add(new Chair());
        catalog.add(new Table());
        catalog.add(new Sofa());
        catalog.add(new Bed());

        System.out.println("Welcome to the Furniture Ordering System");
        System.out.println();

        // Gets customer information from the user.
        System.out.print("Enter customer name: ");
        String name = scanner.nextLine();

        System.out.print("Enter phone number: ");
        String phoneNumber = scanner.nextLine();

        System.out.print("Enter delivery address: ");
        String address = scanner.nextLine();

        // Creates a customer object and an order object.
        Customer customer = new Customer(name, phoneNumber, address);
        Order order = new Order(customer);

        boolean keepOrdering = true;

        // This loop lets the user keep adding items until they are finished.
        while (keepOrdering) {
            System.out.println();
            System.out.println("Furniture Catalog");

            // Shows all furniture items in the catalog.
            // Polymorphism is used here because each item may have its own description and delivery cost.
            for (int i = 0; i < catalog.size(); i++) {
                FurnitureItem item = catalog.get(i);
                System.out.println((i + 1) + ". " + item);
                System.out.println("   " + item.getDescription());
                System.out.println("   Delivery Cost: $" + String.format("%.2f", item.calculateDeliveryCost()));
            }

            // Gets the item choice and quantity from the user.
            System.out.print("Choose an item number: ");
            int itemChoice = scanner.nextInt();

            System.out.print("Enter quantity: ");
            int quantity = scanner.nextInt();

            // Checks that the user selected a valid item number.
            if (itemChoice >= 1 && itemChoice <= catalog.size()) {
                FurnitureItem selectedItem = catalog.get(itemChoice - 1);
                order.addItem(selectedItem, quantity);
                System.out.println(selectedItem.getItemName() + " added to order.");
            } else {
                System.out.println("Invalid item choice.");
            }

            // Asks the user if they want to keep ordering.
            System.out.print("Would you like to add another item? Enter yes or no: ");
            scanner.nextLine();
            String answer = scanner.nextLine();

            if (!answer.equalsIgnoreCase("yes")) {
                keepOrdering = false;
            }
        }

        // Prints the final receipt after the user is done ordering.
        order.printReceipt();

        // Closes the scanner.
        scanner.close();
    }
}