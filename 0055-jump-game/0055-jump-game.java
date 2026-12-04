class Solution {
    public boolean canJump(int[] nums) {
        int max_reach = 0;

        for(int i = 0; i<nums.length; i++){
            if(i > max_reach){
                return false;
            }

            int curr_max_reach = nums[i] + i;

            if(curr_max_reach > max_reach){
                max_reach = curr_max_reach;
            }

            if(max_reach >= nums.length-1){
                return true;
            }
        }

        return false;
    }
}