package app;

import gui.FurnitureOrderFrame;
import javax.swing.SwingUtilities;

// Main class starts the Furniture Ordering System GUI program.
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FurnitureOrderFrame());
    }
}