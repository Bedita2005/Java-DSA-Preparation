import java.util.PriorityQueue;
import java.util.Collections;

public class PriorityQueueExample {
    public static void main(String[] args) {

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        minHeap.add(40);
        minHeap.add(10);
        minHeap.add(30);
        minHeap.add(20);

        System.out.println("Min Heap: " + minHeap);

        System.out.println("Smallest Element: " + minHeap.peek());

        System.out.println("Removed: " + minHeap.poll());

        System.out.println("After Removal: " + minHeap);

        PriorityQueue<Integer> maxHeap =
                new PriorityQueue<>(Collections.reverseOrder());

        maxHeap.add(40);
        maxHeap.add(10);
        maxHeap.add(30);
        maxHeap.add(20);

        System.out.println("Largest Element: " + maxHeap.peek());

        System.out.println("Max Heap Removal: " + maxHeap.poll());
    }
}
