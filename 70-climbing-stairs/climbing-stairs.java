class Solution {
   
    public int climbStairs(int n) {
        /*int dp[]=new int[n+1];
        Arrays.fill(dp,-1);
        return solve(n,dp);
    }
    static int solve(int n,int dp[]){
        if(n==0||n==1) return 1;
        if(dp[n]!=-1) return dp[n];
         dp[n]=solve(n-1,dp)+solve(n-2,dp);
        return dp[n];*/
       //int dp[]=new int[n+1];
       if(n==0||n==1) return 1;
       int prev2=1;
       int prev1=1;
       int cur=0;
       for(int i=2;i<=n;i++){
        cur=prev1+prev2;
        prev2=prev1;
        prev1=cur;
       }
       return cur;
    }
}