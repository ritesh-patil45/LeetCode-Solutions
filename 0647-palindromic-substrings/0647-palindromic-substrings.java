class Solution {
    public int countSubstrings(String s) {
        int n = s.length();
        int count = 0;
        for(int i=0 ; i<n ; i++){
            count += check(s, i, i+1); //even
            count += check(s, i, i);   //odd
        }
        return count;
    }
    int check(String s, int i, int j){
        int count = 0;
        while(i >= 0 && j < s.length()){
            if(s.charAt(i) != s.charAt(j)){
                return count;
            }
            count++;
            i--;
            j++;
        }
        return count;
    }
}