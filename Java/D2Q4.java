import java.util.LinkedHashMap;
import java.util.Map;

public class D2Q4 {
    public static void main(String[] args) {

        int[] arr = {3, 1, 3, 2, 1, 3, 4};

        LinkedHashMap<Integer, Integer> map =
                new LinkedHashMap<>();

        // Count frequency
        for (int num : arr) {

            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Print frequency
        for (Map.Entry<Integer, Integer> entry
                : map.entrySet()) {

            System.out.println(entry.getKey() + " -> "
                    + entry.getValue() + " player(s)");
        }
    }
}
 
