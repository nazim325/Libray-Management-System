package ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import model.Book;
import model.LibraryItem;
import service.LibraryService;

/**
 * Main window of the Library Management System.
 * Layout: NORTH = title, CENTER = form + table, SOUTH = buttons.
 */
public class LibraryManagementGUI extends JFrame {

    // Service layer (all data operations go through here)
    private final LibraryService service = new LibraryService();

    // Form fields
    private JTextField txtId, txtTitle, txtAuthor, txtGenre, txtIsbn;

    // Table components
    private DefaultTableModel tableModel;
    private JTable table;

    public LibraryManagementGUI() {
        setTitle("Library Management System");
        setSize(1100, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // center on screen
        setLayout(new BorderLayout(10, 10));

        add(createTitlePanel(), BorderLayout.NORTH);
        add(createCenterPanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);

        setVisible(true);
    }

    // ================= NORTH: title =================
    private JLabel createTitlePanel() {
        JLabel title = new JLabel("LIBRARY MANAGEMENT SYSTEM", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 5, 0));
        return title;
    }

    // ================= CENTER: form (left) + table (right) =================
    private JPanel createCenterPanel() {
        JPanel center = new JPanel(new GridLayout(1, 2, 10, 10));
        center.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        center.add(createFormPanel());
        center.add(createTablePanel());
        return center;
    }

    private JPanel createFormPanel() {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBorder(new TitledBorder("Book Information"));

        JPanel form = new JPanel(new GridLayout(5, 2, 10, 20));
        form.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));

        txtId = new JTextField();
        txtTitle = new JTextField();
        txtAuthor = new JTextField();
        txtGenre = new JTextField();
        txtIsbn = new JTextField();

        form.add(new JLabel("Book ID:"));
        form.add(txtId);
        form.add(new JLabel("Title:"));
        form.add(txtTitle);
        form.add(new JLabel("Author:"));
        form.add(txtAuthor);
        form.add(new JLabel("Genre:"));
        form.add(txtGenre);
        form.add(new JLabel("ISBN:"));
        form.add(txtIsbn);

        wrapper.add(form, BorderLayout.NORTH);
        return wrapper;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new TitledBorder("Library Catalog"));

        String[] columns = {"Book ID", "Title", "Author", "Genre", "ISBN", "Status"};

        // Non-editable table model
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(24);

        // Clicking a row fills the form fields
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                populateFieldsFromSelectedRow();
            }
        });

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    // ================= SOUTH: buttons =================
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));

        JButton btnAdd = new JButton("Add Book");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnSearch = new JButton("Search");
        JButton btnIssue = new JButton("Issue / Return");
        JButton btnClear = new JButton("Clear");

        btnAdd.addActionListener(e -> addBook());
        btnUpdate.addActionListener(e -> updateBook());
        btnDelete.addActionListener(e -> deleteBook());
        btnSearch.addActionListener(e -> searchBook());
        btnIssue.addActionListener(e -> toggleIssueReturn());
        btnClear.addActionListener(e -> clearFields());

        panel.add(btnAdd);
        panel.add(btnUpdate);
        panel.add(btnDelete);
        panel.add(btnSearch);
        panel.add(btnIssue);
        panel.add(btnClear);
        return panel;
    }

    // ================= Button actions =================

    private void addBook() {
        if (!validateFields()) {
            return;
        }
        // New books start as available
        Book book = new Book(txtId.getText().trim(), txtTitle.getText().trim(),
                txtAuthor.getText().trim(), txtGenre.getText().trim(),
                txtIsbn.getText().trim(), true);

        if (service.addBook(book)) {
            refreshTable();
            clearFields();
            showInfo("Book added successfully!");
        } else {
            showError("A book with ID '" + book.getItemId() + "' already exists.");
        }
    }

    private void updateBook() {
        if (!validateFields()) {
            return;
        }
        String id = txtId.getText().trim();
        if (service.searchItem(id) == null) {
            showError("No book found with ID '" + id + "'.");
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this,
                "Update book '" + id + "'?", "Confirm Update", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            service.updateBook(id, txtTitle.getText().trim(), txtAuthor.getText().trim(),
                    txtGenre.getText().trim(), txtIsbn.getText().trim());
            refreshTable();
            showInfo("Book updated successfully!");
        }
    }

    private void deleteBook() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            showError("Enter or select a Book ID to delete.");
            return;
        }
        if (service.searchItem(id) == null) {
            showError("No book found with ID '" + id + "'.");
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete book '" + id + "'?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (choice == JOptionPane.YES_OPTION) {
            service.deleteItem(id);
            refreshTable();
            clearFields();
            showInfo("Book deleted successfully!");
        }
    }

    private void searchBook() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            showError("Enter a Book ID to search.");
            return;
        }
        LibraryItem item = service.searchItem(id);
        if (item == null) {
            showError("No book found with ID '" + id + "'.");
            return;
        }
        // Highlight the matching row (this also fills the fields via the selection listener)
        for (int row = 0; row < tableModel.getRowCount(); row++) {
            if (tableModel.getValueAt(row, 0).toString().equalsIgnoreCase(item.getItemId())) {
                table.setRowSelectionInterval(row, row);
                break;
            }
        }
        // Polymorphism in action: getItemDetails() resolves to Book's version
        JOptionPane.showMessageDialog(this, item.getItemDetails(),
                "Book Found", JOptionPane.INFORMATION_MESSAGE);
    }

    private void toggleIssueReturn() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            showError("Enter or select a Book ID to issue/return.");
            return;
        }
        if (service.toggleIssueReturn(id)) {
            refreshTable();
            LibraryItem item = service.searchItem(id);
            showInfo("Book '" + item.getItemId() + "' is now "
                    + (item.isAvailable() ? "Available (returned)." : "Issued."));
        } else {
            showError("No book found with ID '" + id + "'.");
        }
    }

    // ================= Helpers =================

    /** Checks for empty fields and a valid ISBN (digits and hyphens only). */
    private boolean validateFields() {
        if (txtId.getText().trim().isEmpty() || txtTitle.getText().trim().isEmpty()
                || txtAuthor.getText().trim().isEmpty() || txtGenre.getText().trim().isEmpty()
                || txtIsbn.getText().trim().isEmpty()) {
            showError("All fields are required. Please fill in every field.");
            return false;
        }
        if (!txtIsbn.getText().trim().matches("[0-9\\-]+")) {
            showError("ISBN must contain only digits and hyphens.");
            return false;
        }
        return true;
    }

    /** Rebuilds the table rows from the service's data. */
    private void refreshTable() {
        tableModel.setRowCount(0);
        for (LibraryItem item : service.getAllItems()) {
            if (item instanceof Book) {
                Book b = (Book) item;
                tableModel.addRow(new Object[]{
                    b.getItemId(), b.getTitle(), b.getAuthor(), b.getGenre(), b.getIsbn(),
                    b.isAvailable() ? "Available" : "Issued"
                });
            }
        }
    }

    /** Copies the selected table row into the text fields. */
    private void populateFieldsFromSelectedRow() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            txtId.setText(tableModel.getValueAt(row, 0).toString());
            txtTitle.setText(tableModel.getValueAt(row, 1).toString());
            txtAuthor.setText(tableModel.getValueAt(row, 2).toString());
            txtGenre.setText(tableModel.getValueAt(row, 3).toString());
            txtIsbn.setText(tableModel.getValueAt(row, 4).toString());
        }
    }

    private void clearFields() {
        txtId.setText("");
        txtTitle.setText("");
        txtAuthor.setText("");
        txtGenre.setText("");
        txtIsbn.setText("");
        table.clearSelection();
        txtId.requestFocus();
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showInfo(String message) {
        JOptionPane.showMessageDialog(this, message, "Success", JOptionPane.INFORMATION_MESSAGE);
    }
}
