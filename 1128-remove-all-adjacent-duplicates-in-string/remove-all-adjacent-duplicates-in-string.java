class Solution {
    public String removeDuplicates(String s) {
        int n=s.length();
        Stack<Character> st = new Stack<>();
        StringBuilder result = new StringBuilder();
        for(int i=0;i<n;i++){
            char c =s.charAt(i);
            if(!st.isEmpty() && c == st.peek()){
                st.pop();
            }else{
                st.push(c);
            }
            
        }
        for(char ch : st) {
    result.append(ch);
}
        return result.toString();
    }
}