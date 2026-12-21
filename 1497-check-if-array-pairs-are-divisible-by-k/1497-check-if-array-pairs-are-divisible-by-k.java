class Solution {
    public boolean canArrange(int[] arr, int k) {
        int n = arr.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0 ; i<n ; i++){
            int rem = arr[i] % k;
            if(rem < 0) rem = rem + k;

            if(map.containsKey(rem)){
                int freq = map.get(rem);
                map.put(rem, freq+1);
            }
            else{
                map.put(rem, 1);
            }
        }
        if(map.containsKey(0)){
            if(map.get(0) % 2 != 0) return false;
            map.remove(0);
        }
        if(k % 2 == 0 && map.containsKey(k/2)){
            if(map.get(k/2) % 2 != 0) return false;
            map.remove(k/2);
        }
        for(int key : map.keySet()){
            int a = map.get(key);
            int b = -1;
            if(map.containsKey(k - key)){
                b = map.get(k - key);
            }
            if(a != b){
                return false;
            }
        }
        return true;
    }
}