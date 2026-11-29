
class Solution {
    public int lastStoneWeight(int[] stones) {
        int[] freq = new int[1001];

        for (int stone : stones) {
            freq[stone]++;
        }

        int largest = 1000;

        while (largest > 0) {
            // Find the heaviest available stone
            while (largest > 0 && freq[largest] == 0) {
                largest--;
            }

            if (largest == 0) return 0;

            // Remove the heaviest stone
            freq[largest]--;

            int second = largest;

            // Find the second heaviest stone
            while (second > 0 && freq[second] == 0) {
                second--;
            }

            // No second stone exists
            if (second == 0) return largest;

            freq[second]--;

            // Add remaining stone if weights differ
            if (largest != second) {
                freq[largest - second]++;
            }
        }

        return 0;
    }
}
