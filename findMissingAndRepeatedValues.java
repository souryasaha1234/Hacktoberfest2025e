class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int n = grid.length;
        long sum = 0;
        long sqSum = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                sum += grid[i][j];
                sqSum += (grid[i][j] * grid[i][j]);
            }
        }
        long n2 = n * n;
        long SE = n2 * (n2 + 1) / 2;
        long SQE = n2 * (n2 + 1) * (2 * n2 + 1) / 6;

        long M = sum - SE;
        long N = (sqSum - SQE) / M;

        return new int[] { (int) ((M + N) / 2), (int) ((N - M) / 2) };
    }
}
