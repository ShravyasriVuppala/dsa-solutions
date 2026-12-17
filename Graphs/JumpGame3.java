class Solution {
    public boolean canReach(int[] arr, int start) {
        // BFS/DFS on directed graph -> can jump exctly arr[i] distance from i forward/backward
        // choosing BFS to avoid potential stack overflow for large arrays
        Deque<Integer> queue = new ArrayDeque<>();
        boolean[] visited = new boolean[arr.length];
        queue.offer(start);

        while(!queue.isEmpty()){
            int i = queue.poll();

            if(arr[i] == 0){
                return true;
            }

            int forward = i + arr[i];
            int backward = i - arr[i];

            if(forward < arr.length && !visited[forward]){
                queue.offer(forward);
                visited[forward] = true;
            }

            if(backward >= 0 && !visited[backward]){
                queue.offer(backward);
                visited[backward] = true;
            }

        }
        return false;
    }
}