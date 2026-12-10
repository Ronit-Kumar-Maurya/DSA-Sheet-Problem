class Solution {
    public int[] sortedSquares(int[] nums) {
        int arr2[] = new int[nums.length];
        int low = 0;
        int high = nums.length-1;
        for(int i=nums.length-1; i>=0; i--){
            if(Math.abs(nums[low])>Math.abs(nums[high])){
                arr2[i]=nums[low]*nums[low];
                low++;
            }else{
                arr2[i]=nums[high]*nums[high];
                high--;
            }
        }
        return arr2;
    }
}