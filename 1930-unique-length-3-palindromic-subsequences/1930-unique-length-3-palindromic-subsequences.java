class Solution {
    public int countPalindromicSubsequence(String s) {
        int n = s.length();
        HashMap<Character,Integer> first = new HashMap<>();
        HashMap<Character,Integer> last = new HashMap<>();
        for(int i=0 ; i<n ; i++){
            if(!first.containsKey(s.charAt(i))){
                first.put(s.charAt(i), i);
            }
            last.put(s.charAt(i), i);
        }
        int count = 0;
        for(char i='a' ; i<='z' ; i++){
            if(first.containsKey(i)){
                if(first.get(i) == last.get(i)){
                    continue;
                }
                else{
                    int x = first.get(i) + 1;
                    int y = last.get(i) - 1;
                    HashSet<Character> set = new HashSet<>();
                    for(int j=x ; j<=y ; j++){
                        set.add(s.charAt(j));
                    }
                    count += set.size();
                }
            }
        }
        return count;
    }
}