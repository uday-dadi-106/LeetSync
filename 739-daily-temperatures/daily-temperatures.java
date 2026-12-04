class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n=temperatures.length;
        Stack<Integer> sq=new Stack<Integer>();
        int ans[]=new int[n];
        for(int i=n-1;i>=0;i--){
            while(!sq.isEmpty()&&temperatures[i]>=temperatures[sq.peek()]){
                sq.pop();
            }
            if(sq.isEmpty()){
                ans[i]=0;
            }else{
                ans[i]=sq.peek()-i;
            }
            sq.push(i);
        }
        return ans;
    }
}