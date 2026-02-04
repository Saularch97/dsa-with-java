package array;

public class MaximumSubarray {
    // brute force
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        int ans = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            int curSum = 0;
            for (int j = i; j < n; j++) {
                // 1, 3, 4, 5

                curSum += nums[j];
                ans = Math.max(ans, curSum);
            }
        }

        return ans;
    }

    public int maxSubArrayRec(int[] nums) {
        return solve(nums, 0, false);
    }

    //                                          f(0, False) 🔽 => repeated calculations
	//				                          /             \
    //                              f(1, False)              f(1, True)
    //                               /          \       🔽          \      🔽
    //                          f(2, False)      f(2, True)           f(2, True)
	//						/            \  🔽       \   🔽           \  🔽
    //                  f(3, False)   f(3,True)     f(3, True)           f(3, True)
    //                    /        \            \           \                  \
    //                  ...        ...          ...         ...                ...

    // Ainda não escolheu nenhum elemento: tenta ignorar ou pegar o atual
    // [-1,2,3]
    // Just for the false branch
    // 1 -> i = 1; len = 3
    // 2 -> i = 2; len = 3
    // 3 -> i = 3; len = 3; retVal = MIN_VALUE   hit the base case!


    // Just for the true branch
    // 1 -> i = 1, len = 3, retVal= 2 + pending(3) --> retVal = 5
        // i = 2, len = 3, retVal= 3 + pending(0) --> retVal = 3
        // i = 3, len = 3, retVal= 0

    private int solve(int[] A, int i, boolean mustPick) {
        if (i >= A.length) {
            return mustPick ? 0 : Integer.MIN_VALUE; // -100000 como valor muito negativo
        }

        if (mustPick) {
            // Já escolheu algum elemento, então pode continuar ou parar
            return Math.max(0, A[i] + solve(A, i + 1, true));
        }


        return Math.max(solve(A, i + 1, false), A[i] + solve(A, i + 1, true));
    }

    public int maxSubArrayMemo(int[] nums) {
        int[][] dp = new int[2][nums.length];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < nums.length; j++) {
                dp[i][j] = Integer.MIN_VALUE;
            }
        }
        return solve(nums, 0, false, dp);
    }

    private int solve(int[] A, int i, boolean mustPick, int[][] dp) {
        if (i >= A.length) {
            return mustPick ? 0 : Integer.MIN_VALUE;
        }

        int pickFlag = mustPick ? 1 : 0;
        if (dp[pickFlag][i] != Integer.MIN_VALUE) {
            return dp[pickFlag][i];
        }

        if (mustPick) {
            return dp[pickFlag][i] = Math.max(0, A[i] + solve(A, i + 1, true, dp));
        }

        return dp[pickFlag][i] = Math.max(
                solve(A, i + 1, false, dp),
                A[i] + solve(A, i + 1, true, dp)
        );
    }

    // Kadanes Algoritm
    // [-2, 1, -3, 4, -1, 2, 1, -5, 4]
    // [4, -1, 2, 1]
    public int maxSubArrayKadane(int []A) {
        int maxCurrent = A[0];
        int maxGlobal = A[0];
        //                      max(A[i], maxCurrent + A[i])
        // i =1, mc = 4, mg = 4, mc = max(-1, 4 + -1) -> 3, mg = 3
        // i=2, mc = 3, mg = 3
        // what is the max sum up to this point
        for (int i = 1; i < A.length; i++) {
            maxCurrent = Math.max(A[i], maxCurrent + A[i]);
            maxGlobal = Math.max(maxGlobal, maxCurrent);
        }

        return maxGlobal;
    }
}
