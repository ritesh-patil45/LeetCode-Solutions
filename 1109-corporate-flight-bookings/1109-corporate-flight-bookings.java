class Solution {
    public int[] corpFlightBookings(int[][] book, int n) {
        int[] ans = new int[n];
        for(int i=0 ; i<book.length ; i++){
            int a = book[i][0];
            int b = book[i][1];
            int c = book[i][2];
            ans[a-1] += c;
            if(b != n) ans[b] -= c;
        }
        for(int i=1 ; i<n ; i++){
            ans[i] = ans[i-1] + ans[i];
        }
        return ans;
    }
}