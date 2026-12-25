import java.util.Arrays;

public class merging {
    public static void main(String[] args) {
        int[] first={1,2,3};
        int[] sec={4,5,6};
        int n=first.length;
        int m=sec.length;
        int k=0;
        int i=0;
        int j=0;
        
        int[] ans=new int[n+m];
        while(i<n||j<m){
            if(i<n){
                ans[k]=first[i];
                i++;
                k++;
            }
            if(j<m){
                ans[k]=sec[j];
                j++;
                k++;
            }
        }

  
        System.out.println(Arrays.toString(ans));
        
    }
}
