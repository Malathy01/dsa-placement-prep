import java.util.HashSet;

public class longest_Consecutives {
    public static void main(String[] args) {
        int[] arr={100,200,5,4,3,2,1};
        HashSet<Integer>s=new HashSet<>();
        for(int i=0;i<arr.length;i++){
            s.add(arr[i]);
        }
        int max=0;
        for(int i=0;i<arr.length;i++){
            if(!s.contains(arr[i]-1)){
                int current=arr[i];
                int len=1;
                while(s.contains(current+1)){
                    current++;
                    len++;
                }
            
            max=Math.max(max,len);
            }
        }
        System.out.println(max);
    }
}
