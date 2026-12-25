public class whiles {
    public static void main(String[] args){
        int[] arr={1,1,0,0,0,1,1,1};
        int c=0;
       
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
            if(arr[i]==0){
                continue;
            }
            else if(arr[i]==1&&arr[j]==1){
                c=j-i+1;  
            }
        }
    }
     System.out.println(c);

}
}
