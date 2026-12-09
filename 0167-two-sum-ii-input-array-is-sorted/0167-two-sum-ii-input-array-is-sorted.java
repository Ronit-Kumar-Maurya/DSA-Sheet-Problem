class Solution {
    public int[] twoSum(int[] numbers, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        // Arrays.sort(numbers);
        int first=0; int second=0;
        for(int i=0; i<=numbers.length-1; i++){
            first = numbers[i];
            second = target-first;
            if(map.containsKey(second)){
                return new int[]{map.get(second)+1, i+1};
            }
            map.put(first,i);
        }
        return new int[]{-1,-1};
    }
}