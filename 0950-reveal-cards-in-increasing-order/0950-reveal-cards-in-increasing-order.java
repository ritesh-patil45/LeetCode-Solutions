class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        int n = deck.length;
        Arrays.sort(deck);
        int[] ans = new int[n];
        Queue<Integer> que = new LinkedList<>();
        for(int i=0 ; i<n ; i++){
            que.add(i);
        }

        int i = 0;
        while(!que.isEmpty()){
            ans[que.remove()] = deck[i++];
            if(!que.isEmpty()){                
                que.add(que.remove());
            }
        }
        return ans;
    }
}