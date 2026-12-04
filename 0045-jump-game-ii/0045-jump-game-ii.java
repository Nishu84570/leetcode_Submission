class Solution {
    public int jump(int[] nums) {
        int min_jump = 0;
        int max_reach = 0;
        int curr_end = 0;

        for(int i = 0; i<nums.length-1; i++){
            int curr_max_reach = nums[i] + i;

            if(curr_max_reach > max_reach){
                max_reach = curr_max_reach;
            }

            if(i == curr_end){
                min_jump++;
                curr_end = max_reach;
            }

        }

        return min_jump;
    }
}