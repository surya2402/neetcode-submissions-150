class KthLargest {
    int k;
    PriorityQueue<Integer> pq;
    public KthLargest(int k, int[] nums) {
        pq=new PriorityQueue<>((a,b)->b-a);
        this.k=k;
        for(int num:nums){
            pq.offer(num);
        }
        
    }
    
    public int add(int val) {
        pq.offer(val);
        PriorityQueue<Integer> dummy=new PriorityQueue<>(pq);
        int limit=k;
        while(limit>1){
            dummy.poll();
            limit--;
        }
        return dummy.peek();
    }
}
