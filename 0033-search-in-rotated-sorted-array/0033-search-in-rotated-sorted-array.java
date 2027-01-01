class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        int start = 0;
        int end=n-1;
        while(start<=end){
            int mid = (start+end)/2;
            if(nums[mid] == target) return mid;
            if(nums[mid]>nums[n-1]){
                if(nums[mid]<target)start=mid+1;
                else{
                    if(nums[0]>target){
                        start=mid+1;
                    }else{
                        end=mid-1;
                    }
                }
            }else{
                if(nums[mid]>target)end=mid-1;
                else{
                    if(nums[n-1]<target){
                        end=mid-1;
                    }else{
                        start=mid+1;
                    }
                }
            }
        }
        return -1;
    }
}