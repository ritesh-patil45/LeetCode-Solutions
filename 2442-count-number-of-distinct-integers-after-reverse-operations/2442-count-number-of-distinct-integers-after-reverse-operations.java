class Solution {
    public int countDistinctIntegers(int[] arr) {
        HashSet<Integer> set = new HashSet<>();
        for(int i=0 ; i<arr.length ; i++){
            int a = arr[i];
            int b = 0;
            while(a != 0){
                int div = a % 10;
                b = (b*10) + div;
                a = a / 10;
            }
            set.add(arr[i]);
            set.add(b);
        }
        return set.size();
    }
}