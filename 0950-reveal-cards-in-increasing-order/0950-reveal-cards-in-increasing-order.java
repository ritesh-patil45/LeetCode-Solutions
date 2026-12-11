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
            ans[que.remove()] = deck[i];
            i++;
            if(!que.isEmpty()){
                int x = que.peek();
                que.remove();
                que.add(x);
            }
        }
        return ans;
    }
}