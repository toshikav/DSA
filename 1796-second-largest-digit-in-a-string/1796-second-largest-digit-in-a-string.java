class Solution {
    public int secondHighest(String s) {
        int ans = -1;
        int max = -1;

        for (int i=0; i<s.length(); i++){
            if (Character.isDigit(s.charAt(i)) ){
                int num = s.charAt(i) - '0';

                if (num > max){
                    ans = max;
                    max = num;
                }
                else if (num < max && num > ans){
                    ans =  num;
                }
            }            
        }
        return ans;
    }
}