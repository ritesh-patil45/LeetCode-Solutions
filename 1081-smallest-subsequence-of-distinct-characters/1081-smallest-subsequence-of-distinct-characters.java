class Solution {
    public String smallestSubsequence(String s) {
        int n = s.length();
        int[] index = new int[26];
        boolean[] visited = new boolean[26];
        for(int i=0 ; i<n ; i++){
            index[s.charAt(i) - 'a'] = i;
        }
        StringBuilder sb =  new StringBuilder();
        for(int i=0 ; i<n ; i++){
            char ch = s.charAt(i);
            if(visited[ch - 'a'] == true){
                continue;
            }
            while(!sb.isEmpty() && sb.charAt(sb.length()-1) > ch && index[sb.charAt(sb.length()-1) - 'a'] > i){
                visited[sb.charAt(sb.length()-1) - 'a'] = false;
                sb.deleteCharAt(sb.length()-1);
            }
            sb.append(ch);
            visited[ch - 'a'] = true;
        }
        return sb.toString();
    }
}