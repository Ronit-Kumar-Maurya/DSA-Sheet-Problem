class Solution {
    public boolean correct(int[] freq1, int[] freq2){
        for(int i=0; i<freq1.length; i++){
            if(freq1[i]!=freq2[i]){
                return false;
            }
        }
        return true;
    }
    public List<Integer> findAnagrams(String s, String p) {
        int low = 0;
        ArrayList<Integer> ans = new ArrayList<>();
        if(p.length() > s.length()) return ans;
        int freq1[] = new int[256];
        int freq2[] = new int[256];
        
        for(int i=0; i<p.length(); i++){
            freq2[p.charAt(i)]++;
        }
        for(int high=0; high<s.length(); high++){
            freq1[s.charAt(high)]++;
            int len = high-low+1;
            while(len>p.length()){
                freq1[s.charAt(low)]--;
                low++;
                len = high-low+1;
            }
            if(len==p.length()){
                if(correct(freq1,freq2)){
                    ans.add(low);
                }
            }
        }
        return ans;
    }
}