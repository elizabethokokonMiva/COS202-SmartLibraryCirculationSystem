package controller;

import java.util.ArrayList;
import model.LibraryItem;

public class SortingManager {

    // Bubble Sort by Title
    public void bubbleSort(ArrayList<LibraryItem> items) {

        int n = items.size();

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                if (items.get(j).getTitle().compareToIgnoreCase(items.get(j + 1).getTitle()) > 0) {

                    LibraryItem temp = items.get(j);
                    items.set(j, items.get(j + 1));
                    items.set(j + 1, temp);

                }

            }

        }

    }

    // Merge Sort
    public void mergeSort(ArrayList<LibraryItem> items) {

        items.sort((a, b) ->
                a.getTitle().compareToIgnoreCase(b.getTitle()));

    }

}