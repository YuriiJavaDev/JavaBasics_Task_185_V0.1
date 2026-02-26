package com.yurii.pavlenko;

import java.util.ArrayList;
import java.util.List;

/**
 * Chef's assistant simulation for managing and updating product lists.
 */
public class Solution {

    public static void main(String[] args) {
        // Initialize a dynamic list for fruit names
        List<String> fruitInventory = new ArrayList<>();

        // Add initial stock
        fruitInventory.add("Apple");
        fruitInventory.add("Banana");
        fruitInventory.add("Orange");

        // Replace "Banana" with "Pear" (index 1)
        fruitInventory.set(1, "Pear");

        // Remove "Apple" as it is out of stock (index 0)
        fruitInventory.remove(0);

        // Display the final updated list
        System.out.println("Updated inventory:");
        for (String fruit : fruitInventory) {
            System.out.println(fruit);
        }
    }
}