class Solution {
    public int minStartValue(int[] nums) {
       for(int i=1; ;i++){
        int sum=i;
        boolean flag=true;
        for(int j=0;j<nums.length;j++){
            sum=sum+nums[j];
            if(sum<1){
                flag=false;
                break;
            }
        }
        if(flag==true) return i;
       } 
    }
}