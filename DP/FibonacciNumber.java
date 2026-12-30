import java.util.Arrays;

public class FibonacciNumber {
    public static int fibMemoization(int n, int[] dp) {
        if (n == 0 || n == 1) {
            return n;
        }

        if (dp[n] != 0) {
            return dp[n];
        }

        return fibMemoization(n - 1, dp) + fibMemoization(n - 2, dp);
    }

    public static int fibTabulation(int n, int[] dp) {

        dp[0] = 0;
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {
            dp[n] = dp[n - 1] + dp[n - 2];
        }
        return dp[n];
    }

    public static void main(String[] args) {
        int n = 6;
        int[] dp = new int[n + 1];
        System.out.println(fibTabulation(n, dp));
    }
}
