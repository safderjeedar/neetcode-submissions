class Solution {
    int fun(int m,int n,int[][]dp){
        if(m<0 || n<0)
          return 0;
        if(m==0 && n==0)
          return 1;
        if(dp[m][n]!=-1)
          return dp[m][n];
        int left = fun(m,n-1,dp);
        int right = fun(m-1,n,dp);
        dp[m][n] = left+right;
        return dp[m][n];
    }
    public int uniquePaths(int m, int n) {
       int [][] dp = new int[105][105];
       for(int []rows:dp)
         Arrays.fill(rows,-1);
       return fun(m-1,n-1,dp); 
    }
}
