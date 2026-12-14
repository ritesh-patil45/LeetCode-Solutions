class Solution {
    public int longestOnes(int[] arr, int k) {
        int n = arr.length;
        int i = 0;
        int j = 0;
        int c = 0;
        int maxL = 0;
        int len = 0;
        while(i < n && j < n){
           if(arr[j] == 0) c++;
           while(i < n && c > k){
               if(arr[i] == 0) c--;
               i++;
           }
           j++;
           len = j-i;
           maxL = Math.max(len, maxL);
        }
        return maxL;
    }
}