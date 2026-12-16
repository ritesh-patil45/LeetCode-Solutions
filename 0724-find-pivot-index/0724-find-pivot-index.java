class Solution {
    public int pivotIndex(int[] arr) {
        int n = arr.length;
        int[] pre = new int[n];
        int[] post = new int[n];
        pre[0] = arr[0];
        post[n-1] = arr[n-1];
        for(int i=1 ; i<n ; i++){
            pre[i] = pre[i-1] + arr[i]; 
        }
        for(int i=n-2 ; i>=0 ; i--){
            post[i] = post[i+1] + arr[i];
        }
        for(int i=0 ; i<n ; i++){
            int l = pre[i] - arr[i];
            int r = post[i] - arr[i];
            if(l == r) return i;
        }
        return -1;
    }
}