import java.util.HashMap;
import java.util.Arrays;

public class TwoSum {
    public static void main(String[] args) {

        int[] arr = {2, 7, 11, 15};
        int target = 9;

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {

            int complement = target - arr[i];

            if (map.containsKey(complement)) {
                System.out.println("Indices: "
                        + map.get(complement) + ", " + i);

                System.out.println("Numbers: "
                        + complement + ", " + arr[i]);

                return;
            }

            map.put(arr[i], i);
        }

        System.out.println("No pair found");
    }
}
