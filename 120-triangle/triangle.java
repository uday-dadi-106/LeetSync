class Solution {
    static int solve(int i,int j,List<List<Integer>> list,int dp[][]){
       if(i==list.size()-1) return list.get(i).get(j);
       if(dp[i][j]!=Integer.MAX_VALUE) return dp[i][j];
       int down=solve(i+1,j,list,dp)+list.get(i).get(j);
       int downright=solve(i+1,j+1,list,dp)+list.get(i).get(j);
       return dp[i][j]=Math.min(down,downright); 
    }
    public int minimumTotal(List<List<Integer>> list) {
    int n=list.size();
    int dp[][]=new int[n][n];;
    for(int i=0;i<n;i++){
        Arrays.fill(dp[i],Integer.MAX_VALUE);
    }

    int ans=solve(0,0,list,dp);
    return ans;
    }
}