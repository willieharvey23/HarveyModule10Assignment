package gui;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import model.Customer;
import model.FurnitureItem;
import model.Order;
import model.OrderItem;
import service.AppUtility;
import service.CatalogService;

// This class creates the Swing GUI for the Furniture Ordering System.
public class FurnitureOrderFrame extends JFrame {
    private final JTextField nameField;
    private final JTextField phoneField;
    private final JTextField addressField;
    private final JTextField quantityField;

    private final JComboBox<FurnitureItem> furnitureComboBox;
    private final JCheckBox assemblyCheckBox;
    private final JRadioButton standardDeliveryButton;
    private final JRadioButton expressDeliveryButton;

    private final DefaultListModel<String> cartModel;
    private final JList<String> cartList;
    private final JTextArea itemDetailsArea;
    private final JTextArea receiptArea;

    private Order currentOrder;

    // Constructor that sets up the window and builds the GUI components.
    public FurnitureOrderFrame() {
        nameField = new JTextField(15);
        phoneField = new JTextField(15);
        addressField = new JTextField(20);
        quantityField = new JTextField("1", 5);

        furnitureComboBox = new JComboBox<>();
        assemblyCheckBox = new JCheckBox("Add assembly service");
        standardDeliveryButton = new JRadioButton("Standard delivery", true);
        expressDeliveryButton = new JRadioButton("Express delivery");

        cartModel = new DefaultListModel<>();
        cartList = new JList<>(cartModel);
        itemDetailsArea = new JTextArea(6, 25);
        receiptArea = new JTextArea(12, 40);

        setTitle("Furniture Ordering System");
        setSize(850, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        buildGui();
        loadCatalog();
        updateItemDetails();

        setVisible(true);
    }

    // Builds the main GUI layout.
    private void buildGui() {
        setLayout(new BorderLayout(10, 10));

        JLabel titleLabel = new JLabel("Furniture Ordering System", JLabel.CENTER);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(titleLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        centerPanel.add(createOrderInputPanel());
        centerPanel.add(createCartPanel());
        add(centerPanel, BorderLayout.CENTER);

        add(createReceiptPanel(), BorderLayout.SOUTH);
    }

    // Creates the left side of the GUI where the user enters order information.
    private JPanel createOrderInputPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Customer and Item Information"));

        GridBagConstraints layout = new GridBagConstraints();
        layout.insets = new Insets(6, 6, 6, 6);
        layout.fill = GridBagConstraints.HORIZONTAL;

        addFormRow(panel, layout, 0, "Customer Name:", nameField);
        addFormRow(panel, layout, 1, "Phone Number:", phoneField);
        addFormRow(panel, layout, 2, "Delivery Address:", addressField);
        addFormRow(panel, layout, 3, "Quantity:", quantityField);

        layout.gridx = 0;
        layout.gridy = 4;
        panel.add(new JLabel("Furniture Item:"), layout);

        layout.gridx = 1;
        layout.gridy = 4;
        panel.add(furnitureComboBox, layout);

        furnitureComboBox.addActionListener(event -> updateItemDetails());

        itemDetailsArea.setEditable(false);
        itemDetailsArea.setLineWrap(true);
        itemDetailsArea.setWrapStyleWord(true);

        layout.gridx = 0;
        layout.gridy = 5;
        layout.gridwidth = 2;
        panel.add(new JScrollPane(itemDetailsArea), layout);

        layout.gridy = 6;
        panel.add(assemblyCheckBox, layout);

        ButtonGroup deliveryGroup = new ButtonGroup();
        deliveryGroup.add(standardDeliveryButton);
        deliveryGroup.add(expressDeliveryButton);

        JPanel deliveryPanel = new JPanel(new GridLayout(2, 1));
        deliveryPanel.setBorder(BorderFactory.createTitledBorder("Delivery Option"));
        deliveryPanel.add(standardDeliveryButton);
        deliveryPanel.add(expressDeliveryButton);
        layout.gridy = 7;
        panel.add(deliveryPanel, layout);

        JButton addButton = new JButton("Add Item To Order");
        addButton.addActionListener(event -> handleAddItem());

        JButton checkoutButton = new JButton("Create Receipt");
        checkoutButton.addActionListener(event -> handleCheckout());

        JButton clearButton = new JButton("Clear Order");
        clearButton.addActionListener(event -> handleClearOrder());

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);
        buttonPanel.add(checkoutButton);
        buttonPanel.add(clearButton);

        layout.gridy = 8;
        panel.add(buttonPanel, layout);

        return panel;
    }

    // Helper method that adds a label and text field to the form.
    private void addFormRow(JPanel panel, GridBagConstraints layout, int row, String labelText, JTextField textField) {
        layout.gridwidth = 1;
        layout.gridx = 0;
        layout.gridy = row;
        panel.add(new JLabel(labelText), layout);

        layout.gridx = 1;
        layout.gridy = row;
        panel.add(textField, layout);
    }

    // Creates the right side of the GUI that shows the current order list.
    private JPanel createCartPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Current Order"));
        panel.add(new JScrollPane(cartList), BorderLayout.CENTER);
        return panel;
    }

    // Creates the receipt area at the bottom of the GUI.
    private JPanel createReceiptPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Receipt"));

        receiptArea.setEditable(false);
        receiptArea.setLineWrap(true);
        receiptArea.setWrapStyleWord(true);

        panel.add(new JScrollPane(receiptArea), BorderLayout.CENTER);
        return panel;
    }

    // Loads furniture items into the combo box.
    private void loadCatalog() {
        ArrayList<FurnitureItem> catalog = CatalogService.createCatalog();

        for (FurnitureItem item : catalog) {
            furnitureComboBox.addItem(item);
        }
    }

    // Updates the item detail area when the user selects a furniture item.
    private void updateItemDetails() {
        FurnitureItem selectedItem = (FurnitureItem) furnitureComboBox.getSelectedItem();

        if (selectedItem != null) {
            itemDetailsArea.setText("Item: " + selectedItem.getItemName()
                    + "\nMaterial: " + selectedItem.getMaterial()
                    + "\nPrice: " + AppUtility.formatMoney(selectedItem.getPrice())
                    + "\nBase Delivery: " + AppUtility.formatMoney(selectedItem.calculateDeliveryCost())
                    + "\nDescription: " + selectedItem.getDescription());
        }
    }

    // Handles the Add Item button click.
    private void handleAddItem() {
        if (!customerFieldsAreValid()) {
            JOptionPane.showMessageDialog(this, "Please enter the customer name, phone number, and address.");
            return;
        }

        if (!AppUtility.isPositiveInteger(quantityField.getText())) {
            JOptionPane.showMessageDialog(this, "Quantity must be a positive whole number.");
            return;
        }

        Customer customer = new Customer(
                nameField.getText().trim(),
                phoneField.getText().trim(),
                addressField.getText().trim());

        if (currentOrder == null) {
            currentOrder = new Order(customer);
        }

        FurnitureItem selectedItem = (FurnitureItem) furnitureComboBox.getSelectedItem();
        int quantity = Integer.parseInt(quantityField.getText().trim());
        boolean assemblyIncluded = assemblyCheckBox.isSelected();

        OrderItem addedItem = currentOrder.addItem(selectedItem, quantity, assemblyIncluded);
        cartModel.addElement(addedItem.getCartLine());

        receiptArea.setText("Item added to order. Click Create Receipt when finished.");
    }

    // Handles the Create Receipt button click.
    private void handleCheckout() {
        if (currentOrder == null || currentOrder.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please add at least one item before creating a receipt.");
            return;
        }

        currentOrder.setExpressDelivery(expressDeliveryButton.isSelected());
        receiptArea.setText(currentOrder.buildReceipt());
    }

    // Handles the Clear Order button click.
    private void handleClearOrder() {
        currentOrder = null;
        cartModel.clear();
        receiptArea.setText("");
        quantityField.setText("1");
        assemblyCheckBox.setSelected(false);
        standardDeliveryButton.setSelected(true);
    }

    // Checks if the customer fields are complete.
    private boolean customerFieldsAreValid() {
        return !nameField.getText().trim().isEmpty()
                && !phoneField.getText().trim().isEmpty()
                && !addressField.getText().trim().isEmpty();
    }
}