import java.util.ArrayList;
import java.util.Arrays;

public class duplicates_in_array{
    public static void main(String[] args){
        int[] arr={1,2,2,3,8,3,2,8};
        System.out.println(Arrays.toString(dub_method(arr)));
    }
    public static int [] dub_method(int[] arr){

        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    if(!list.contains(arr[i])){//check if the element is already in the list to avoid duplicates
                        list.add(arr[i]);

                    }
                    
                break;
            }
                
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