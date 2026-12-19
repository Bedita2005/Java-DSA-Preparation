import java.util.*;

public class SortByFrequency {
    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 5, 4, 3};

        Map<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        List<Integer> list = new ArrayList<>();

        for (int num : arr) {
            if (list.contains(num)) {
                continue;
            }
            list.add(num);
        }

        list.sort((a, b) -> map.get(b) - map.get(a));

        for (int num : list) {
            for (int i = 0; i < map.get(num); i++) {
                System.out.print(num + " ");
            }
        }
    }
}
