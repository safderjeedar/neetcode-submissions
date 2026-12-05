class Solution {
    int[][]dp;
    int fun(int idx,int buy,int[] prices){
        if(idx>=prices.length)
          return 0;
        if(dp[idx][buy]!=-1)
          return dp[idx][buy];
        
        int notPick = fun(idx+1,buy,prices);
        int pick = 0;
        if(buy==1){
          pick = -prices[idx]+fun(idx+1,0,prices);
        }else{
          pick = prices[idx]+fun(idx+2,1,prices);
        }
        dp[idx][buy]= Math.max(pick,notPick);
        return dp[idx][buy];
    }
    public int maxProfit(int[] prices) {
        dp = new int[5005][2];
        for(int[]rows:dp){
            Arrays.fill(rows,-1);
        }
        return fun(0,1,prices);
    }
}
