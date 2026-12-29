class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() <1){
            return false;
        }else if(s.length() != t.length()){
            return false;
        }else{
            char[] cs = s.toCharArray();
            char[] ts = t.toCharArray();
            Arrays.sort(cs);
            Arrays.sort(ts);
            int start = 0;
           while(start < cs.length){
            if(cs[start] != ts[start]){
                return false;
                
            }
            start++;

           }
        }
        return true;
    }}


