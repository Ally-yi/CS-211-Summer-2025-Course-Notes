package CS211.week2;

/**
 * Array:
 *
 * Features:
 * - Fixed size once created.
 * - Can store primitive types (int, double, etc.).
 * - Fast access and efficient memory usage.
 *
 *Limitations:
 * - Does NOT support dynamic resizing.
 * - Cannot directly add or remove elements.
 *
 * Best suited for:
 * - Situations where the number of elements is known and does not change.
 * - Performance-critical applications.
 */

public class ArrayExample {
    public static void main(String[] args) {
        int[] numbers = new int[5]; // Fixed size array
        //String[] str = new String[5];

        // Assign values to the array
        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 30;
        numbers[3] = 40;
        numbers[4] = 50;

        // Print all elements and calculate the sum
        System.out.println("Array elements:");
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
            sum += numbers[i];
        }

        // Print the total sum
        System.out.println("Sum: " + sum);
    }
}