package CS211.week5;

// Node class
class Node<T> {
    T data;
    Node<T> next;   // 不再引用 week6

    Node(T data) {
        this.data = data;
        this.next = null;
    }
}

// LinkedList class
class MyLinkedList<T> {
    private Node<T> head;  // 改成 Node<T>

    // Add at the end
    public void add(T data) {
        Node<T> newNode = new Node<>(data);  // 改成 Node<T>
        if (head == null) {
            head = newNode;
            return;
        }
        Node<T> current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    // Search for an element
    public boolean search(T key) {
        Node<T> current = head;
        while (current != null) {
            if (current.data.equals(key)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    // Remove by value
    public void remove(T key) {
        if (head == null) return;

        if (head.data.equals(key)) {
            head = head.next;
            return;
        }

        Node<T> current = head;
        while (current.next != null) {
            if (current.next.data.equals(key)) {
                current.next = current.next.next;
                return;
            }
            current = current.next;
        }
    }

    // Print all elements
    public void printList() {
        Node<T> current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
}

// Test class
public class LinkedListExample {
    public static void main(String[] args) {
        MyLinkedList<String> list = new MyLinkedList<>();

        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        list.add("Date");

        System.out.print("Initial list: ");
        list.printList();

        System.out.println("Search Banana: " + list.search("Banana"));
        System.out.println("Search Orange: " + list.search("Orange"));

        list.remove("Banana");
        System.out.print("After removing Banana: ");
        list.printList();

        list.remove("Apple");
        System.out.print("After removing Apple: ");
        list.printList();
    }
}
