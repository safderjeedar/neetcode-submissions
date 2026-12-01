class Solution {
    int fun(int idx1,int idx2,String s1,String s2,int[][]dp){
        int n = s1.length();
        int m = s2.length();

        if(idx1>=n || idx2>=m)
          return 0;
        if(dp[idx1][idx2]!=-1)
          return dp[idx1][idx2];
        if(s1.charAt(idx1)==s2.charAt(idx2)){
           dp[idx1][idx2] = 1+fun(idx1+1,idx2+1,s1,s2,dp);
        }else{
        dp[idx1][idx2] = Math.max(fun(idx1+1,idx2,s1,s2,dp),fun(idx1,idx2+1,s1,s2,dp));
        }
        return dp[idx1][idx2];
    }
    public int longestCommonSubsequence(String text1, String text2) {
        int dp[][] = new int [1005][1005];
        for(int[] rows:dp)
          Arrays.fill(rows,-1);
        return fun(0,0,text1,text2,dp);
    }
}
