class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> sm = new HashMap<>();
        HashMap<Character,Integer> tm = new HashMap<>();
        int n = s.length();
        int m = t.length();
        if(n != m) return false;
        for(int i=0 ; i<n ; i++){
            char c = s.charAt(i);
            if(sm.containsKey(c)){
                int freq = sm.get(c);
                sm.put(c, freq+1);
            }
            else{
                sm.put(c, 1);
            }
        }
        for(int i=0 ; i<n ; i++){
            char c = t.charAt(i);
            if(tm.containsKey(c)){
                int freq = tm.get(c);
                tm.put(c, freq+1);
            }
            else{
                tm.put(c, 1);
            }
        }
        for(char key : sm.keySet()){
            int a = sm.get(key);
            if(!tm.containsKey(key)) return false;
            int b = tm.get(key);
            if(a != b) return false;
        }
        return true;
    }
}