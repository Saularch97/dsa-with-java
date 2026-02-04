package dp;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class ClimbStairs {

    // We don't memoize any of those
    public int climbStairsBruteForce(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return climbStairs(n-1) + climbStairs(n-2);
    }

    public int climbStairsMemo(int n) {
        Map<Integer, Integer> memo = new HashMap<>();
        return climbStairs(n, memo);
    }

    private int climbStairs(int n, Map<Integer, Integer> memo) {
        if (n == 0 || n == 1) {
            return 1;
        }
        if (!memo.containsKey(n)) {
            memo.put(n, climbStairs(n-1, memo) + climbStairs(n-2, memo));
        }
        return memo.get(n);
    }


    public int climbStairsTabulation(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }

        int[] dp = new int[n+1];
        dp[0] = dp[1] = 1;

        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i-1] + dp[i-2];
        }
        return dp[n];
    }

    // Most optimal iterative
    public int climbStairs(int n) {
        // two will be the one step in relation to another
        int one = 1; // prev
        int two = 1; // curr

        for (int i = 0; i < n - 1; i++)
        {
            int temp = one;
            one = two + one;
            two = temp;
        }

        return one;
    }
}
