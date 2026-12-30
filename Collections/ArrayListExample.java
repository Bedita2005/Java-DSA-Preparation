import java.util.ArrayList;

public class ArrayListExample {
    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Rahul");
        names.add("Priya");
        names.add("Amit");
        names.add("Sneha");

        System.out.println("Names: " + names);

        System.out.println("First Name: " + names.get(0));

        System.out.println("Size: " + names.size());

        names.remove("Amit");

        System.out.println("After Removal: " + names);

        System.out.println("Contains Rahul: " + names.contains("Rahul"));
    }
}
