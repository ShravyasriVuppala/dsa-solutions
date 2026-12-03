class Solution {
    private int countSoldiers(int[] row){
        // binary search to find first 0
        int left = 0;
        int right = row.length; // half open interval [left, right)
        while(left < right){
            int mid = left + (right - left) / 2;
            if(row[mid] == 1){
                // move right
                left = mid + 1;
            }
            else{
                right = mid;
            }
        }
        return left;
    }
    public int[] kWeakestRows(int[][] mat, int k) {
        // Max heap ordered by soldier count, then row index.
        // The strongest row is removed when heap size exceeds k.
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
            // count no. of soldiers in each row using binary search
            int soldiers = countSoldiers(mat[i]);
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