class Solution {
    public String resultingString(String s) {
        StringBuilder str = new StringBuilder();
        Stack<Character> st = new Stack<>();

        for(int i = 0; i<s.length(); i++){
            char ch = s.charAt(i);

            if(st.isEmpty()){
                st.push(ch);
            }

            else{
                int ascii = (int)ch;
                int top = (int)st.peek();

                if(ch == 'a' && st.peek() == 'z'){
                    st.pop();
                }

                else if(ch == 'z' && st.peek() == 'a'){
                    st.pop();
                }

                else if(Math.abs(ascii - top) == 1){
                    st.pop();
                }

                else{
                    st.push(ch);
                }
            }
        }

        for(char ch : st){
            str.append(ch);
        }

        return str.toString();
    }
}