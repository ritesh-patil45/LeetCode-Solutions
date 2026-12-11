class Solution {
    public String predictPartyVictory(String senate) {
        Queue<Integer> r = new LinkedList<>();
        Queue<Integer> d = new LinkedList<>();
        int n = senate.length();
        int i = 0;
        while(i < n){
            if(senate.charAt(i) == 'R'){
                r.add(i);
            }
            else{
                d.add(i);
            }
            i++;
        }
        while(!r.isEmpty() && !d.isEmpty()){
            if(r.peek() < d.peek()){
                r.add(n++);
            }
            else{
                d.add(n++);
            }
            r.remove();
            d.remove();
        }
        if(r.isEmpty()) return "Dire";
        return "Radiant";
    }
}