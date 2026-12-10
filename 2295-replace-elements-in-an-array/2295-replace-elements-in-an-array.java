class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> mp = new HashMap<>();

        for (int i=0; i<nums.length; i++){
            mp.put(nums[i], i);
        }

        for (int operation[] : operations){
            int old = operation[0];
            int replace = operation[1];

            int idx = mp.get(old);

            nums[idx] = replace;

            mp.remove(old);
            mp.put(replace, idx);
        }
        return nums;
    }
}