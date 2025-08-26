package CS211.week4;

// ==: address
// .equals(): value

import java.util.Scanner;

public class EqualityDemo {
    public static void main(String[] args) {
        // Case 1: String literals
        String a1 = "ji";
        String a2 = "ji";

        System.out.println("Case 1: Assigned using string literals");
        System.out.println("a1 == a2: " + (a1 == a2));          // true
        System.out.println("a1.equals(a2): " + a1.equals(a2));  // true
        System.out.println();

        // Divider
        System.out.println("-----------");

        // Case 2: Strings created from user input
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter the string 'ji': ");
        String userInput = scanner.nextLine(); // Assume user types: ji

        String a3 = "ji";
        String a4 = userInput;

        System.out.println("\nCase 2: String from user input");
        System.out.println("a3 == a4: " + (a3 == a4));          // false
        System.out.println("a3.equals(a4): " + a3.equals(a4));  // true
        System.out.println();

        // Divider
        System.out.println("-----------");

        // Case 3: Use intern() on input string
        String a5 = userInput.intern();
        //intern():to return a reference to the string in the string pool that has
        //the same content as the current string; if it doesn't exist, the string is added to the pool.

        System.out.println("Case 3: Using intern() on user input");
        System.out.println("a3 == a5: " + (a3 == a5));          // true
        System.out.println("a3.equals(a5): " + a3.equals(a5));  // true
    }
}