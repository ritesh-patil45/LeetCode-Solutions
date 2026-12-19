class Solution {
    public int[] twoSum(int[] arr, int target) {
        int[] ans = new int[2];
        ans[0] = -1;
        ans[1] = -1;
        HashMap<Integer,Integer> map = new HashMap<>();
        int n = arr.length;
        for(int i=0 ; i<n ; i++){
            int rem = target - arr[i];
            if(map.containsKey(rem)){
                ans[0] = i;
                int a = map.get(rem);
                ans[1] = a;
                break;
            }
            map.put(arr[i], i);
        }
        return ans;
    }
}