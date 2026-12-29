for (int i = 1; i < n; i++) {

    int minCost = Integer.MAX_VALUE;

    for (int j = 1; j <= k; j++) {

        if (i - j >= 0) {

            int cost = dp[i - j]
                     + Math.abs(height[i] - height[i - j]);

            minCost = Math.min(minCost, cost);
        }
    }

    dp[i] = minCost;
}
