class Solution {
    public class triplate implements Comparable<triplate> {
        int dis;
        int x;
        int y;
    triplate(int dis, int x, int y) {
        this.dis = dis;
        this.x = x;
        this.y = y;
    }
    public int compareTo(triplate t) {
        return Integer.compare(this.dis, t.dis);
    }
    }
    public int[][] kClosest(int[][] arr, int k) {
        int n = arr.length;
        PriorityQueue<triplate> pq = new PriorityQueue<>(Collections.reverseOrder());
        int[][] ans = new int[k][2]; 
        for(int i=0 ; i<n ; i++){
            int dis = 0;
            int x = arr[i][0];
            int y = arr[i][1];
            pq.add(new triplate(x * x + y * y, x, y));
            if(pq.size() > k) pq.remove();
        }
        for(int i=0 ; i<k ; i++){
            triplate t = pq.remove();
            ans[i][0] = t.x;
            ans[i][1] = t.y;
        }
        return ans;
    }
}