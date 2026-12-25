import java.util.HashMap;
import java.util.ArrayList;
import java.util.Arrays;
public class OPtimal_duplicates_in_array{
    public static void main(String[] args){
        int[] arr1 = {1, 2, 2, 3, 8};
        int[] arr2 = {2, 3, 5, 8, 8};

        int[] result = findCommonHashMap(arr1, arr2);

        // Prints [2, 3, 8]
        System.out.println(Arrays.toString(result));
    }
    public static int[] findCommonHashMap(int[] arr1,int[] arr2){
        ArrayList<Integer> list=new ArrayList<>();
        HashMap<Integer,Integer> x=new HashMap<>();
        //for(int i=0;i<arr1.length;i++)int num = arr1[i];{//here you can also do the for loop like for(int i=0;i<arr1.length;i++){int num=arr1[i];}
        for(int num:arr1){
            x.put(num,x.getOrDefault(num,0)+1);
        }
        for(int nums:arr2){//for(int i=0;i<arr2.length;i++){int nums = arr2[i];
            if(x.containsKey(nums)){
                list.add(nums);
                x.remove(nums);
            }
        }
        if(list.isEmpty()){
            return new int[]{-1};
        }
        int[] f=new int[list.size()];
        for(int i=0;i<list.size();i++){
            f[i]=list.get(i);
        }
        return f;
    }
}