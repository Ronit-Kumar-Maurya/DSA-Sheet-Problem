class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int n = nums.length;
        int ans = nums[0] + nums[1] + nums[2];
        Arrays.sort(nums);
        for(int i=0; i<n; i++){
            if(i>0 && nums[i]==nums[i-1])continue;
            int j=i+1; int k=n-1;
            while(j<k){
                int sum = nums[i]+nums[j]+nums[k];
                if(sum<target){
                    if(Math.abs(sum-target) < Math.abs(ans-target)){
                        ans = sum;
                    }
                    j++;
                }
                else if(sum>target){
                    if(Math.abs(sum-target) < Math.abs(ans-target)){
                        ans = sum;
                    }
                    k--;
                }
                else{
                    return target;
                }
            }
        }
        return ans;
    }
}