class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        // Deque<Integer> dq=new ArrayDeque<>();
        // PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)-> b-a);

        // int n=nums.length;
        // int[] ans=new int[n-k+1];
        // int i=0;
        // for(int num:nums){
        //     dq.offerLast(num);
        //     pq.offer(num);
        //     if(dq.size()==k){
        //         int front=dq.pollFirst();
        //         ans[i]=pq.peek();
        //         i++;
        //         pq.remove(front);
        //     }
        // }
        // return ans;

        // tc for above solution is O(n*k)
        //lets optimize with O(n)

    
            int n=nums.length;
            int l=0;
            int r=0;
            int[] ans=new int[n-k+1];
            int i=0;
            Deque<Integer> dq=new ArrayDeque<>();

            while(r<n){

                while(!dq.isEmpty() && dq.peekLast()<nums[r]){
                    dq.pollLast();
                
                }
                dq.offerLast(nums[r]);

                if(r-l+1==k){
                    ans[i++]=dq.peekFirst();
                    if(dq.peekFirst()==nums[l]){
                    dq.pollFirst();
                    }
                    l++;
                }
                r++;

            }
            return ans;
     }
}
