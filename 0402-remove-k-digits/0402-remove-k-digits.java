class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Character> stk = new Stack<>();
        StringBuilder ans = new StringBuilder();
        
        for (char digit : num.toCharArray()){
            while (!stk.isEmpty() && k > 0 && stk.peek() > digit){
                stk.pop();
                k--;
            }
            stk.push(digit);
        }

        while (k > 0 && !stk.isEmpty()){
            stk.pop();
            k--;
        }
        
        
        while (!stk.isEmpty()){
            ans.append(stk.pop());
        }
        ans.reverse();

        while (ans.length() > 0 && ans.charAt(0) == '0'){
            ans.deleteCharAt(0);
        }

        if (ans.length() > 0){
            return ans.toString();
        }

        return "0";
    }
}