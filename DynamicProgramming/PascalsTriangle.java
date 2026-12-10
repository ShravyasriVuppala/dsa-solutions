class Solution {
    public List<List<Integer>> generate(int numRows) {
        if (numRows == 0) return new ArrayList<>();

        List<List<Integer>> result = generate(numRows - 1);
        List<Integer> row = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {
            if (i == 0 || i == numRows - 1) {
                row.add(1);
            } else {
                List<Integer> prevRow = result.get(numRows - 2);
                row.add(prevRow.get(i - 1) + prevRow.get(i));
            }
        }

        result.add(row);
        return result;
    }
}