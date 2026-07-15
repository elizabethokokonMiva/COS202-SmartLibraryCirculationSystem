package model;

import java.util.ArrayList;

public class UserAccount {

    private final String userId;
    private final String name;
    private final ArrayList<LibraryItem> borrowingHistory;

    public UserAccount(String userId, String name) {
        this.userId = userId;
        this.name = name;
        borrowingHistory = new ArrayList<>();
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public void borrowItem(LibraryItem item) {
        borrowingHistory.add(item);
    }

    public ArrayList<LibraryItem> getBorrowingHistory() {
        return borrowingHistory;
    }

    public void displayHistory() {

        System.out.println("Borrowing History for " + name);

        if (borrowingHistory.isEmpty()) {
            System.out.println("No borrowed items.");
            return;
        }

        for (LibraryItem item : borrowingHistory) {
            System.out.println(item.getTitle());
        }
    }
}