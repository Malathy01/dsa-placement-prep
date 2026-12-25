import java.util.*;

public class topKFrequents {
    public static void main(String[] args) {
        topKFrequents sol = new topKFrequents();
        int[] nums = {1, 1, 1, 2, 2, 3};
        int k = 2;
        
        int[] result = sol.topKFrequent(nums, k);
        System.out.println(Arrays.toString(result));
    }

    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> x = new HashMap<>();
        //ArrayList<Integer>l=new ArrayList<>();
        int max = 0;
        for (int i = 0; i < nums.length; i++) {
            x.merge(nums[i], 1, Integer::sum);
        }
        int[] a = new int[nums.length];
        for (int i = 0; i < a.length; i++) {
            a[i] = x.get(nums[i]);
        }
        Arrays.sort(a);
        int l = 0;
        int r = a[a.length - 1];
        for (int i = 0; i < a.length; i++) {
            while (l < r) {
                int temp = a[l];
                a[l] = a[r];
                a[r] = temp;
            
            l++;
            r--;
            }
        }
        int[] ans = new int[2];
        for (int i = 0; i <k; i++) {
            ans[i] = a[i];
        }
        return ans;
        //for(int k:x.values()){
        //max=Math.max(k,max);
        //}
    }
}
