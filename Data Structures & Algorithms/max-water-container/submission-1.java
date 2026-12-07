class Solution {
    public int maxArea(int[] heights) {
        int ans=Integer.MIN_VALUE;
        int l=0;
        int r=heights.length-1;
        while(l<r){
            int minh=Math.min(heights[l],heights[r]);
            ans=Math.max(minh*(r-l),ans);
            if(heights[l]<heights[r]){
                l++;
            }
            else{
                r--;
            }
        }
        return ans;
    }
}
