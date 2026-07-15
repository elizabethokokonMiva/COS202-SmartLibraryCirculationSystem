package controller;

import java.util.ArrayList;
import model.LibraryItem;

public class SearchEngine {

    // Linear Search by Title
    public LibraryItem linearSearch(ArrayList<LibraryItem> items, String title) {

        for (LibraryItem item : items) {
            if (item.getTitle().equalsIgnoreCase(title)) {
                return item;
            }
        }

        return null;
    }

    // Search by Author
    public ArrayList<LibraryItem> searchByAuthor(ArrayList<LibraryItem> items, String author) {

        ArrayList<LibraryItem> results = new ArrayList<>();

        for (LibraryItem item : items) {
            if (item.getAuthor().equalsIgnoreCase(author)) {
                results.add(item);
            }
        }

        return results;
    }

    // Search by Type
    public ArrayList<LibraryItem> searchByType(ArrayList<LibraryItem> items, String type) {

        ArrayList<LibraryItem> results = new ArrayList<>();

        for (LibraryItem item : items) {

            if (item.getClass().getSimpleName().equalsIgnoreCase(type)) {
                results.add(item);
            }

        }

        return results;
    }

    // Recursive Search
    public LibraryItem recursiveSearch(ArrayList<LibraryItem> items, String title, int index) {

        if (index >= items.size()) {
            return null;
        }

        if (items.get(index).getTitle().equalsIgnoreCase(title)) {
            return items.get(index);
        }

        return recursiveSearch(items, title, index + 1);
    }

    // Binary Search (List must already be sorted by title)
    public LibraryItem binarySearch(ArrayList<LibraryItem> items, String title) {

        int left = 0;
        int right = items.size() - 1;

        while (left <= right) {

            int mid = (left + right) / 2;

            int compare = items.get(mid).getTitle().compareToIgnoreCase(title);

            if (compare == 0) {
                return items.get(mid);
            }

            if (compare < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return null;
    }
}