class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
      HashSet<List<Integer>> list=new HashSet<>();
      for(int i=0;i<nums.length-1;i++){
        HashSet<Integer> set=new HashSet<Integer>();
        for(int j=i+1;j<nums.length;j++){
            int sep=-(nums[i]+nums[j]);
            if(set.contains(sep)){
              ArrayList<Integer> l=new ArrayList<Integer>();
              l.add(nums[i]);
              l.add(nums[j]);
              l.add(sep);
              Collections.sort(l);
              list.add(l);
            }
           set.add(nums[j]);
        }
      }
      return new ArrayList<>(list);
    }
}