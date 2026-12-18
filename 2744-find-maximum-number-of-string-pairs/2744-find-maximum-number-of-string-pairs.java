class Solution {
    public int maximumNumberOfStringPairs(String[] words) {
        int n = words.length;
        HashSet<String> set = new HashSet<>();
        int count = 0;
        for(int i=0 ; i<n ; i++){
            String s = words[i];
            String r = new StringBuilder(s).reverse().toString();
            if(set.contains(r)){
                count++;
                continue;
            }
            set.add(s);
        }
        return count;
    }
}