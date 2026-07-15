package controller;

import java.util.ArrayList;
import model.Book;

public class LibraryManager {

    private final ArrayList<Book> books;

    public LibraryManager() {
        books = new ArrayList<>();
    }

    // Add Book
    public void addBook(Book book) {
        books.add(book);
        System.out.println(book.getTitle() + " added successfully.");
    }

    // Delete Book
    public boolean deleteBook(String title) {

        Book book = searchBook(title);

        if (book != null) {
            books.remove(book);
            return true;
        }

        return false;
    }

    // Update Book
    public boolean updateBook(String oldTitle, Book newBook) {

        Book oldBook = searchBook(oldTitle);

        if (oldBook != null) {

            int index = books.indexOf(oldBook);

            books.set(index, newBook);

            return true;

        }

        return false;

    }

    // Search Book
    public Book searchBook(String title) {

        for (Book book : books) {

            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }

        }

        return null;

    }

    // Display Books
    public void displayBooks() {

        if (books.isEmpty()) {

            System.out.println("Library is empty.");

            return;

        }

        for (Book book : books) {

            book.displayDetails();

            System.out.println("------------------------");

        }

    }

    public ArrayList<Book> getBooks() {
        return books;
    }

}