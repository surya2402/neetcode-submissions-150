class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)->map.get(b)-map.get(a));
        for(int num:map.keySet()){
            pq.offer(num);
        }
        Integer[] ans=new Integer[k];
        int i=0;
        while(i<k){
            ans[i]=pq.poll();
            i++;
        }
        return Arrays.stream(ans).mapToInt(Integer::intValue).toArray();
        
    }
}
