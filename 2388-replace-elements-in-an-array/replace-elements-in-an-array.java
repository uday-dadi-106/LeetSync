class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int row=operations.length;
        HashMap<Integer,Integer> list=new HashMap<Integer,Integer>();
        int i=0;
        while(i<nums.length){
            list.put(nums[i],i);
            i++;
        }
        for(int j=0;j<row;j++){
            int f=operations[j][0];
            int s=operations[j][1];
            int index=list.get(f);
            list.remove(f);
            list.put(s,index);
            nums[index]=s;
        }        
    return nums;
    }
}