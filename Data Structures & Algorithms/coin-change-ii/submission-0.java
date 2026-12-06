class Solution {
    int fun(int idx,int amount,int []coins,int[][]dp){
         if(amount ==0)
         return 1;
        if(idx>=coins.length)
          return 0;
        if(dp[idx][amount]!=-1)
          return dp[idx][amount];
        int notpick = fun(idx+1,amount,coins,dp);
        int pick = 0;
        if(amount>=coins[idx]){
            pick = fun(idx,amount-coins[idx],coins,dp);
        }
        return dp[idx][amount]=pick+notpick;
    }
    public int change(int amount, int[] coins) {
        int [][] dp = new int[5005][5005];
        for(int[]row:dp)
          Arrays.fill(row,-1);
        return fun(0,amount,coins,dp);
    }
}
