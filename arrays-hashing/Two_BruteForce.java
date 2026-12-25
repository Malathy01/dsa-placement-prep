
import java.util.ArrayList;
import java.util.Arrays;
public class Two_BruteForce{
    public static void main(String[] args){
        int[] arr={0,2,7,9,11,15};
        int target=9;
        System.out.println(Arrays.toString(twoSum(arr,target)));

    }
    public static int[] twoSum(int arr[],int target){
        ArrayList<Integer> x=new ArrayList<>();
        Arrays.sort(arr);
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==target){
                    if(!x.contains(arr[i])){
                        x.add(arr[i]);
                        x.add(arr[j]);
                        
                    }
                    break;
                    }
                }
            } 
        
        if(x.isEmpty()){
            return new int[]{-1};
        }
        int [] f= new int[x.size()];
        for(int i=0;i<x.size();i++){
            f[i]=x.get(i);

        }
        return f;


    }

}