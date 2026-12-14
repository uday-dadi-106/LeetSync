class Solution {
    public int maxScore(String s) {
        int max=Integer.MIN_VALUE;
        for(int i=0;i<s.length()-1;i++){
            int left=0;
            int right=0;
            int l=0;
            int r=i+1;
            while(l<=i){
                if(s.charAt(l)=='0') left++;
                l++;
            }
            while(r<s.length()){
                if(s.charAt(r)=='1') right++;
                r++;
            }
            max=Math.max(left+right,max);
        }
        return max;
    }
}