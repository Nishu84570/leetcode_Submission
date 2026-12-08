class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total_sum = 0;

        for(int i = 0; i<nums.length; i++){
            total_sum += nums[i];
        }

        long min_diff = Integer.MAX_VALUE;
        int min_index = n-1;
        long left_sum = 0;

        for(int i = 0; i<nums.length; i++){
            left_sum += nums[i];
            long right_sum = total_sum - left_sum;
    

            long left_avg = left_sum / (i+1);
            long right_avg = 0;
            
            if(i != n-1){
                right_avg = right_sum / (n-i-1);
            }

            if(Math.abs(left_avg - right_avg) < min_diff ){
                min_diff = Math.abs(left_avg - right_avg);
                min_index = i;
            }
        }

        return min_index;
    }
}