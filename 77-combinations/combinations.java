class Solution {
    static void solve(int index,List<List<Integer>> list,ArrayList<Integer> ds,int k,int n){
        if(ds.size()==k){
         list.add(new ArrayList<>(ds));
         return;
        }
        for(int i=index;i<=n;i++){
            ds.add(i);
            solve(i+1,list,ds,k,n);
            ds.remove(ds.size()-1);
           
        }
    }
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> list=new ArrayList<>();
        ArrayList<Integer> ds=new ArrayList<Integer>();
        solve(1,list,ds,k,n);
        return list;
    }
}