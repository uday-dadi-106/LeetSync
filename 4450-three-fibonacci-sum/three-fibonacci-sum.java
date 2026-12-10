class Solution {
    public boolean threeFibonacciSum(int n) {
        if(n < 2) return false;
      int prev1=1,prev2=1,prev3=0;
      for(int i=0;i<=n;i++){
       int sum=prev1+prev2+prev3;
       if(sum==n) return true;
       if(sum>n)  return false;
       int cur=prev1+prev2;
       prev3=prev2;
       prev2=prev1;
       prev1=cur;
      }  
      return false;
    }
}