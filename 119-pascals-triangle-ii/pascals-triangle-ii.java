class Solution {
    public List<Integer> getRow(int rowIndex) {
        int n=rowIndex;
        List<List<Integer>> list=new ArrayList<>();
        ArrayList<Integer> ds=new  ArrayList<Integer>();
        ds.add(1);
        list.add(ds);
        for(int i=1;i<=n;i++){
            ArrayList<Integer> ds1=new  ArrayList<Integer>();
            ds1.add(1);
            for(int j=0;j<list.get(i-1).size()-1;j++){
               int val=list.get(i-1).get(j)+list.get(i-1).get(j+1);
               ds1.add(val);
            }
            ds1.add(1);
            list.add(ds1);
        }
        return list.get(n);
    }
}