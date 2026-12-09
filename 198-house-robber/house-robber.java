class Solution {
    static int solve(int index,int nums[],int dp[]){
        if(index==0) return nums[index];
        if(index<0)  return 0;
        if(dp[index]!=-1) return dp[index];
        int take=solve(index-2,nums,dp)+nums[index];
        int notpick=solve(index-1,nums,dp)+0;
        return dp[index]=Math.max(take,notpick);
    }
    public int rob(int[] nums) {
        int n=nums.length;
        int dp[]=new int[n];
        Arrays.fill(dp, -1);
        int ans=solve(n-1,nums,dp);
        return ans;
    }
}