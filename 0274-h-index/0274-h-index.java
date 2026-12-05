class Solution {
    public int hIndex(int[] citations) {
        Arrays.sort(citations);

        int left = 0;
        int right = citations.length-1;

        while(left < right){
            int tem = citations[left];
            citations[left] = citations[right];
            citations[right] = tem;

            left++;
            right--;
        }

        int count = 0;

        for(int i = 0; i<citations.length; i++){
            if(citations[i] >= i+1){
                count++;
            }
        }

        return count;
    }
}