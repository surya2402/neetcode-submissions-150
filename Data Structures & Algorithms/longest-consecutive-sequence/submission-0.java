class Solution {
    public int longestConsecutive(int[] nums) {
        int n=nums.length;
        if(n==0){
            return 0;
        }
        TreeSet<Integer> set=new TreeSet<>();
        List<Integer> list=new ArrayList<>();
        int maxCount=1;
        int count=1;
        for(int num:nums){
            set.add(num);
        }
        for(int num:set){
            list.add(num);
        }

        for(int i=1;i<list.size();i++){
            if(list.get(i)-list.get(i-1)==1){
                count++;
            }
            else{
                count=1;
          }
              maxCount=Math.max(maxCount,count);
            
        }
        return maxCount;
    }
}
