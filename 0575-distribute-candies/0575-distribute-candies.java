class Solution {
    public int distributeCandies(int[] candyType) {
        int maxi_num = candyType.length / 2;

        HashSet<Integer> set = new HashSet<>();

        for(int i = 0; i<candyType.length; i++){
            set.add(candyType[i]);
        }

        return Math.min(set.size() , maxi_num);
    }
}