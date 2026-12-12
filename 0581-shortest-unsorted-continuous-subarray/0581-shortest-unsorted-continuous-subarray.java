class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int low = 0;
        int ans=0;
        int high= nums.length-1;
        int s=0;
        while(low<high){
            if(nums[low]>nums[low+1]){
                s=low;
                break;
            }
            low++;
        }
        if(low == high) return 0;
        int t=0;
        while(high>low){
            if(nums[high-1]>nums[high]){
                t=high;
                break;
            }
            high--;
        }
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for(int i=s; i<=t; i++){
            min=Math.min(min, nums[i]);
            max=Math.max(max, nums[i]);
        }
        while(s>0 && nums[s-1]>min)s--;
        while(t<nums.length-1 && nums[t+1]<max)t++;
        return t-s+1;
    }
}