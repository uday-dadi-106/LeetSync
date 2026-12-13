class Solution {
    public long maxProduct(int[] nums) {
     long f=0;
     long s=0;
     for(int i=0;i<nums.length;i++){
        long val = Math.abs((long) nums[i]);
        if(val>f){
            s=f;
            f=val;
        }else if(val>s){
            s=val;
        }
     }
     return (long)f*s*100000;

    }
}