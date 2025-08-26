package CS211.week3;
import java.util.*;

/**
 * HashMap
 *
 * Features:
 * - Stores key-value pairs.
 * - Keys must be unique; values can be duplicated.
 * - Provides fast access (average time complexity O(1)) for add, remove, and lookup operations.
 * - Keys and values can be any type of object.
 * - Does not maintain any order of keys.
 *
 * Best suited for:
 * - You need fast access using unique keys.
 * - You do not care about the order of elements.
 * - Keys are unique and well-distributed.
 */


// User-defined class: Student
class Student {
    String name;
    int id;

    Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // Override toString() for readable output
    @Override
    public String toString() {
        return "Student{name='" + name + "', id=" + id + "}";
    }

    // Override equals() and hashCode() for correct behavior in HashMap
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Student)) return false;
        Student other = (Student) obj;
        return this.id == other.id && this.name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, id);
    }
}

public class HashMapExample {
    public static void main(String[] args) {

        // Create a HashMap with String keys and Integer values
        HashMap<String, Integer> map = new HashMap<>();

        // Add elements using put() - if the key already exists, the value is overwritten
        map.put("apple", 10);
        map.put("banana", 20);
        map.put("orange", 30);

        // Prevent duplicate key overwrite
        if (!map.containsKey("apple")) {
            map.put("apple", 50);
        }

        // Remove an entry by **key**
        map.remove("banana");

        // Print all keys
        System.out.println("Keys:");
        for (String key : map.keySet()) {
            System.out.println(key);
        }

        // Print all values
        System.out.println("\nValues:");
        for (Integer value : map.values()) {
            System.out.println(value);
        }

        // Print all key-value pairs
        System.out.println("\nKey-Value Pairs (method 1):");
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " => " + entry.getValue());
        }
        System.out.println("\nKey-Value Pairs (method 2):");
        for (String i : map.keySet()) {
            System.out.println("key: " + i + "  value: " + map.get(i));
        }
        // Directly print the entire HashMap
        System.out.println("\nKey-Value Pairs (method 3):");
        System.out.println(map);

        // Print the size of the HashMap
        System.out.println("\nMap size: " + map.size());

        // HashMap with user-defined object as value
        HashMap<Integer, Student> studentMap = new HashMap<>();
        studentMap.put(1, new Student("Alice", 1001));
        studentMap.put(2, new Student("Bob", 1002));

        System.out.println("\nHashMap with custom object as value:");
        for (Map.Entry<Integer, Student> entry : studentMap.entrySet()) {
            System.out.println("ID: " + entry.getKey() + " => " + entry.getValue());
        }

        // HashMap with user-defined object as key
        HashMap<Student, String> reverseMap = new HashMap<>();
        Student s1 = new Student("Charlie", 1003);
        Student s2 = new Student("Diana", 1004);
        reverseMap.put(s1, "Math");
        reverseMap.put(s2, "Physics");

        System.out.println("\nHashMap with custom object as key (method 1):");
        for (Map.Entry<Student, String> entry : reverseMap.entrySet()) {
            System.out.println(entry.getKey() + " => " + entry.getValue());
        }

        System.out.println("\nHashMap with custom object as key (method 2):");
        for (Student key : reverseMap.keySet()) {
            System.out.println(key + " => " + reverseMap.get(key));
        }

    }
}

