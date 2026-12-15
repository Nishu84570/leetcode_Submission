class Solution {
    public int findJudge(int n, int[][] trust) {
        int[] trustScore = new int[n + 1];

        for (int[] edge : trust) {
            trustScore[edge[0]]--;
            trustScore[edge[1]]++;
        }


        for(int i = 1; i<=n; i++){
            if(trustScore[i] == n-1){
                return i;
            }
        }

        return -1;
    }
}