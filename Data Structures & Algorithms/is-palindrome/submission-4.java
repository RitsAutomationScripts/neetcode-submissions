class Solution {
    public boolean isPalindrome(String s) {
        
        String newString ="";
        for(char c :s.toLowerCase().toCharArray()){
            if(Character.isLetterOrDigit(c) && c != ' '){
                    newString += c;
            }

        }
        if(s.length() == 1){
            return true;
        }
        int left = 0;
        int right = newString.length() -1;
        while(left< right){
            if( newString.charAt(left) != newString.charAt(right)){
                    return false;
            }
            left++;
            right--;
        }
        return true;
        
    }
}
