class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int maxLength =0;
        int start = 0;
        Set<Character> set = new HashSet<>();

        for(int right = 0;right< s.length(); right++){
            char ch = s.charAt(right); // a
            while(set.contains(ch)){
                set.remove(s.charAt(left));
                left++;
            }
            set.add(ch);

            if(( right -left +1) > maxLength){
                maxLength = right - left +1;
            }
        }
    return maxLength;
    }
}
