class StockSpanner {
    
    public int[] next(int arr) {
        int n=arr.length;
        int a[]=new int[n];
        for(int i=0;i<n;i++){
        a[i]=0;
        }
        for(int i=n-1;i>=0;i--){
            for(int j=i-1;j>=0;j--){
                if(arr[i]>arr[j]){
                    ans=i-j+1;
                    a[i]=ans;
                }
                else{
                    break;
                }
            }
        }
        return a;

        
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */