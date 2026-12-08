class Solution {
    int validate(String s, int l, int r){
        while(l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)){
            r++;
            l--;
        }
        return r-l-1;
    }
    public String longestPalindrome(String s) {
        int n = s.length();
        int start = 0;
        int end = 0;
        for(int i=0 ; i<n ; i++){
            int odd = validate(s, i, i);
            int even = validate(s, i, i+1);
            int len = Math.max(odd, even);
            if(len > (end - start)){
                start = i - ((len-1) / 2);
                end = i + (len/2);
            }
        }
        return s.substring(start, end+1);
    }
}