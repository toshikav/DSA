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
            long avgL = 0;
            long avgR = 0;
            leftSum += nums[i];
            rightSum = sum - leftSum;
            avgL = leftSum / (i+1);
            if (i == nums.length - 1){
                avgR = 0;
            } else{
                avgR = rightSum / (nums.length - i - 1);
            }
            long diff = Math.abs(avgL - avgR);

            if (diff < min){
                min = diff;
                idx = i;
            }
        }
        return idx;
    }
}