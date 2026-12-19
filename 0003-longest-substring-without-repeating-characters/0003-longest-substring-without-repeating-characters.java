class Solution {
    public int lengthOfLongestSubstring(String s) {
        // HashSet<Character> set = new HashSet<>();
        // int left=0;
        // int max = 0;
        // for(int i=0; i<s.length(); i++){
        //     set.add(s.charAt(i));
        //     while(set.contains(s.charAt(i))){
        //         set.remove(s.charAt(left));
        //         left++;
        //     }
        //     max = Math.max(max, i-left+1);
        // }
        // return max;
       
        HashMap<Character, Integer> f = new HashMap<>();
        int low = 0;
        int res = 0;
        for(int high=0; high<s.length(); high++){
            char ch = s.charAt(high);
            f.put(ch, f.getOrDefault(ch, 0)+1);
            int k = high-low+1;
            while(f.size()<k){
                char c = s.charAt(low);
                f.put(c, f.get(c)-1);
                if(f.get(c)==0)f.remove(c);
                low++;
                k = high-low+1;
            }
            int len  = high-low+1;
            res = Math.max(len, res);
        }
        return res;
    }
}