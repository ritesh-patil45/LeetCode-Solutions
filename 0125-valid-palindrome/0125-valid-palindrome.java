class Solution {
    public boolean isPalindrome(String s) {
        int n = s.length();
        int i = 0;
        int j = n-1;
        while(i <= j){
            char left = s.charAt(i);
            char right = s.charAt(j);
            if(!Character.isLetterOrDigit(left)){
                i++;
            }
            else if(!Character.isLetterOrDigit(right)){
                j--;
            }
            else{
                left = Character.toLowerCase(left);
                right = Character.toLowerCase(right);
                if(left != right){
                    return false;
                }
                i++;
                j--;
            }
        }
        return true;
    }
}