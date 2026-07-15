package gui;

import controller.ReservationQueue;
import controller.BorrowController;
import model.Book;
import model.UserAccount;
import controller.LibraryManager;
import javax.swing.*;
import java.awt.*;

public class BorrowPanel extends JPanel {
private LibraryManager manager;
private BorrowController borrowController;
private UserAccount user;
private ReservationQueue reservationQueue;

    public BorrowPanel(LibraryManager manager) {

     this.manager = manager;
     borrowController = new BorrowController();
     reservationQueue = new ReservationQueue();
     user = new UserAccount("U001", "Demo User");
        
        

        setLayout(new BorderLayout());

        JLabel title = new JLabel(
                "Borrow and Return Books",
                SwingConstants.CENTER);

        title.setFont(new Font("Arial", Font.BOLD, 20));

        add(title, BorderLayout.NORTH);

        JPanel buttons = new JPanel();

        JButton borrowButton = new JButton("Borrow Book");
        borrowButton.addActionListener(e -> borrowBook());
        
        JButton returnButton = new JButton("Return Book");
        returnButton.addActionListener(e -> returnBook());

        buttons.add(borrowButton);
        buttons.add(returnButton);

        add(buttons, BorderLayout.CENTER);

    }
private void borrowBook() {

    String title = JOptionPane.showInputDialog(
            this,
            "Enter book title to borrow:");

    if (title == null || title.trim().isEmpty()) {
        return;
    }

    Book book = manager.searchBook(title);

    if (book != null) {

        borrowController.borrowItem(user, book, reservationQueue);

        JOptionPane.showMessageDialog(
                this,
                "Borrow request processed.");

    } else {

        JOptionPane.showMessageDialog(
                this,
                "Book not found.");

    }

}
private void returnBook() {

    String title = JOptionPane.showInputDialog(
            this,
            "Enter book title to return:");

    if (title == null || title.trim().isEmpty()) {
        return;
    }

    Book book = manager.searchBook(title);

    if (book != null) {

        borrowController.returnItem(book);

        JOptionPane.showMessageDialog(
                this,
                "Book returned successfully.");

    } else {

        JOptionPane.showMessageDialog(
                this,
                "Book not found.");

    }

}
}