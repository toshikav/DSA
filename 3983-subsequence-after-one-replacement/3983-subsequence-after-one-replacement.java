class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        if (s.length() > t.length()){
            return false;
        }
        int prefix[] = new int[s.length() + 1];
        int suffix[] = new int[s.length() + 1];

        Arrays.fill(prefix, t.length() + 1);
        Arrays.fill(suffix, -1);

        prefix[0] = 0;

        for (int i=0, j=0; i<t.length() && j < s.length(); i++){
            if (t.charAt(i) == s.charAt(j)){
                prefix[++j] = i+1;
            }
        }

        suffix[s.length()] = t.length();

        for (int i=t.length() - 1, j = s.length(); i >= 0 && j > 0; i--){
            if (t.charAt(i) == s.charAt(j-1)){
                suffix[--j] = i;
            }
        }

        for (int i=0; i<s.length(); i++){
            if (suffix[i+1] > prefix[i]){
                return true;
            }
        }
        return false;
    }
}