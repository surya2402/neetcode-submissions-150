class Solution {
    public int carFleet(int target, int[] position, int[] speed)  {
        Stack<Double> st=new Stack<>();
        int n=position.length;
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(position[i],i);
        }
        int count=0;
        Arrays.sort(position);
        for(int i=n-1;i>=0;i--){
            double time=(double)(target-position[i])/speed[map.get(position[i])];
            if(!st.isEmpty() && st.peek()>=time){
                continue;
            }
            else{
            st.push(time);
            }
        }
        return st.size();
    }
}
