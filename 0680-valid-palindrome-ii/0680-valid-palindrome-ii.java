class Solution {
    boolean check(String s, int left, int right){
        while(left <= right){
            if(s.charAt(left) != s.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }
    public boolean validPalindrome(String s) {
        int n = s.length();
        int i = 0;
        int j = n-1;
        while(i <= j){
            char left = s.charAt(i);
            char right = s.charAt(j);
            if(left == right){
                i++;
                j--;
            }
            else{
                return check(s, i+1, j) || check(s, i, j-1);
            }
        }
        return true;
    }
}