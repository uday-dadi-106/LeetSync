class Solution {
    static int solve(int i,int j,int matrix[][],int dp[][]){
        if(j < 0 || j >= matrix[0].length) return (int)1e9;
        if(i==0) return matrix[0][j];
         if(dp[i][j]!=Integer.MAX_VALUE) return dp[i][j];
        int up=solve(i-1,j,matrix,dp)+matrix[i][j];
        int left=solve(i-1,j-1,matrix,dp)+matrix[i][j];
        int right=solve(i-1,j+1,matrix,dp)+matrix[i][j];
        return dp[i][j]=Math.min(up,Math.min(left,right));
    }
    public int minFallingPathSum(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        int dp[][]=new int[n][m];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],Integer.MAX_VALUE);
        }
        int min=Integer.MAX_VALUE;
        for(int j=0;j<n;j++){
            min=Math.min(min,solve(n-1,j,matrix,dp));
        }
        return min;
    }
}