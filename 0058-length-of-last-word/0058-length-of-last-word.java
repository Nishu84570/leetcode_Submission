class Solution {
    public int lengthOfLastWord(String s) {
        int length = 0;
        int right = s.length()-1;

        while(right >= 0){
            char ch = s.charAt(right);

            if(length == 0 && ch == ' '){
                right--;
            }

            else{
                if(ch == ' '){
                    break;
                }

                else{
                    length++;
                    right--;
                }
            }
        }

        return length;
    }
}