class Solution {
    public String minWindow(String s, String t) {
        int n=s.length();
        int m=t.length();

        if(m>n || m==0){
            return "";
        }

        int[] freq=new int[128];

        for(char ch:t.toCharArray()){
            freq[ch]++;
        }

        int l=0;
        int r=0;
        int remain=m;
        int minlen=Integer.MAX_VALUE;
        int start=0;
        int end=0;
        while(r<n){
            char ch=s.charAt(r);
            if(freq[ch]>0){
                remain--;
            }
            freq[ch]--;
            while(remain==0){
                if(r-l+1<minlen){
                    minlen=r-l+1;
                    start=l;
                    end=r;
                }
                char cl=s.charAt(l);
                freq[cl]++;
                if(freq[cl]>0){
                    remain++;
                }
         
                l++;
            }

            r++;
        }
        return minlen==Integer.MAX_VALUE?"":s.substring(start,end+1);
    }
}
