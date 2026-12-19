class Solution {
    public long maximumTripletValue(int[] nums) {
    long ans=0;
     int n=nums.length;
     for(int i=0;i<n-2;i++){
        for(int j=i+1;j<n-1;j++){
            long max=Integer.MIN_VALUE;
            for(int k=j+1;k<n;k++){
                max=(long)(nums[i]-nums[j])*nums[k];
                ans=Math.max(ans,max);
            }
        }
     }
     return ans;
    }
}