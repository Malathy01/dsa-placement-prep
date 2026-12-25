public class rotate {
    public static void main(String[] args) {
        int[] nums={1,2,3,4,5,6,7};
        int[] n=new int[nums.length];
        int k=3;
        int j=1;
        //int f=0;
        while(j<=k){
        int f=0;
        for(int i=nums.length-1;i>=0;i--){
            nums[f]=nums[i];
            f++;        
            }
        j++;
        }

        for(int i=0;i<nums.length;i++){
            System.out.print(nums[i]);
        }
        
    }

}
    

