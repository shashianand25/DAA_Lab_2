public class SubsetSum {

    static boolean isSubsetSum(int[] set, int n, int sum) {

        boolean[][] dp = new boolean[n + 1][sum + 1];

        for (int i = 0; i <= n; i++)
            dp[i][0] = true;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= sum; j++) {

                if (j < set[i - 1]) {
                    dp[i][j] = dp[i - 1][j];
                }

                else {
                    dp[i][j] = dp[i - 1][j] ||
                        dp[i - 1][j - set[i - 1]];
                }
            }
        }
        return dp[n][sum];
    }

    public static void main(String[] args) {

        int[] set = {10, 7, 5, 18, 12, 20, 15};
        int sum = 35;

        if (isSubsetSum(set, set.length, sum))
            System.out.println("Subset exists");
        else
            System.out.println("Subset does not exist");
    }
}