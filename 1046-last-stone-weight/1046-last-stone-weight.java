class Solution {
    public int lastStoneWeight(int[] arr) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        int n = arr.length;
        for(int i=0 ; i<n ; i++){
            pq.add(arr[i]);
        }
        while(pq.size() > 1){
            int a = pq.remove();
            int b = pq.remove();
            if(a == b){
                continue;
            }
            int c = a - b;
            pq.add(c);
        }
        if(pq.size() == 1) return pq.peek();
        return 0;
    }
}