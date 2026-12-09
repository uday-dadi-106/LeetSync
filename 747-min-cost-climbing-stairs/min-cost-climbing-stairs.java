class Solution {
    static int solve(int index,int cost[],int dp[]){
     if(index==0) return cost[index];
     if(index==1) return cost[index];
     if(dp[index]!=-1) return dp[index];
     int f=solve(index-1,cost,dp);
     int s=solve(index-2,cost,dp);
     return dp[index]=Math.min(f,s)+cost[index];
    }

    public int minCostClimbingStairs(int[] cost) {
        int n=cost.length;
        int dp[]=new int[n];
        Arrays.fill(dp,-1);
        int ans=Math.min(solve(n-1,cost,dp),solve(n-2,cost,dp));
        return ans;
    }
}