class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        HashSet<List<Integer>> list=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
               HashSet<Long> set=new HashSet<>();
               for(int k=j+1;k<nums.length;k++){
                  long s=(long)target-nums[i]-nums[j]-nums[k];
                  if(set.contains(s)){
                    ArrayList<Integer> l=new ArrayList<Integer>();
                    l.add(nums[i]);
                    l.add(nums[j]);
                    l.add(nums[k]);
                    l.add((int)s);
                    Collections.sort(l);
                    list.add(l);
                  }
                  set.add((long)nums[k]);
               }
            }
        }
        return new ArrayList<>(list);
    }
}