class Solution {
    public int maxSatisfied(int[] c, int[] g, int min) {
        int n = c.length;
        int s = 0;
        for(int i=0 ; i<n ; i++){
            if(g[i] == 0){
                s += c[i];
            }
        }
        int maxS = s;
        int i = 0;
        int j = 0;
        while(i < n && j < n){
            while(i < n && g[i] != 1){
                i++;
            }
            j = i;
            int add = 0;
            int count = 0;
            while(j < n && min > count){
                if(g[j] == 1){
                    add += c[j];
                }
                j++;
                count++;
            }
            s += add;
            maxS = Math.max(maxS, s);
            s -= add;
            i++;
        }
        return maxS;
    }
}