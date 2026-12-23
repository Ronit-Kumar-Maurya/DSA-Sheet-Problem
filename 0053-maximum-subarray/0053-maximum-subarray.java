//Pattern
class Solution {
    public int maxSubArray(int[] nums) {
        int bestEnding = nums[0];
        int ans = nums[0];
        for(int i=1; i<nums.length; i++){
            int v1 = nums[i];
            int v2 = bestEnding+nums[i];
            bestEnding = Math.max(v1, v2);
            ans = Math.max(ans, bestEnding);
        }
        return ans;
    }
}


//Apna College
// class Solution {
//     public int maxSubArray(int[] nums) {
//         int cs =0;
//         int maxSum = Integer.MIN_VALUE;
//         boolean allNegative = true;
//         int maxElement = Integer.MIN_VALUE;
//         for(int i=0; i<nums.length; i++){
//             if(nums[i]>=0){
//                 allNegative = false;
//             }
//             maxElement = Math.max(maxElement, nums[i]);
//         }
//         if(allNegative){
//             return maxElement;
//         }
//         for(int i=0; i<nums.length; i++){
//             cs +=nums[i];
//             if(cs<0){
//                 cs=0;
//             }
//             maxSum = Math.max(maxSum, cs);
//         }
//         return maxSum;
//     }
// }