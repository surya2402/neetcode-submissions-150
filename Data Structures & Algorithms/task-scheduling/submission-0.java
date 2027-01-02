class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] freq=new int[26];
        for(char ch:tasks){
            freq[ch-'A']++;
        }
        Arrays.sort(freq);
        PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)->b-a);
        
        for(int f:freq){
            if(f>0){
                pq.offer(f);
            }
        }

        int time=0;
        while(!pq.isEmpty()){
            List<Integer> list=new ArrayList<>();
            int cycle=n+1;
            while(cycle>0 && !pq.isEmpty()){
                int curr=pq.poll();
                if(curr>1){
                    list.add(curr-1);
                }
                cycle--;
                time++;
            }
           
            for(int num:list){
                pq.offer(num);
            }
            if(!pq.isEmpty()){
                time+=cycle;
            }
        }
        return time;
    }
}
