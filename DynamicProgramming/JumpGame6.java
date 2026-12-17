class Solution {
    public int maxResult(int[] nums, int k) {

        // DP with monotonic decreasing dequeue
        // stores index in decreasing order of scores
        Deque<Integer> deque = new ArrayDeque<>();
        // start from index 0
        deque.offerLast(0);

        for(int i = 1; i < nums.length; i++){

            // remove the indices that cant reach i (outside window of k)
            while(!deque.isEmpty() && deque.peekFirst() < i - k){
                deque.pollFirst();
            }

            // calculate score from front of deque (will have maximum at the front)
            nums[i] += nums[deque.peekFirst()];

            // add current score to deque after removing scores <= current score
            // because current score will be better candidate for future indices
            while(!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]){
                deque.pollLast();
            }

            deque.offerLast(i);
        }

        return nums[nums.length - 1];

    }
}