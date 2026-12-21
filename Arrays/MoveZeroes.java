class Solution {
    public void moveZeroes(int[] nums) {
        int p1 = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] != 0){
                // Write only if the destination value differs --- to minimize # of operations
                if (nums[p1] != nums[i]){
                    nums[p1] = nums[i];
                }
                p1++;
            }
        }

        while(p1 < nums.length){
            // Avoid overwriting existing zeros --- to minimize # of operations
            if (nums[p1] != 0) {
                nums[p1] = 0;
            }
            p1++;
        }
    }
}