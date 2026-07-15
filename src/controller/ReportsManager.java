package controller;

import java.util.ArrayList;
import model.LibraryItem;

public class ReportsManager {

    // Display all items
    public void generateItemReport(ArrayList<LibraryItem> items) {

        System.out.println("===== LIBRARY REPORT =====");

        if (items.isEmpty()) {
            System.out.println("No items available.");
            return;
        }

        for (LibraryItem item : items) {

            System.out.println(
                    item.getTitle() + " | "
                    + item.getAuthor() + " | "
                    + item.getYear());

        }

        System.out.println("==========================");
    }

}