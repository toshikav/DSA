class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum = 0;
        long leftSum = 0;
        long min = Long.MAX_VALUE;
        int idx = 0;
        long rightSum = 0;

        for (int num : nums){
            sum += num;
        }
        for (int i=0; i<nums.length; i++){
            leftSum += nums[i];
            rightSum = sum - leftSum;
            long avgL = leftSum / (i+1);

            long avgR = (i == nums.length - 1) ? 0 : rightSum / (nums.length - i - 1);
            
            long diff = Math.abs(avgL - avgR);

            if (diff < min){
                min = diff;
                idx = i;
            }
        }
        return idx;
    }
}