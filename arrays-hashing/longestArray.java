import java.util.HashMap;

public class longestArray {
    public static void main(String[] args) {
        int[] arr={1,2,1,3,4};
        int j=0;
        int max=0;
        HashMap<Integer,Integer>x=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            x.put(arr[i],x.getOrDefault(arr[i],0)+1);
            while(x.size()>2){
                 x.put(arr[i],x.get(arr[i])-1);
                if(x.get(arr[i])==0){
                x.remove(arr[i]);
            }
            j++;
        }
        int len=i-j+1;
        max=Math.max(len,max);
        }
        System.out.println(max);
    }
}
