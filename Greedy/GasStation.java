class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        // check the net gas in tank at every station
        // total gas should be >= total cost for roundtrip to be possible
        int total = 0; // keep accumulation total at every station to identify if round trip is possible
        int tank = 0; // if net gas in tank is < 0 then start from next station
        int start = 0;
        for(int i = 0; i < gas.length; i++){
            int diff = gas[i] - cost[i]; // net gas to travel from this station
            total += diff;
            tank += diff;
            if(tank < 0){
                // tank ran out of gas while traveling from station i => start from next station
                // none of stations before i can be valid
                tank = 0;
                start = i + 1;
            }
        }
        return total >= 0 ? start : -1;
    }
}