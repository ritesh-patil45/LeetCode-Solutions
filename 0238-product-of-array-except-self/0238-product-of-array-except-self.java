class Solution {
    public int[] productExceptSelf(int[] arr) {
        int n = arr.length;
        int[] pre = new int[n];
        int[] post = new int[n];
        int[] ans = new int[n];
        pre[0] = arr[0];
        post[n-1] = arr[n-1];
        for(int i=1 ; i<n ; i++){
            pre[i] = pre[i-1] * arr[i];
        }
        for(int i=n-2 ; i>=0 ; i--){
            post[i] = post[i+1] * arr[i];
        }
        for(int i=0 ; i<n ; i++){
            if(i == 0){
                ans[i] = post[i+1];
                continue;
            }
            if(i == n-1){
                ans[i] = pre[i-1];
                continue;
            }
            ans[i] = pre[i-1] * post[i+1];
        }
        return ans;
    }
}