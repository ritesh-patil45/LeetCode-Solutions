class Solution {
    public int longestSubarray(int[] arr) {
        int n = arr.length;
        int i = 0;
        int j = 0;
        int maxL = 0;
        int len = 0;
        while(i < n && j < n){
            j = i;
            int zero = 0;
            while(j < n){
                if(arr[j] == 0) zero++;
                if(zero == 2) break;
                j++;
            }
            len = j-i-1;
            maxL = Math.max(len, maxL);
            while(i < n && arr[i] != 0){
                i++;
            }
            i++;
        }
        len = j-i-1;
        maxL = Math.max(len, maxL);
        return maxL;
    }
}