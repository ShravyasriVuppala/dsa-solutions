class Solution {
    public int lastStoneWeight(int[] stones) {
        // max heap
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a,b) -> Integer.compare(b,a));
        for(int weight : stones){
            maxHeap.offer(weight);
        }
        while(!maxHeap.isEmpty()){
            if(maxHeap.size() == 1){
                return maxHeap.poll();
            }
            else{
                // poll 2 heaviest stones
                int y = maxHeap.poll();
                int x = maxHeap.poll();
                if(x != y){
                    maxHeap.offer(y - x);
                }
            }
        }
        return 0;
    }
}