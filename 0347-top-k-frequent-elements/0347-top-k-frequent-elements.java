class Solution {
    public class Pair implements Comparable<Pair>{
        int ele;
        int frq;
        Pair(int ele, int frq){
            this.ele = ele;
            this.frq = frq;
        }
        public int compareTo(Pair p){
            return this.frq - p.frq;
        }
    }
    public int[] topKFrequent(int[] arr, int k) {
        int n = arr.length; 
        HashMap<Integer,Integer> hm = new HashMap<>();
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        for(int i=0 ; i<n ; i++){
            if(hm.containsKey(arr[i])){
                int frq = hm.get(arr[i]);
                hm.put(arr[i], frq+1);
            }
            else{
                hm.put(arr[i], 1);
            }
        }
        for(int key : hm.keySet()){
            int val = hm.get(key);
            pq.add(new Pair(key, val));
            if(pq.size() > k){
                pq.remove();
            }
        }
        int[] ans = new int[k];
        int i = 0;
        while(pq.size() > 0){
            Pair a = pq.remove();
            ans[i] = a.ele;
            i++;
        }
        return ans;
    }
}