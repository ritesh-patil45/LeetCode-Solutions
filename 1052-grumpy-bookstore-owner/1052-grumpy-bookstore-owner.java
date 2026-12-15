class Solution {
    public int maxSatisfied(int[] c, int[] g, int min) {
        int n = c.length;
        int s = 0;
        int i = 0;
        int j = min-1;
        int a = i;
        int b = j;
        for(int x=i ; x<=j ; x++){
            if(g[x] == 1){
                s += c[x];
            }
        }
        int max = s;
        while(j < n-1){
            i++;
            j++;
            if(j < n && g[j] == 1){
                s += c[j];
            }
            if(i < n && g[i-1] == 1){
                s -= c[i-1];
            }
            if(s > max){
                max = s;
                a = i;
                b = j;
            }
        }
        for(int x=a ; x<=b ; x++){
            if(g[x] == 1){
                g[x] = 0;
            }
        }
        max = 0;
        for(i=0 ; i<n ; i++){
            if(g[i] == 0) max += c[i];
        }
        return max;
    }
}