class Solution {
    public int characterReplacement(String s, int k) {
        int n=s.length();
        int[] freq=new int[26];
        int l=0;
        int r=0;
        int ans=Integer.MIN_VALUE;
        int maxFreq=Integer.MIN_VALUE;
        while(r<n){
            char ch=s.charAt(r);
            freq[ch-'A']++;
            maxFreq=Math.max(freq[ch-'A'],maxFreq);
            while(r-l+1-maxFreq>k){
                char cl=s.charAt(l);
                freq[cl-'A']--;
                l++;
            }
            ans=Math.max(r-l+1,ans);
            r++;

        }
        return ans;
    }
}
