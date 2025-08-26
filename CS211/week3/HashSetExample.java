package CS211.week3;

import java.util.HashSet;


/**
 * HashSet
 *
 * Features:
 * - Does NOT !!! allow duplicate elements
 * - No specific order (unordered collection)
 * - Fast for add, remove, and search operations
 *
 * Best suited for:
 * - Checking uniqueness
 * - Fast membership tests (e.g., contains)
 * - Performing set operations (union, intersection, difference)
 */

public class HashSetExample {
    public static void main(String[] args) {
        HashSet<String> names = new HashSet<>();

        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");
        names.add("Alice"); // duplicate, will be ignored

        // Print all elements (order is not guaranteed)
        System.out.println("HashSet elements:");
        for (String name : names) {
            System.out.println(name);
        }

        // Check if an element exists
        String checkName = "Bob";
        if (names.contains(checkName)) {
            System.out.println(checkName + " is in the set.");
        } else {
            System.out.println(checkName + " is NOT in the set.");
        }

        // Remove an element
        names.remove("Charlie");
        System.out.println("After removing 'Charlie': " + names);

        // Size of the set
        System.out.println("Size of set: " + names.size());

        // Clear the set
        names.clear();
        System.out.println("Set cleared. Is empty? " + names.isEmpty());

        System.out.println("\n===== Set Operations: Union, Intersection, Difference =====");

        HashSet<String> setA = new HashSet<>();
        setA.add("apple");
        setA.add("banana");
        setA.add("cherry");

        HashSet<String> setB = new HashSet<>();
        setB.add("banana");
        setB.add("dragonfruit");
        setB.add("elderberry");

        System.out.println("Set A: " + setA);
        System.out.println("Set B: " + setB);

        // Union: all elements in A or B
        HashSet<String> union = new HashSet<>(setA);
        union.addAll(setB);
        System.out.println("Union of A and B: " + union);

        // Intersection: elements common to A and B
        HashSet<String> intersection = new HashSet<>(setA);
        intersection.retainAll(setB);
        System.out.println("Intersection of A and B: " + intersection);

        // Difference: elements in A but not in B
        HashSet<String> difference = new HashSet<>(setA);
        difference.removeAll(setB);
        System.out.println("Difference of A and B (A - B): " + difference);
    }
}