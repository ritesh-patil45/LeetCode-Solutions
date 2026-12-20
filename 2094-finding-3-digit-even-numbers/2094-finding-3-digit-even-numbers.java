class Solution {
    public int[] findEvenNumbers(int[] arr) {
        int n = arr.length;
        ArrayList<Integer> list = new ArrayList<>();
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0 ; i<n ; i++){
            if(map.containsKey(arr[i])){
                int freq = map.get(arr[i]);
                map.put(arr[i],freq+1);
            }
            else map.put(arr[i],1);
        }
        for(int i=100 ; i<=999 ; i+=2){
            int x = i;
            int c = x % 10;
            x = x/10;
            int b = x % 10;
            x = x/10;
            int a = x;
            if(map.containsKey(a)){
                int aFreq = map.get(a);
                map.put(a, aFreq-1);
                if(map.containsKey(b) && map.get(b) > 0){
                    int bFreq = map.get(b);
                    map.put(b, bFreq-1);
                    if(map.containsKey(c) && map.get(c) > 0){
                        list.add(i);
                    }
                    map.put(b, bFreq);
                }
                map.put(a, aFreq);
            }
        }
        int[] ans = new int[list.size()];
        for(int i = 0; i < list.size(); i++) {
            ans[i] = list.get(i);   
        }
        return ans;
    }
}