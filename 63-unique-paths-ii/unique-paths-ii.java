class Solution {
    static int solve(int i,int j,int m,int n,int[][] matrix,int dp[][]){
        if(i>m||j>n) return 0;
        if(matrix[i][j] == 1) return 0;
        if(i==m&&j==n) return 1;
        if(dp[i][j]!=-1) return dp[i][j];
        int right=solve(i,j+1,m,n,matrix,dp);
        int bottom=solve(i+1,j,m,n,matrix,dp);
        return dp[i][j]=right+bottom;
    }
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m=obstacleGrid.length;
        int n=obstacleGrid[0].length;
        int dp[][]=new int[m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(dp[i],-1);
        }
        int ans=solve(0,0,m-1,n-1,obstacleGrid,dp);
        return ans;  
    }
}