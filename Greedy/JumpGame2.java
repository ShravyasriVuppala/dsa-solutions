class Solution {
    public int jump(int[] nums) {
        // greedily jump to farthest from current jump's range
        int currentEnd = 0;
        int farthest = 0;
        int jumps = 0;

        for(int i = 0; i < nums.length - 1; i++){
            farthest = Math.max(farthest, i + nums[i]); // farthest with one additional jump

            if(i == currentEnd){
                jumps++; // take the next jump
                currentEnd = farthest; // jump to farthest from this jump's range
            }
        }

        return jumps;
    }
}