class Solution {
    int fun(int idx,int sum,int[]nums,int target,int[][]dp){
        if(idx==nums.length)
          return sum==target?1:0;
        if(dp[sum+1000][idx]!=-1)
          return dp[sum+1000][idx];
        
        int add = fun(idx+1,sum+nums[idx],nums,target,dp);
        int sub = fun(idx+1,sum-nums[idx],nums,target,dp);
        dp[sum+1000][idx]=add+sub;
        return dp[sum+1000][idx];
    }
    public int findTargetSumWays(int[] nums, int target) {
        int [][] dp = new int[2001][100];
        for(int []rows:dp)
          Arrays.fill(rows,-1);
        return fun(0,0,nums,target,dp);
    }
}
