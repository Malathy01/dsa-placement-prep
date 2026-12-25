public class consecutive_ones {
    public static void main(String[] args) {
    int[] arr={1,1,0,0,0,1,1,1};
    int c=0;
    int max=0;
    for(int i=0;i<arr.length;i++){
        if(arr[i]==1){
            c++;
            max=Math.max(max,c);
        }
        else{
            c=0;        
        }
        
    }
    System.out.println(max);
    
    }
    
}
