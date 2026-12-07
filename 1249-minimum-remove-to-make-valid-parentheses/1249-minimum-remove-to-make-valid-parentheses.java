class Solution {
    public String minRemoveToMakeValid(String s) {
        int n = s.length();
        int i = 0;
        Stack<Integer> st = new Stack<>();
        char[] arr = s.toCharArray();
        StringBuilder sb = new StringBuilder();
        while(i < n){
            char ch = arr[i];
            if(ch == '('){
                st.push(i);
                i++;
            }
            else if(!st.isEmpty() && ch == ')'){
                st.pop();
                i++;
            }
            else if(ch == ')'){
                arr[i] = '#';
                i++;
            }
            else{
                i++;
            }
        }
        while(!st.isEmpty()){
            arr[st.pop()] = '#';
        }
        for(i=0 ; i<n ; i++){
            if(arr[i] == '#') continue;
            sb.append(arr[i]);
        }
        return sb.toString();
    }
}