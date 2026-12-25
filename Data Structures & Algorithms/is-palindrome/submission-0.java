class Solution {
    public boolean isPalindrome(String s) {
        int f = 0, r = s.length() - 1;
        while (f < r) {
            while (f < r && !isAlnum(s.charAt(f))) f++;
            while (f < r && !isAlnum(s.charAt(r))) r--;
            if (Character.toLowerCase(s.charAt(f)) != Character.toLowerCase(s.charAt(r))) {
                return false;
            }
            f++;
            r--;
        }
        return true;
    }
    public boolean isAlnum(char c){
        return (c <='z' && c >='a') || (c <='Z' && c >='A') || 
        (c <='9' && c >='0');
    }
}
