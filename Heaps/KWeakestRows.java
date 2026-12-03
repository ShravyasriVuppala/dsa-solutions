class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {
        // max heap => {row index, # of soldiers}
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(
                (a, b) -> {
                    if(a[1] == b[1]){
                        return Integer.compare(b[0], a[0]);
                    }
                    return Integer.compare(b[1], a[1]);
                }
        );
        int m = mat.length, n = mat[0].length;
        for(int i = 0; i < m; i++){
            // count no. of soldiers in each row
            int soldiers = 0;
            for(int j = 0; j < n; j++){
                if(mat[i][j] == 1){
                    soldiers++;
                }
                else{
                    break; // if 0 ecountered, then no more soldiers in current row
                }
            }
            // add entry into maxHeap
            maxHeap.offer(new int[]{i, soldiers});
            // resize maxHeap if size > k
            if(maxHeap.size() > k){
                maxHeap.poll();
            }
        }

        int[] result = new int[k];
        for(int i = k - 1; i >= 0; i--){
            result[i] = maxHeap.poll()[0]; // ordered from weakest to strongest
        }
        return result;
    }
}