class Solution {
    public int[] answerQueries(int[] arr, int[] que) {
        int n = arr.length;
        int[] pre = new int[n];
        int[] ans = new int[que.length];
        Arrays.sort(arr);
        pre[0] = arr[0];
        for(int x=1 ; x<n ; x++){
            pre[x] = pre[x-1] + arr[x];
        }
        for(int i=0 ; i<que.length ; i++){
            int low = 0;
            int high = n;
            while(low < high){
                int mid = low + (high - low)/2;
                if(que[i] < pre[mid]){
                    high = mid;
                }
                else{
                    low = mid+1;;
                }
            }
            ans[i] = low;
        }
        return ans;
    }
}