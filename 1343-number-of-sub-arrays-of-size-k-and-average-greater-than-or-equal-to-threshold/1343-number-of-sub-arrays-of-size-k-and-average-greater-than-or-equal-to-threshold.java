class Solution {
    public int numOfSubarrays(int[] arr, int k, int t) {
        int n = arr.length;
        int sum = 0;
        int count = 0;
        for(int i=0 ; i<k ; i++){
            sum += arr[i];
        }
        if((sum/k) >= t){
            count++;
        }
        int i = 1;
        int j = k;
        while(j < n){
            sum = sum - arr[i-1] + arr[j];
            if((sum/k) >= t){
                count++;
            }
            i++;
            j++;
        }
        return count;
    }
}