class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq=new ArrayDeque<>();
        PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)-> b-a);

        int n=nums.length;
        int[] ans=new int[n-k+1];
        int i=0;
        for(int num:nums){
            dq.offerLast(num);
            pq.offer(num);
            if(dq.size()==k){
                int front=dq.pollFirst();
                ans[i]=pq.peek();
                i++;
                pq.remove(front);
            }
        }
        return ans;
    }
}
