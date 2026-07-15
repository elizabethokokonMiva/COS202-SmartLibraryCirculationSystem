package model;

import java.util.ArrayList;

public class LibraryDatabase {

    private final ArrayList<LibraryItem> libraryItems;

    public LibraryDatabase() {
        libraryItems = new ArrayList<>();
    }

    // Add an item
    public void addItem(LibraryItem item) {
        libraryItems.add(item);
    }

    // Remove an item
    public void removeItem(LibraryItem item) {
        libraryItems.remove(item);
    }

    // Return all items
    public ArrayList<LibraryItem> getLibraryItems() {
        return libraryItems;
    }

    // Display all items
    public void displayAllItems() {

        if (libraryItems.isEmpty()) {
            System.out.println("Library is empty.");
            return;
        }

        for (LibraryItem item : libraryItems) {
            item.displayDetails();
            System.out.println("-----------------------------");
        }
    }
}
