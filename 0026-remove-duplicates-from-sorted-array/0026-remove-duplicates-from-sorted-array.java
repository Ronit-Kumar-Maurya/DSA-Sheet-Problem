class Solution {
    public int removeDuplicates(int[] nums) {
        //two pointer approach
        // int i=0;
        // int j=1;
        // int k=1;
        // while(k<nums.length){
        //     if(nums[k]==nums[k-1]){
        //         k++;
        //         continue;
        //     }    
        //     nums[i+1]=nums[k];
        //     k++;
        //     j++; 
        //     i++;           
        // }
        // return j;

        // Two pointer shorter version 
        int i = 0;
        int j = 1;

        while(j < nums.length) {
            if(nums[i] != nums[j]) {
                i++;
                nums[i] = nums[j];
            }
            j++;
        }

        return i + 1;
    }
}