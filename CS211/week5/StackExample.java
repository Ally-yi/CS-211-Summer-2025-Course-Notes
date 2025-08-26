package CS211.week5;
import java.util.Stack;
//Stack     (Last In First Out)
//use cases：
//1. Expression evaluation and syntax parsing.
//2. Finding the correct path in a maze using backtracking.
//3. Runtime memory management.
//4. Recursion function.

public class StackExample {
    public static void main(String[] args) {
        // Create a Stack object
        Stack<String> stack = new Stack<>();

        // Check if the stack is empty
        System.out.println("Is the stack empty? " + stack.isEmpty()); // true

        // Push elements onto the stack
        stack.push("Apple");
        stack.push("Banana");
        stack.push("Cherry");
        System.out.println("Stack after pushes: " + stack); // [Apple, Banana, Cherry]

        // Peek at the top element without removing it
        System.out.println("Top element (peek): " + stack.peek()); // Cherry

        // Pop the top element (remove and return it)
        String popped = stack.pop();
        System.out.println("Popped element: " + popped); // Cherry
        System.out.println("Stack after pop: " + stack); // [Apple, Banana]

        // Search for an element (returns 1-based position from the top, or -1 if not found)
        int pos = stack.search("Apple");
        System.out.println("Position of 'Apple' from top: " + pos); // 2

        // Search for an element that doesn't exist
        int notFound = stack.search("Durian");
        System.out.println("Position of 'Durian': " + notFound); // -1

        // Check again if the stack is empty
        System.out.println("Is the stack empty now? " + stack.isEmpty()); // false
    }
}
