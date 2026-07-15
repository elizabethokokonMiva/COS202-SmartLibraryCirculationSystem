package gui;

import controller.LibraryManager;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;

public class MainWindow extends JFrame {

    public MainWindow() {

        setTitle("Smart Library Circulation System");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // One shared LibraryManager
        LibraryManager manager = new LibraryManager();

        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab("Borrow / Return", new BorrowPanel(manager));
        tabs.addTab("Administration", new AdminPanel(manager));

        add(tabs);
    }
}