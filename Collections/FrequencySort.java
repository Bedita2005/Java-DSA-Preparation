import java.util.*;

public class FrequencySort {
    public static void main(String[] args) {

        int[] arr = {4, 5, 6, 5, 4, 3, 4};

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        List<Integer> list = new ArrayList<>();

        for (int num : arr) {
            list.add(num);
        }

        Collections.sort(list, (a, b) -> {
            if (!map.get(a).equals(map.get(b))) {
                return map.get(b) - map.get(a);
            }
            return a - b;
        });

        System.out.println("Frequency Sorted Array: " + list);
    }
}
