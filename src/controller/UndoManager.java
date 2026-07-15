package controller;

import java.util.Stack;
import model.Book;

public class UndoManager {

    private final Stack<Book> actions;

    public UndoManager() {
        actions = new Stack<>();
    }

    // Save deleted book
    public void saveAction(Book book) {
        actions.push(book);
    }

    // Undo delete
    public Book undoAction() {

        if (actions.isEmpty()) {
            return null;
        }

        return actions.pop();
    }

    public boolean isEmpty() {
        return actions.isEmpty();
    }

}