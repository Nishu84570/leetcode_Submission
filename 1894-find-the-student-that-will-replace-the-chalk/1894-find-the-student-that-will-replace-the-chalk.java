class Solution {
    public int chalkReplacer(int[] chalk, int k) {
        long sum = 0;

        for(int i = 0; i<chalk.length; i++){
            sum += chalk[i];
        }

        k = (int)(k % sum);

        int left = 0;

        while(k >= 0){
            if(chalk[left] > k){
                return left;
            }

            else{
                k = k - chalk[left];
                left++;
            }
        }

        return -1;
    }
}