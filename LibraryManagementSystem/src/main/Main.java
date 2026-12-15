package main;

import javax.swing.SwingUtilities;
import ui.LibraryManagementGUI;

/**
 * Entry point of the application.
 * Launches the GUI on the Event Dispatch Thread (the correct way for Swing).
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LibraryManagementGUI());
    }
}
