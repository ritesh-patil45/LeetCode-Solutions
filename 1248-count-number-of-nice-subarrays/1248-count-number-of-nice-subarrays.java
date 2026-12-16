class Solution {
    public int numberOfSubarrays(int[] arr, int k) {
        int i = 0;
        int j = 0;
        int a = 0;
        int b = 0;
        int n = arr.length;
        int sum = 0;
        while(i < n && arr[i] % 2 != 1){
            i++;
        }
        int step = 0;
        while(j < n && step != k){
            if(arr[j] % 2 == 1) step++;
            j++;
        }
        if(step < k) return 0;
        j--;
        while(i < n && j < n){
            a = i-1;
            b = j+1;
            while(a >= 0 && arr[a] % 2 == 0){
                a--;
            }
            while(b < n && arr[b] % 2 == 0){
                b++;
            }
            int count = (i-a) * (b-j);
            sum += count;
            i++;
            j++;
            while(i < n && arr[i] % 2 != 1){
                i++;
            }
            while(j < n && arr[j] % 2 != 1){
                j++;
            }
        }
        return sum;
    }
}