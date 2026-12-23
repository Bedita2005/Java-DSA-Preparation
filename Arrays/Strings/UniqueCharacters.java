import java.util.HashSet;

public class UniqueCharacters {
    public static void main(String[] args) {
        String str = "abcdef";

        HashSet<Character> set = new HashSet<>();
        boolean unique = true;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (set.contains(ch)) {
                unique = false;
                break;
            }

            set.add(ch);
        }

        if (unique) {
            System.out.println("All characters are unique");
        } else {
            System.out.println("Duplicate characters found");
        }
    }
}
