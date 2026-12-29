class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;    
        Stack<Integer> s = new Stack<>();
        int[] res = new int[n];
        if(n==0)return res;
        res[n-1] = 0;
        s.push(n-1);
        for(int i=n-2; i>=0; i--){
            while(!s.isEmpty() && temperatures[s.peek()] <= temperatures[i]){
                s.pop();
            }
            if(s.isEmpty()){
                res[i] = 0;
            }else{
                res[i] = s.peek()-i;
            }
            s.push(i);
        }
        return res;
    }
}