import java.util.ArrayList;
import java.util.HashMap;

public class CountTwoSumOptimal {
    public static void main(String[] args) {
        int[] arr = {0, 2, 7, 9, 11, 15};
        int target = 9;
        
        // Prints 4
        System.out.println(twoSumOptimal(arr, target));
    }

    public static int twoSumOptimal(int[] arr, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        ArrayList<Integer> x = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            int need = target - arr[i];

            // Check if partner exists BEFORE adding arr[i]
            if (map.containsKey(need)) {
                x.add(arr[i]);
                x.add(need);
                map.remove(need); // Prevent reusing the partner
            } else {
                map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
            }
        }

        if (x.isEmpty()) {
            return -1;
        }

        // Returns 4 (total elements in pairs)
        return x.size();
    }
}
