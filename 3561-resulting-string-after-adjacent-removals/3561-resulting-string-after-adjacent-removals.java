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
                int diff = Math.abs(ch - st.peek());

                if(diff == 1 || diff == 25){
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