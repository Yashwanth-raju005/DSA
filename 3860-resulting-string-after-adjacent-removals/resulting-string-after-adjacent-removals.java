class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        for(char ch : s.toCharArray()){
            if(!st.isEmpty()){
                char top = st.peek();
                int diff = Math.abs(ch-top);
                if(diff == 1 || diff==25){
                    st.pop();
                    continue;
                }
            }
            st.push(ch);
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}