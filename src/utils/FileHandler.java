package utils;

import java.io.*;
import java.util.ArrayList;
import model.Book;
import model.LibraryItem;

public class FileHandler {

    // Save Books
    public static void saveItems(ArrayList<LibraryItem> items, String fileName) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {

            for (LibraryItem item : items) {

                if (item instanceof Book) {

                Book book = (Book) item;

                 writer.write(book.getTitle() + "," +
                 book.getAuthor() + "," +
                 book.getYear() + "," +
                 book.getIsbn());

                 }

                writer.newLine();

            }

            System.out.println("Items saved successfully.");

        } catch (IOException e) {

            System.out.println("Error saving file.");

        }

    }

    // Load Books
    public static ArrayList<LibraryItem> loadItems(String fileName) {

        ArrayList<LibraryItem> items = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts.length == 4) {

                    String title = parts[0];
                    String author = parts[1];
                    int year = Integer.parseInt(parts[2]);
                    String isbn = parts[3];

                    
                    items.add(new Book(title, author, year, isbn));

                }

            }

        } 
        catch (IOException e) {

            System.out.println("Error loading file.");

        }

        return items;

    }

}