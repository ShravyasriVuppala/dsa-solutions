class Solution {
    public int nthUglyNumber(int n) {
        // BFS - minHeap + hashSet
        // poll smallest ugly number which is not already calculated
        PriorityQueue<Long> queue = new PriorityQueue<>(); //O(logn)
        Set<Long> visited = new HashSet<>(); // for tracking duplicates and O(1) operations
        queue.offer(1L);
        visited.add(1L);
        long ugly = 1;
        int[] factors = {2, 3, 5};
        for(int i = 0; i < n; i++){
            ugly = queue.poll();
            for(long factor : factors){
                long next = ugly * factor;
                if(visited.add(next)){
                    queue.offer(next);
                }

            }
        }
        return (int) ugly;

    }
}