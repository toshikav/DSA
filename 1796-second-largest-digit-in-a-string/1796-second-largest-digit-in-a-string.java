class Solution {
    public int secondHighest(String s) {
       boolean seen = false;

        for (char c : "9876543210".toCharArray()){
            if (s.indexOf(c) >= 0){
                if (seen){
                    return c - '0';
                }
                seen = true;
            }
        }
        return -1;
    }
}