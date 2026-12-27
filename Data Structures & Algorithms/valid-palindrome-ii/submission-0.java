class Solution {
    public boolean validPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while (l < r) {
            if( s.charAt(l) != s.charAt(r) ) {
                return isPal( s.substring(0,l) + s.substring(l + 1)) 
                || isPal(s.substring(0,r) + s.substring(r+1));
            }
            l++;
            r--;
        }
        return true;
    }
    private boolean isPal(String s) {
        int f = 0, r = s.length() - 1;
        while (f < r) {
            if (s.charAt(f) != s.charAt(r) ) {
                    return false;
                }
            f++;
            r--;
        }
        return true;
    }
}