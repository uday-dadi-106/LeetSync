class Solution {
    public long subArrayRanges(int[] nums) {
        long sum=0;
        for(int i=0;i<nums.length;i++){
            int small=Integer.MAX_VALUE;
            int large=Integer.MIN_VALUE;
            for(int j=i;j<nums.length;j++){
               small=Math.min(nums[j],small);
               large=Math.max(nums[j],large);
               sum=(long)sum+(long)(large-small);
            }
        }
        return sum;
    }
}