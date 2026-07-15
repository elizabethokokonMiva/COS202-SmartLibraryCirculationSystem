package gui;

import controller.ReportsManager;
import controller.UndoManager;
import utils.FileHandler;
import java.util.ArrayList;
import model.LibraryItem;
import controller.LibraryManager;
import model.Book;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AdminPanel extends JPanel {

private JTextField titleField;
private JTextField authorField;
private JTextField yearField;
private JTextField isbnField;

private UndoManager undoManager;
private LibraryManager manager;
private JButton addBookButton;

private JTable bookTable;
private DefaultTableModel tableModel;
private ReportsManager reportsManager;

    public AdminPanel(LibraryManager manager) {

        setLayout(new BorderLayout());
        this.manager = manager;
        undoManager = new UndoManager();
        reportsManager = new ReportsManager();

        JLabel title = new JLabel(
                "Library Administration",
                SwingConstants.CENTER);

        title.setFont(new Font("Arial", Font.BOLD, 20));

        add(title, BorderLayout.NORTH);
        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));

        form.add(new JLabel("Title:"));
        titleField = new JTextField();
        form.add(titleField);

        form.add(new JLabel("Author:"));
        authorField = new JTextField();
        form.add(authorField);

        form.add(new JLabel("Year:"));
        yearField = new JTextField();
        form.add(yearField);

        form.add(new JLabel("ISBN:"));
        isbnField = new JTextField();
        form.add(isbnField);

        add(form, BorderLayout.WEST);
        
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));

        addBookButton = new JButton("Add Book");
        panel.add(addBookButton);
        JButton deleteButton = new JButton("Delete Book");
        panel.add(deleteButton);
        JButton updateButton = new JButton("Update Book");
        panel.add(updateButton);
        JButton searchButton = new JButton("Search");
        panel.add(searchButton);
        JButton sortButton = new JButton("Sort");
        panel.add(sortButton);
        JButton saveButton = new JButton("Save");
        panel.add(saveButton);
        JButton undoButton = new JButton("Undo");
        panel.add(undoButton);
        JButton reportButton = new JButton("Report");
        panel.add(reportButton);

        add(panel, BorderLayout.CENTER);
        tableModel = new DefaultTableModel(
        new String[]{"Title", "Author", "Year", "ISBN"}, 0);

        bookTable = new JTable(tableModel);

        add(new JScrollPane(bookTable), BorderLayout.SOUTH);
        ArrayList<LibraryItem> items = FileHandler.loadItems("library.txt");

         for (LibraryItem item : items) {

         if (item instanceof Book) {
         manager.addBook((Book) item);
         }

        }

        refreshTable();
 
        addBookButton.addActionListener(e -> addBook());
        deleteButton.addActionListener(e -> deleteBook());
        updateButton.addActionListener(e -> updateBook());
        searchButton.addActionListener(e -> searchBook());
        sortButton.addActionListener(e -> sortBooks());
        saveButton.addActionListener(e -> saveBooks());
        undoButton.addActionListener(e -> undoDelete());
        reportButton.addActionListener(e -> generateReport());
    }
    private void addBook() {

    try {

        String title = titleField.getText().trim();
        String author = authorField.getText().trim();
        int year = Integer.parseInt(yearField.getText().trim());
        String isbn = isbnField.getText().trim();

        Book book = new Book(title, author, year, isbn);

        manager.addBook(book);
        tableModel.addRow(new Object[]{
        title,
        author,
        year,
        isbn
        });

        JOptionPane.showMessageDialog(
                this,
                "Book added successfully!");

        titleField.setText("");
        authorField.setText("");
        yearField.setText("");
        isbnField.setText("");

    } catch (NumberFormatException ex) {

        JOptionPane.showMessageDialog(
                this,
                "Year must be a valid number!");

    } catch (Exception ex) {

        JOptionPane.showMessageDialog(
                this,
                "Error adding book: " + ex.getMessage());

    }

}
    private void deleteBook() {

    int selectedRow = bookTable.getSelectedRow();

    if (selectedRow == -1) {

        JOptionPane.showMessageDialog(
                this,
                "Please select a book to delete.");

        return;
    }

    String title = tableModel.getValueAt(selectedRow, 0).toString();

     Book book = manager.searchBook(title);

     if (book != null) {
     undoManager.saveAction(book);
     }

    boolean deleted = manager.deleteBook(title);

    if (deleted) {

        tableModel.removeRow(selectedRow);

        JOptionPane.showMessageDialog(
                this,
                "Book deleted successfully.");

    } else {

        JOptionPane.showMessageDialog(
                this,
                "Book not found.");

    }

}
    private void updateBook() {

    int selectedRow = bookTable.getSelectedRow();

    if (selectedRow == -1) {

        JOptionPane.showMessageDialog(
                this,
                "Please select a book to update.");

        return;
    }

    try {

        String oldTitle = tableModel.getValueAt(selectedRow, 0).toString();

        String newTitle = titleField.getText().trim();
        String newAuthor = authorField.getText().trim();
        int newYear = Integer.parseInt(yearField.getText().trim());
        String newIsbn = isbnField.getText().trim();

        Book updatedBook = new Book(newTitle, newAuthor, newYear, newIsbn);

        boolean updated = manager.updateBook(oldTitle, updatedBook);

        if (updated) {

            tableModel.setValueAt(newTitle, selectedRow, 0);
            tableModel.setValueAt(newAuthor, selectedRow, 1);
            tableModel.setValueAt(newYear, selectedRow, 2);
            tableModel.setValueAt(newIsbn, selectedRow, 3);

            JOptionPane.showMessageDialog(
                    this,
                    "Book updated successfully!");

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Book not found.");

        }

    } catch (NumberFormatException ex) {

        JOptionPane.showMessageDialog(
                this,
                "Year must be a valid number.");

    }

}
    private void searchBook() {

    String title = JOptionPane.showInputDialog(
            this,
            "Enter book title:");

    if (title == null || title.trim().isEmpty()) {
        return;
    }

    Book book = manager.searchBook(title);

    if (book != null) {

        titleField.setText(book.getTitle());
        authorField.setText(book.getAuthor());
        yearField.setText(String.valueOf(book.getYear()));
        isbnField.setText(book.getIsbn());

        JOptionPane.showMessageDialog(
                this,
                "Book found!");

    } else {

        JOptionPane.showMessageDialog(
                this,
                "Book not found.");

    }

}
    private void sortBooks() {

    manager.getBooks().sort((b1, b2) ->
            b1.getTitle().compareToIgnoreCase(b2.getTitle()));

    tableModel.setRowCount(0);

    for (Book book : manager.getBooks()) {

        tableModel.addRow(new Object[]{
            book.getTitle(),
            book.getAuthor(),
            book.getYear(),
            book.getIsbn()
        });

    }

    JOptionPane.showMessageDialog(
            this,
            "Books sorted successfully!");

}
    private void saveBooks() {

    ArrayList<LibraryItem> items = new ArrayList<>();

    items.addAll(manager.getBooks());

    FileHandler.saveItems(items, "library.txt");

    JOptionPane.showMessageDialog(
            this,
            "Books saved successfully!");

}
    private void refreshTable() {

    tableModel.setRowCount(0);

    for (Book book : manager.getBooks()) {

        tableModel.addRow(new Object[]{
            book.getTitle(),
            book.getAuthor(),
            book.getYear(),
            book.getIsbn()
        });

    }

}
    private void undoDelete() {

    if (undoManager.isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "Nothing to undo.");

        return;
    }

    Book book = undoManager.undoAction();

    if (book != null) {

        manager.addBook(book);

        tableModel.addRow(new Object[]{
            book.getTitle(),
            book.getAuthor(),
            book.getYear(),
            book.getIsbn()
        });

        JOptionPane.showMessageDialog(
                this,
                "Book restored successfully!");
    }

}
    private void generateReport() {

    ArrayList<LibraryItem> items = new ArrayList<>();

    items.addAll(manager.getBooks());

    reportsManager.generateItemReport(items);

    JOptionPane.showMessageDialog(
            this,
            "Library report generated. Check the Output window.");

}
}