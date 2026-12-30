class Solution {
    public int longestGoodSubsequence(int[] nums) {
       int n = nums.length;
        int[] dp = new int[n];

        int longestGS = 1;

        for (int i = 0; i < n; i++) {
            dp[i] = 1;

            for (int j = 0; j < i; j++) {
                int diff = i - j;

                if (isPrime(diff)) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }

            longestGS = Math.max(longestGS, dp[i]);
        }

        return longestGS;
    }

    public boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }
}