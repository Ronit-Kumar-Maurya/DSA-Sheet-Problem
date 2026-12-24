class Solution {
    public int pivotIndex(int[] nums) {
        // int n = nums.length;
        // int left = 0;
        // int sum = 0;
        // int right = 0;
        // for(int i=0; i<n; i++){
        //     sum+=nums[i];
        // }

        // //check at index 0
        // right=sum-nums[0];
        // if(left==right)return 0;

        // //check for 1 to n
        // for(int i=1; i<n; i++){
        //     left+=nums[i-1];
        //     right=sum-nums[i]-left;
        //     if(left==right){
        //         return i;
        //     }
        // }
        // return -1;
        
        int n = nums.length;
        int prefix[] = new int[n];
        prefix[0]=0;
        for(int i=1; i<n; i++){
            prefix[i] = prefix[i-1]+nums[i-1];
        }
        int suffix[] = new int[n];
        suffix[n-1] = 0;
        for(int i=n-2; i>=0; i--){
            suffix[i] = suffix[i+1]+nums[i+1];
        }
        for(int i=0; i<n; i++){
            if(prefix[i]==suffix[i]){
                return i;
            }
        }
        return -1;
    }
}