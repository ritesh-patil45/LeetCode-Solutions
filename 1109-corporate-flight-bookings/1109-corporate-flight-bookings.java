class Solution {
    public int[] corpFlightBookings(int[][] book, int n) {
        int[] ans = new int[n];
        for(int i=0 ; i<book.length ; i++){
            for(int j=book[i][0]-1 ; j<=book[i][1]-1 ; j++){
                ans[j] += book[i][2];
            }
        }
        return ans;
    }
}