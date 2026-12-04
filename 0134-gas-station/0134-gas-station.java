class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {

        int sum = 0;

        for(int i = 0; i<gas.length; i++){
            sum += gas[i] - cost[i];
        }

        if(sum < 0){
            return -1;
        }

        int st_index = -1;
        int total_cost = 0;

        for(int i = 0; i<gas.length; i++){
            total_cost += gas[i] - cost[i];

            if(gas[i] >= cost[i]){
                if(st_index == -1){
                    st_index = i;
                }
            }

            else if(total_cost < 0){
                st_index = -1;
                total_cost = 0;
            }
        }

        return st_index;
    }
}