class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> q = new LinkedList<>();
        Stack<Integer> st = new Stack<>();
        int n = students.length;
        for(int i=0 ; i<n ; i++){
            q.add(students[i]);
        }
        for(int i=n-1 ; i>=0 ; i--){
            st.push(sandwiches[i]);
        }
        int count = 0;
        while(!q.isEmpty() && count <= students.length){
            if(st.peek() == q.peek()){
                st.pop();
                q.remove();
                count = 0;
            }
            else{
                q.add(q.remove());
                count++;
            }
        }
        int ans = 0;
        while(!st.isEmpty()){
            ans++;
            st.pop();
        }
        return ans;
    }
}