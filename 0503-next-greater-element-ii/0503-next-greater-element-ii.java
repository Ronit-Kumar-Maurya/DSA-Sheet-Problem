class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Stack<Integer> s = new Stack<>();
        int[] res = new int[nums.length];
        int n = nums.length;
        if(n == 0) return res;
        for(int i=2*n-1; i>=0; i--){
            int idx = i % n;
            while(!s.isEmpty() && s.peek() <= nums[idx]){
                s.pop();
            }
            if(i < n){
                if(s.isEmpty()){
                    res[idx] = -1;
                }else{
                    res[idx] = s.peek();
                }
            }
            s.push(nums[idx]);
        }
        return res;
    }
}