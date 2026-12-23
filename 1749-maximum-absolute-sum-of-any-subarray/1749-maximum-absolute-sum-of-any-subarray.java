class Solution {
    public int maxsubsum(int[] nums){
        int bestEnding = nums[0];
        int ans = nums[0];
        for(int i=1; i<nums.length; i++){
            int v1 = bestEnding + nums[i];
            int v2 = nums[i];
            bestEnding = Math.max(v1, v2);
            ans = Math.max(ans, bestEnding);
        }
        return ans;
    }

    public int minsubsum(int[] nums){
        int bestEnding = nums[0];
        int ans = nums[0];
        for(int i=1; i<nums.length; i++){
            int v1 = bestEnding + nums[i];
            int v2 = nums[i];
            bestEnding = Math.min(v1, v2);
            ans = Math.min(ans, bestEnding);
        }
        return ans;
    }

    public int maxAbsoluteSum(int[] nums) {
        int maximum = maxsubsum(nums);
        int minimum = minsubsum(nums);
        return Math.max(maximum, Math.abs(minimum));
    }
}