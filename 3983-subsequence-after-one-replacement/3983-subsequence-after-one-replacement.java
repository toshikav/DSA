class Solution {
    public boolean canMakeSubsequence(String s, String t) {
       int a = 0;
       int b = 0;

       for (char c : t.toCharArray()){
        if (a < s.length() && c == s.charAt(a)){
            a++;
        }
        a = Math.max(a, b+1);
        
        if (b < s.length() && c == s.charAt(b)){
            b++;
        }
        if (a == s.length()){
            return true;
        }
       }
       return false;
    }
}