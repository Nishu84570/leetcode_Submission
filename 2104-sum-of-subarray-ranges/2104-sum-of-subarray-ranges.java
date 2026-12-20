class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0;

        for(int i = 0; i<nums.length; i++){
            int maxi = nums[i];
            int mini = nums[i];

            for(int j = i; j<nums.length; j++){
                if(nums[j] > maxi){
                    maxi = nums[j];
                }

                if(nums[j] < mini){
                    mini = nums[j];
                }

                sum += maxi - mini;
            }
        }

        return sum;
    }
}