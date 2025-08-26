package CS211.week2;
import java.util.ArrayList;

/**
 * ArrayList
 *
 * Features:
 * - Resizable and flexible.
 * - Only stores objects (use Integer instead of int).
 * - Provides built-in methods like add(), remove(), size(), etc.
 *
 * Best suited for:
 * - Cases where the number of elements can change.
 * - When dynamic data structures are needed.
 */

class Person {
    String id;
    String name;
    int age;
}

public class ArrayListExample {
    public static void main(String[] args) {

        // === 1. Integer ArrayList ===
        ArrayList<Integer> ages = new ArrayList<>();
        ages.add(18);
        ages.add(20);
        ages.add(1, 56);
        System.out.println("Integer ArrayList:");
        for (int age : ages) {
            System.out.println(age);
        }

        // === 2. String ArrayList ===
        ArrayList<String> words = new ArrayList<>();
        words.add("dfs");
        words.add("sadf");

        System.out.println("\nString ArrayList:");
        for (int i = 0; i < words.size(); i++) {
            System.out.println(words.get(i));
        }

        // === 3. ArrayList of custom objects ===
        ArrayList<Person> studentList = new ArrayList<>();
        Person p = new Person();
        p.id = "79696";
        p.name = "Alice";
        p.age = 21;
        studentList.add(p);

        System.out.println("\nStudent List:");
        for (Person person : studentList) {
            System.out.println(person.id + " " + person.name + " " + person.age);
        }

        // === 4. Insert, Remove, and Search in String ArrayList ===
        ArrayList<String> ids = new ArrayList<>();
        ids.add("a");
        ids.add("b");
        ids.add("c");
        ids.add("a");
        ids.add("b");
        ids.add("c");
        System.out.println("\nInitial ID List: " + ids);

        // Insert "d" at index 1
        ids.add(1, "d");
        System.out.println("After inserting 'd' at index 1: " + ids);

        // Remove first occurrence of "b"
        ids.remove("b");
        System.out.println("After removing first 'b': " + ids);

        // Find index of first "a" and remove it
        int index = ids.indexOf("a");
        System.out.println("First index of 'a': " + index);
        if (index != -1) {
            ids.remove(index);
        }
        System.out.println("After removing first 'a': " + ids);

        // Try to remove a value that doesn't exist
        String userIDToRemove = "K";
        boolean removed = ids.remove(userIDToRemove);
        if (!removed) {
            System.out.println(userIDToRemove + " is not a member");
        } else {
            System.out.println(userIDToRemove + " successfully removed");
        }
    }
}