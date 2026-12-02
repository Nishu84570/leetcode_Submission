class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for(int i = 0; i<nums.length; i++){
            set.add(nums[i]);
        }

        int max_len = 0;

        for(int num : set){
            int curr_num = num;

            if(set.contains(num-1) == false){
                int curr_len = 0;

                while(set.contains(num)){
                    num++;
                    curr_len++;
                }


                if(curr_len > max_len){
                    max_len = curr_len;
                }
            }
        }

        return max_len;
    }
}