class Solution {
    public String reverse(String res){
        Stack<Character> st = new Stack<>();
        StringBuilder newRes = new StringBuilder();
        int n= res.length();
        for(int i=0; i<n; i++){
            st.push(res.charAt(i));
        }
        while(!st.isEmpty()){
            newRes.append(st.peek());
            st.pop();
        }
        return newRes.toString();
    }

    public String removeDuplicates(String s) {
        StringBuilder res = new StringBuilder();
        Stack<Character> st = new Stack<>();
        int n = s.length();
        for(int i=0; i<n; i++){
            if(st.isEmpty()){
                st.push(s.charAt(i));
                continue;
            }
            if(st.peek() == s.charAt(i)){
                st.pop();
                continue;
            }
            st.push(s.charAt(i));
        }

        while(!st.isEmpty()){
            res.append(st.peek());
            st.pop();
        }
        return reverse(res.toString());
    }
}