class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        List<List<Integer>> list=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(i>0&&nums[i]==nums[i-1]){
                continue;
            }
            int j=i+1;
            int k=n-1;
            while(j<k){
                int sum=nums[i]+nums[j]+nums[k];
                if(sum>0){
                    k--;
                }else if(sum<0){
                   j++;
                }else{
                   ArrayList<Integer> l=new ArrayList<Integer>();
                   l.add(nums[i]);
                   l.add(nums[j]);
                   l.add(nums[k]);
                   list.add(new ArrayList(l));
                   j++;
                   k--;
                   while(j<k&&nums[j]==nums[j-1]){
                    j++;
                   }
                   while(j<k&&nums[k]==nums[k+1]){
                    k--;
                   }
                }
            }
        }
        return list;
     /* HashSet<List<Integer>> list=new HashSet<>();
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
      return new ArrayList<>(list);*/
      
    }
}