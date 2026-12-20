class Solution {
    public int find(int[] f){
        int res = -1;
        for(int i=0; i<f.length; i++){
            res = Math.max(res, f[i]);
        }
        return res;
    }
    public int characterReplacement(String s, int k) {
        int low = 0;
        int n = s.length();
        int res = Integer.MIN_VALUE;
        int f[] = new int[256];
        for(int high=0; high< n; high++){
            f[s.charAt(high)]++;
            int len  = high-low+1;
            int maxcnt = find(f);
            int diff = len - maxcnt;
            while(diff>k){
                f[s.charAt(low)]--;
                low++;
                len = high-low+1;
                maxcnt=find(f);
                diff=len-maxcnt;
            }
            len = high-low+1;
            res = Math.max(res, len);
        }
        return res;
    }
}