class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> st=new Stack<>();
        int n=heights.length;
        int max=0;
        for(int i=0;i<=n;i++){
            
            int cheight=(i==n)?0:heights[i];
            while(!st.isEmpty() && heights[st.peek()]>cheight){
                int height=heights[st.pop()];
                int dep=st.isEmpty()?-1:st.peek();
                int width=i-dep-1;
                max=Math.max(max,width*height);
            }
            st.push(i);
        }
        return max;
    }
}
