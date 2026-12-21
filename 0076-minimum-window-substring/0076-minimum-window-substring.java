class Solution {
    public boolean correct(int[] f2, int[] f){
        for(int i=0; i<256; i++){
            if(f2[i]>f[i]){
                return false;
            }
        }
        return true;
    }
    public String minWindow(String s, String t) {
        int low = 0;
        int res = Integer.MAX_VALUE;
        int n = s.length();
        int start=0;
        int f[] = new int[256];
        int f2[] = new int[256];
        for(int i=0; i<t.length(); i++){
            f2[t.charAt(i)]++;
        }
        // if (t.length() == 0||s.length()<t.length()) {
        //     return "";
        // }
        for(int high=0; high<n; high++){
            f[s.charAt(high)]++;
            while(correct(f2,f)){
                int len = high-low+1;
                if(len<res){
                    res = len;
                    start = low;
                }
                f[s.charAt(low)]--;
                low++;
            }
        }
        if (res == Integer.MAX_VALUE) {
            return "";
        }

        return s.substring(start, start + res);
    }
}