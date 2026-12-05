class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer> hs=new HashMap<Integer,Integer>();
       Stack<Integer> sq=new Stack<Integer>();
       for(int i=nums2.length-1;i>=0;i--){
          while(!sq.isEmpty()&&nums2[i]>sq.peek()) sq.pop();
          if(sq.isEmpty()){
            hs.put(nums2[i],-1);
          }else{
            hs.put(nums2[i],sq.peek());
          }
          sq.push(nums2[i]);
       }
       int ans[]=new int[nums1.length];
       int i=0;
       for(int n:nums1){
          ans[i]=hs.get(n);
          i++;
       }
       return ans;
    }
}