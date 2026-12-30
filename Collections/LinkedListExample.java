import java.util.LinkedList;

public class LinkedListExample {
    public static void main(String[] args) {

        LinkedList<String> fruits = new LinkedList<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");

        System.out.println("Original List: " + fruits);

        fruits.addFirst("Orange");
        fruits.addLast("Grapes");

        System.out.println("After Insertion: " + fruits);

        fruits.removeFirst();
        fruits.removeLast();

        System.out.println("After Deletion: " + fruits);

        System.out.println("First Element: " + fruits.getFirst());
        System.out.println("Last Element: " + fruits.getLast());

        System.out.println("Size: " + fruits.size());
    }
}
