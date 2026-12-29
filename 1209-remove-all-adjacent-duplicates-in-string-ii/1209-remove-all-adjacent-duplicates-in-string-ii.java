class Solution {
    class Pair{
        char letter;
        int count;
        public Pair(char letter, int count){
            this.letter = letter;
            this.count = count;
        }
    }
    public String removeDuplicates(String s, int k) {
        Stack<Pair> p = new Stack<>();
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(p.isEmpty()){
                p.push(new Pair(ch, 1));
                continue;
            }
            if(p.peek().letter != ch){
                p.push(new Pair(ch, 1));
                continue;
            }
            if(p.peek().count < (k-1)){
                p.peek().count++;
                continue;
            }
            p.pop();
        }
        StringBuilder res = new StringBuilder();
        for(Pair curr : p){
            for(int i=0; i<curr.count; i++){
                res.append(curr.letter);
            }
        }
        return res.toString();
    }
}