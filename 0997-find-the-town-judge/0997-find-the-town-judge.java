class Solution {
    public int findJudge(int n, int[][] trust) {
        int[] trustscore = new int[n];

        for(int i = 0; i<trust.length; i++){
            int trust_dec = trust[i][0] - 1;
            int trust_inc = trust[i][1] - 1;
            trustscore[trust_dec]--;
            trustscore[trust_inc]++;
        }

        for(int i = 0; i<trustscore.length; i++){
            if(trustscore[i] == n-1){
                return i + 1;
            }
        }

        return -1;
    }
}