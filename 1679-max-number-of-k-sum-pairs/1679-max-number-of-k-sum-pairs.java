class Solution {
    public int maxOperations(int[] arr, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int n = arr.length;
        for(int i=0 ; i<n ; i++){
            if(map.containsKey(arr[i])){
                int freq = map.get(arr[i]);
                map.put(arr[i], freq+1);
            }
            else{
                map.put(arr[i], 1);
            }
        }
        int count = 0;
        for(int i=0 ; i<n ; i++){
            if(map.containsKey(arr[i]) && map.get(arr[i]) > 0){
                int fr = map.get(arr[i]);
                map.put(arr[i],fr-1);
            }
            else{
                continue;
            }
            if(map.containsKey(k - arr[i])){
                if(map.get(k - arr[i]) > 0){
                    int f = map.get(k - arr[i]);
                    map.put(k - arr[i], f-1);
                    if(f == 1) map.remove(k - arr[i]);
                    count++;
                }
            }
            else{
                int fr = map.get(arr[i]);
                map.put(arr[i],fr+1);
            }
        }
        return count;
    }
}