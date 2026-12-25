import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class TwoSumOptimal {
    public static void main(String[] args) {
        int[] arr = {0, 2, 7, 9, 11, 15};
        int target = 9;
        System.out.println(Arrays.toString(twoSumOptimal(arr, target)));
    }

    public static int[] twoSumOptimal(int[] arr, int target) {
        HashMap<Integer,Integer> map = new HashMap<>();
        ArrayList<Integer> x = new ArrayList<>();

        for (int i=0;i<arr.length;i++){
                 
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
            int need=target-arr[i];
            if(map.containsKey(need)){
                x.add(arr[i]);
                x.add(need);
                map.remove(arr[i]);
            }  
        }

        if (x.isEmpty()) {
            return new int[]{-1};
        }

        int[] f = new int[x.size()];
        for (int i = 0; i < x.size(); i++) {
            f[i] = x.get(i);
        }
        return f;
    }
}
