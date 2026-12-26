class Solution {
    public boolean isPalindrome(String s) {
        String str = "";
        
        int pos = 0;
        while (pos < s.length()) {
            char ch = s.charAt(pos);
            if((ch >= 'a' && ch <= 'z') || (ch >='A' && ch <= 'Z') || (ch >= '0' && ch <= '9')) {
                str += Character.toLowerCase(ch);
            }
            pos++;
        }

        int left = 0;
        int right = str.length() - 1;

        while(left < right) {
            if(str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}