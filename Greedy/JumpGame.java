class Solution {
    public boolean canJump(int[] nums) {

        int farthest = 0; // Farthest index reachable with one additional jump
        // greedily explore the entire current jump range before committing to another jump, maximizing the reach of that jump
        int n = nums.length;
        for(int i = 0; i < n; i++){

            if(i > farthest){
                return false; // current index is unreachable
            }

            farthest = Math.max(farthest, i + nums[i]);

            if(farthest >= n - 1){
                return true;
            }
        }
        return true;
    }
}