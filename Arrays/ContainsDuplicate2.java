class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Set<Integer> seen = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {

            // Remove the element outside the valid window
            // Only the previous k elements are relevant
            if (i > k) {
                seen.remove(nums[i - k - 1]);
            }

            // add() returns false if the element already exists
            // A duplicate within distance k is found
            if (!seen.add(nums[i])) {
                return true;
            }
        }

        // No duplicate found within distance k
        return false;
    }
}