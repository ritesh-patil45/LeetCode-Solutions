class Solution {
    public int minSubArrayLen(int target, int[] arr) {
        int n = arr.length;
        int minL = Integer.MAX_VALUE;
        int sum = 0;
        int i = 0;
        int j = 0;
        while(j < n && sum < target){
            sum += arr[j];
            j++;
        }
        j--;
        while(i < n && j < n){
            int len = j-i+1;
            if(sum >= target) minL = Math.min(len, minL);
            sum -= arr[i];
            i++;
            j++;
            while(j < n && sum < target){
                sum += arr[j];
                j++;
            }
            j--;
        }
        if(minL == Integer.MAX_VALUE) return 0;
        return minL;
    }
}