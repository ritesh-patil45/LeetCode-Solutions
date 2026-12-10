class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int one = 0;
        int zero = 0;
        for(int i=0 ; i<students.length ; i++){
            if(students[i] == 0) zero++;
            else one++;
        }
        int i = 0;
        while(one != 0 || zero != 0){
            if(sandwiches[i] == 0){
                if(zero == 0) break;
                zero--;
            }
            else{
                if(one == 0) break;
                one--;
            }
            i++;
        }
        return students.length - i;
    }
}