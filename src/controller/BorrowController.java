package controller;

import model.LibraryItem;
import model.UserAccount;

public class BorrowController {

    // Borrow an item
    public void borrowItem(UserAccount user,
                       LibraryItem item,
                       ReservationQueue queue) {

    if (!item.isBorrowed()) {

        item.borrowItem();
        user.borrowItem(item);

        System.out.println(user.getName() + " borrowed " + item.getTitle());

    } else {

        queue.addToQueue(user);

        System.out.println(
                "Book already borrowed. "
                + user.getName()
                + " added to reservation queue.");

    }

}

    // Return an item
    public void returnItem(LibraryItem item) {

        if (item.isBorrowed()) {

            item.returnItem();


        } else {

            System.out.println("Item was not borrowed.");

        }
    }

}