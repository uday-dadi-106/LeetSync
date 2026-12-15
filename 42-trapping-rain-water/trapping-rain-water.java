class Solution {
    public int trap(int[] height) {
     int n=height.length;
     int lefthight[]=new int[n];
     lefthight[0]=height[0];
     for(int i=1;i<n;i++){
        lefthight[i]=Math.max(lefthight[i-1],height[i]);
     }
     int rightheight[]=new int[n];
     rightheight[n-1]=height[n-1];
     for(int i=n-2;i>=0;i--){
        rightheight[i]=Math.max(rightheight[i+1],height[i]);
     }
     int totaltrap=0;
     for(int i=0;i<n;i++){
        if(height[i]<lefthight[i]&&height[i]<rightheight[i]){
            totaltrap+=Math.min(lefthight[i],rightheight[i])-height[i];
        }
     }
     return totaltrap;
    }
}