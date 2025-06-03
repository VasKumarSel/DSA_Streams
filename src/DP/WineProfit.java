package DP;

public class WineProfit {
    static int[][] dp;
    public static int maxProfit(int[] prices) {
        int n = prices.length;
        dp = new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                dp[i][j] = -1;
            }
        }
        return helper(prices, 0, n - 1, 1, dp);
    }

    private static int helper(int[] prices, int left, int right, int year, int[][] dp) {
        if(left > right){
            return 0;
        }

        if(dp[left][right] != -1) return dp[left][right];

        int leftSum = year*prices[left] + helper(prices, left+1, right, year+1, dp);
        int rightSum = year*prices[right] + helper(prices, left, right-1, year+1, dp);

        dp[left][right] = Math.max(leftSum, rightSum);
        return  Math.max(leftSum, rightSum);
    }

    public static void main(String[] args) {
        int[] prices = {2, 4, 6, 2, 5};
        System.out.println("Maximum Profit: " + maxProfit(prices));
    }
}
