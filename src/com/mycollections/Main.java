/**
 *      Given two arrays, one is array of political parties namely -  party,
 *  and their corresponding array of seats received - seats. You have to
 *  print the political parties in lexicographical sorted order along with
 *  their seats, and highest seats received by the party.
 */

package com.mycollections;

import java.util.Map;
import java.util.TreeMap;

/**
 *  Main class.
 */
public class Main {

    // Method to print name of party and amount of seats.
    public static void Election2019(String party[], int seats[]) {

        // Creating map with data.
        Map<String, Integer> map = new TreeMap<>();

        // Filling map with data.
        for (int i = 0; i < party.length; i++) {

            map.put(party[i], seats[i]);

        }

        // Maximum number variable.
        int maxNumber = 0;

        // Iterating through map and printing names and seats.
        for (Map.Entry el : map.entrySet()) {

            int number =  (int)el.getValue();

            // Printing to console.
            System.out.println(el.getKey() + " " + number);

            // Condition.
            if (number > maxNumber) {
                maxNumber = number;
            }
        }

        // Printing maximum of seats.
        System.out.println(maxNumber);
    }

    // Main method to drive java program.
    public static void main(String[] args) {

        // Array with names of parties.
        String[] arr1 = {"D", "A", "C", "B", "E", "F", "G"};

        // Array with seats.
        int[] arr2 = {90, 150, 33, 23, 17, 500, 2};

        // Calling method Election2019().
        Main.Election2019(arr1, arr2);

    }
}