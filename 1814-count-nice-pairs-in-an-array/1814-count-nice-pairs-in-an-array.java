class Solution {
    public int countNicePairs(int[] arr) {
        int MOD = 1_000_000_007;
        int n = arr.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        int[] ans = new int[n];
        for(int i=0 ; i<n ; i++){
            int a = arr[i];
            int rev = 0;
            while(a != 0){
                rev = (rev * 10) + (a % 10);
                a = a/10;
            }
            ans[i] = arr[i] - rev; 
        }
        long count = 0;
        for(int i=0 ; i<n ; i++){
            if(map.containsKey(ans[i])){
                int freq = map.get(ans[i]);
                count += freq ;
                map.put(ans[i], freq+1);
            }
            else{
                map.put(ans[i], 1);
            }
        }
        return (int)(count % MOD);
    }
}