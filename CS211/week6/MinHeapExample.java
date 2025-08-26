package CS211.week6;

import java.util.ArrayList;

public class MinHeapExample {
    private ArrayList<Integer> heap;

    public MinHeapExample() {
        heap = new ArrayList<>();
    }

    // Add a new element
    public void add(int val) {
        heap.add(val);                 // add at the end
        bubbleUp(heap.size() - 1);     // restore heap property
    }

    // Peek at the minimum element
    public int peek() {
        if (heap.isEmpty()) throw new IllegalStateException("Heap is empty");
        return heap.get(0);            // root element
    }

    // Remove and return the minimum element
    public int remove() {
        if (heap.isEmpty()) throw new IllegalStateException("Heap is empty");
        int root = heap.get(0);
        int last = heap.remove(heap.size() - 1); // remove last element
        if (!heap.isEmpty()) {
            heap.set(0, last);        // move last element to root
            bubbleDown(0);             // restore heap property
        }
        return root;
    }

    // Helper: bubble up
    private void bubbleUp(int index) {
        int parent = (index - 1) / 2;
        while (index > 0 && heap.get(index) < heap.get(parent)) {
            swap(index, parent);
            index = parent;
            parent = (index - 1) / 2;
        }
    }

    // Helper: bubble down
    private void bubbleDown(int index) {
        int left, right, smallest, size = heap.size();
        while (true) {
            left = 2 * index + 1;
            right = 2 * index + 2;
            smallest = index;

            if (left < size && heap.get(left) < heap.get(smallest))
                smallest = left;
            if (right < size && heap.get(right) < heap.get(smallest))
                smallest = right;

            if (smallest != index) {
                swap(index, smallest);
                index = smallest;
            } else break;
        }
    }

    // Helper: swap elements
    private void swap(int i, int j) {
        int temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    // Demo
    public static void main(String[] args) {
        MinHeapExample heap = new MinHeapExample();
        heap.add(10);
        heap.add(5);
        heap.add(20);
        heap.add(3);

        System.out.println("Peek: " + heap.peek());       // 3
        System.out.println("Remove: " + heap.remove());  // 3
        System.out.println("Peek after remove: " + heap.peek()); // 5
    }
}
