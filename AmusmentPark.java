package JavaTrainingWork;
public class AmusmentPark {

    public static int minimumExitWeight(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int[][] dp = new int[n][m];

        // Start position
        dp[0][0] = grid[0][0];

        // First row
        for (int j = 1; j < m; j++) {
            dp[0][j] = Math.max(dp[0][j - 1], grid[0][j]);
        }

        // First column
        for (int i = 1; i < n; i++) {
            dp[i][0] = Math.max(dp[i - 1][0], grid[i][0]);
        }

        // Fill rest
        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++) {

                int fromTop = Math.max(dp[i - 1][j], grid[i][j]);
                int fromLeft = Math.max(dp[i][j - 1], grid[i][j]);

                dp[i][j] = Math.min(fromTop, fromLeft);
            }
        }

        return dp[n - 1][m - 1];
    }

    public static void main(String[] args) {
        int[][] grid = {
            {1, 8, 21, 7},
            {19, 17, 10, 20},
            {2, 18, 23, 22},
            {14, 25, 4, 13}
        };

        System.out.println(minimumExitWeight(grid)); // Output: 22
    }
}