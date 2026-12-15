class Solution {
    int dp[][];
    int fun(int idx,int prev,int [] nums){
        if(idx==nums.length)
          return 0;
        if(dp[idx][prev+1001]!=-1)
          return dp[idx][prev+1001];
        
        int notpick = fun(idx+1,prev,nums);
        int pick = 0;
        if(prev== -1001 || nums[idx]>prev){
            pick = 1+fun(idx+1,nums[idx],nums);
        }
        dp[idx][prev+1001]=Math.max(notpick,pick);
        return dp[idx][prev+1001];
    }
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        dp = new int[2005][2005];
        for(int[] rows: dp)
           Arrays.fill(rows,-1);
        return fun(0,-1001,nums);
        
    }
}
