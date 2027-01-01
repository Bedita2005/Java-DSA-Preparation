import java.util.Stack;

public class StackExample {
    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        System.out.println("Stack: " + stack);

        System.out.println("Top Element: " + stack.peek());

        System.out.println("Removed Element: " + stack.pop());

        System.out.println("After Pop: " + stack);

        System.out.println("Search 20: " + stack.search(20));

        System.out.println("Is Empty: " + stack.isEmpty());
    }
}
