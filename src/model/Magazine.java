package model;

public class Magazine extends LibraryItem implements Borrowable {

    private final int issueNumber;

    public Magazine(String title, String author, int year, int issueNumber) {
        super(title, author, year);
        this.issueNumber = issueNumber;
    }

    @Override
    public void borrowItem() {
        if (available) {
            available = false;
            System.out.println(title + " magazine borrowed.");
        } else {
            System.out.println(title + " magazine is unavailable.");
        }
    }

    @Override
    public void returnItem() {
        available = true;
        System.out.println(title + " magazine returned.");
    }

    @Override
    public void displayDetails() {
        System.out.println("Magazine");
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Year: " + year);
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Available: " + available);
    }
}