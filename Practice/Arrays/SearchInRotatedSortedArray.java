class Solution {
    public int search(int[] nums, int target) {
        // binary search to determine which half is sorted and if target belongs to sorted half
        int left = 0, right = nums.length - 1;
        while(left <= right){
            int mid = left + (right - left) / 2;
            if(nums[mid] == target){
                return mid;
            }

            // check if left half is sorted
            if(nums[left] <= nums[mid]){
                //check if target lies in this half
                if(nums[left] <= target && target < nums[mid]){
                    // search space is left half
                    right = mid - 1;
                }
                else{
                    left = mid + 1;
                }
            }
            else{ // right half is sorted
                // check if target lies in this half
                if(nums[mid] < target && target <= nums[right]){
                    // search space is right half
                    left = mid + 1;
                }
                else{
                    right = mid - 1;
                }
            }
        }
        return -1;
    }
}