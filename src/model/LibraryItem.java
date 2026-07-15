package model;

public abstract class LibraryItem {

    protected String title;
    protected String author;
    protected int year;
    protected boolean available;

    public LibraryItem(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.available = true;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public boolean isAvailable() {
        return available;
    }

    public boolean isBorrowed() {
        return !available;
    }

    public void borrowItem() {
        available = false;
    }

    public void returnItem() {
        available = true;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public abstract void displayDetails();
}