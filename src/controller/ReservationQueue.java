package controller;

import java.util.LinkedList;
import java.util.Queue;
import model.UserAccount;

public class ReservationQueue {

    private final Queue<UserAccount> queue;

    public ReservationQueue() {
        queue = new LinkedList<>();
    }

    // Add user to queue
    public void addToQueue(UserAccount user) {

    queue.offer(user);

    System.out.println(user.getName() + " added to reservation queue.");

}

    // Remove first user
    public UserAccount removeFromQueue() {
        return queue.poll();
    }

    // View first user
    public UserAccount peekQueue() {
        return queue.peek();
    }

    // Check if queue is empty
    public boolean isEmpty() {
        return queue.isEmpty();
    }

    // Display queue
    public void displayQueue() {

        if (queue.isEmpty()) {
            System.out.println("Reservation queue is empty.");
            return;
        }

        for (UserAccount user : queue) {
            System.out.println(user.getUserId() + " - " + user.getName());
        }

    }

}