class Solution {
    public int singleNumber(int[] nums) {
        // XOR to find non repeating number
        int ans = 0;
        for(int num : nums){
            ans = ans ^ num;
        }
        return ans;
    }
}