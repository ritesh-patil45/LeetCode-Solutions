class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int i = 0;
        int j = 0;
        HashSet<Character> set = new HashSet<>();
        int max = 0;
        int count = 0;
        while(i < n && j < n){
            if(set.contains(s.charAt(j))){
                count = j - i;
                max = Math.max(max, count);
                while(i<n && s.charAt(i) != s.charAt(j)){
                    set.remove(s.charAt(i));
                    i++;
                }
                set.remove(s.charAt(i));
                i++;       
            }
            else{
                set.add(s.charAt(j));
                j++;
            }
        }
        count = j - i;
        max = Math.max(max, count);
        return max;
    }
}