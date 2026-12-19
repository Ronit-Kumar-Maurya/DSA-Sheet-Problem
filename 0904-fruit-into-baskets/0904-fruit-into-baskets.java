class Solution {
    public int totalFruit(int[] fruits) {
        HashMap<Integer, Integer> f = new HashMap<>();
        int low =0;
        int res =0;
        for(int high=0; high<fruits.length; high++){
            int num = fruits[high];
            f.put(num, f.getOrDefault(num,0)+1);
            while(f.size()>2){
                int num2 = fruits[low];
                f.put(num2, f.get(num2)-1);
                if(f.get(num2)==0)f.remove(num2);
                low++;
            }
            if(f.size()==2 || f.size()<2){
                int len = high-low+1;
                res = Math.max(res, len);
            }
        }
        return res;
    }
}