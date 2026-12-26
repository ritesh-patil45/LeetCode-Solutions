class Solution {
    public class Pair implements Comparable<Pair>{
        int ele;
        int diff;
        Pair(int ele, int diff){
            this.ele = ele;
            this.diff = diff;
        }
        public int compareTo(Pair p){
            if (this.diff != p.diff) return this.diff - p.diff;
            return this.ele - p.ele;
        }
    }
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int n = arr.length;
        PriorityQueue<Pair> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0 ; i<n ; i++){
            int diff = Math.abs(arr[i] - x);
            pq.add(new Pair(arr[i], diff));
            if(pq.size() > k) pq.remove();
        }
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=0 ; i<k ; i++){
            Pair p = pq.remove();
            ans.add(p.ele);
        }
        Collections.sort(ans);
        return ans;
    }
}