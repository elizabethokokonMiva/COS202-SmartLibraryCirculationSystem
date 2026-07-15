package model;

public class Journal extends LibraryItem implements Borrowable {

    private String publisher;

    public Journal(String title, String author, int year, String publisher) {
        super(title, author, year);
        this.publisher = publisher;
    }

    @Override
    public void borrowItem() {
        if (available) {
            available = false;
            System.out.println(title + " journal borrowed.");
        } else {
            System.out.println(title + " journal is unavailable.");
        }
    }

    @Override
    public void returnItem() {
        available = true;
        System.out.println(title + " journal returned.");
    }

    @Override
    public void displayDetails() {
        System.out.println("Journal");
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Year: " + year);
        System.out.println("Publisher: " + publisher);
        System.out.println("Available: " + available);
    }
}