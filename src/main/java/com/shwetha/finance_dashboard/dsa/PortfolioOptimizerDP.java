package com.shwetha.finance_dashboard.dsa;

public class PortfolioOptimizerDP {

    public int maximizeReturn(
            Investment[] investments,
            int budget) {

        int n = investments.length;

        int[][] dp = new int[n + 1][budget + 1];

        for (int i = 1; i <= n; i++) {

            int cost = investments[i - 1].getCost();
            int value = investments[i - 1].getExpectedReturn();

            for (int b = 0; b <= budget; b++) {

                if (cost <= b) {

                    dp[i][b] = Math.max(
                            value + dp[i - 1][b - cost],
                            dp[i - 1][b]
                    );

                } else {

                    dp[i][b] = dp[i - 1][b];
                }
            }
        }

        return dp[n][budget];
    }
}