import java.util.Arrays;

class Solution {
    public static void main(String[] args){
        int[] nums={1,2,3,4,5,6,7};
        int[] arr= new int[nums.length];
        int j=1;
        int k=3;
        while(j<=k){
        for(int i=0;i<nums.length;i++){
            arr[0]=nums[nums.length-1];
        }
        for(int i=0;i<nums.length-1;i++){
            arr[i+1]=nums[i];
        }
        
        
        for(int i=0;i<arr.length;i++){
            nums[i]=arr[i];
        }
        j++;
    }
        
        System.out.print(Arrays.toString(nums));
        
    }
}