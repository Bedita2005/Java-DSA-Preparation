import java.util.HashSet;

public class HashSetExample {
    public static void main(String[] args) {

        HashSet<String> fruits = new HashSet<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.add("Apple");

        System.out.println("Fruits: " + fruits);

        System.out.println("Contains Mango: " + fruits.contains("Mango"));

        fruits.remove("Banana");

        System.out.println("After Removal: " + fruits);

        System.out.println("Size: " + fruits.size());

        System.out.println("Is Empty: " + fruits.isEmpty());

        System.out.println("Iterating HashSet:");

        for (String fruit : fruits) {
            System.out.println(fruit);
        }
    }
}
