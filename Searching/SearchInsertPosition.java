class Solution {
    public int searchInsert(int[] nums, int target) {
        // find number that is just greater than the target using binary search
        int left = 0, right = nums.length;
        while(left < right){
            int mid = left + (right - left) / 2;
            if(nums[mid] < target){
                // search right
                left = mid + 1;
            }
            else{
                right = mid;
            }
        }
        return left;
    }
}