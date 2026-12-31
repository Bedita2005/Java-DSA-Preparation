import java.util.HashMap;
import java.util.Map;

public class HashMapExample {
    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Rahul");
        students.put(102, "Priya");
        students.put(103, "Amit");

        System.out.println("Student Map: " + students);

        System.out.println("Student 101: " + students.get(101));

        System.out.println("Contains Key 102: " + students.containsKey(102));

        System.out.println("Contains Value Amit: " + students.containsValue("Amit"));

        students.put(102, "Sneha");

        System.out.println("After Updating: " + students);

        students.remove(103);

        System.out.println("After Removal: " + students);

        System.out.println("Keys: " + students.keySet());

        System.out.println("Values: " + students.values());

        System.out.println("Iterating Map:");

        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
