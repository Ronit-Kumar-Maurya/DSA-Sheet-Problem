class Solution {
    public int longestOnes(int[] nums, int k) {
        int low = 0; 
        int n = nums.length;
        int res = Integer.MIN_VALUE;
        int f[] = new int[2];
            f[0]=0;
            f[1]=0;
        for(int high=0; high<n; high++){
            f[nums[high]]++;
            int len = high-low+1;
            int diff = f[0];
            while(diff>k){
                f[nums[low]]--;
                low++;
                len = high-low+1;
                diff = f[0];
            }
            len = high-low+1;
            res = Math.max(res, len);
        }
        return res;
    }
}