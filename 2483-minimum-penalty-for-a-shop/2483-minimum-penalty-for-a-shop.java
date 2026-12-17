class Solution {
    public int bestClosingTime(String cust) {
        int n = cust.length();
        int[] pre = new int[n+1];
        int[] suf = new int[n+1];
        pre[0] = 0;
        for(int i=1 ; i<=n ; i++){
            if(cust.charAt(i-1) == 'N'){
                pre[i] = pre[i-1] + 1;
            }
            else{
                pre[i] = pre[i-1];
            }
        }
        suf[n] = 0;
        for(int i=n-1 ; i>=0 ; i--){
            if(cust.charAt(i) == 'Y'){
                suf[i] = suf[i+1] + 1;
            }
            else{
                suf[i] = suf[i+1];
            }
        }
        int[] finalArr = new int[n+1];
        int min = n+2;
        for(int i=0 ; i<=n ; i++){
            finalArr[i] = pre[i] + suf[i];
            min = Math.min(min, finalArr[i]);
        }
        for(int i=0 ; i<=n ; i++){
            if(min == finalArr[i]) return i;
        }
        return n;
    }
}