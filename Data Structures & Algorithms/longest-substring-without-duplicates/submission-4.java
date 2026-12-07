class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set=new HashSet<>();
        int ans=1;
        int n=s.length();
        if(s.length()==0){
            return 0;
        }
        int l=0;
        int r=0;
        while(r<n){
            char ch=s.charAt(r);
            while(!set.add(ch)){
                if(l<=r){
                set.remove(s.charAt(l));
                l++;
                }
            }
            ans=Math.max(ans,r-l+1);
            r++;

        }
return ans;
    }
}
