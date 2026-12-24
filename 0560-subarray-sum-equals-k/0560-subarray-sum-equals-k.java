class Solution {
    public int subarraySum(int[] nums, int k) {
        int sum =0;
        HashMap<Integer, Integer> freq = new HashMap<>();
        freq.put(0, 1);
        int res = 0;
        for(int i=0; i<nums.length; i++){
            sum+=nums[i];
            int qus = sum-k;
            int frequency = freq.getOrDefault(qus, 0);
            res+=frequency;
            freq.put(sum, freq.getOrDefault(sum, 0) + 1);
        }
        return res;
    }
}