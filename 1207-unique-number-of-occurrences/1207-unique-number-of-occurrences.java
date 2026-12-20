class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int n = arr.length;
        for(int i=0 ; i<n ; i++){
            if(map.containsKey(arr[i])){
                int freq = map.get(arr[i]);
                map.put(arr[i],freq+1);
            }
            else map.put(arr[i],1);
        }
        HashSet<Integer> set = new HashSet<>();
        for(int i : map.keySet()){
            if(set.contains(map.get(i))){
                return false;
            }
            else{
                set.add(map.get(i));
            }
        }
        return true;
    }
}