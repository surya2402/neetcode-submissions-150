// class Solution {
//     public boolean checkInclusion(String s1, String s2) {
//         int[] freq=new int[26];
       
//         for(char ch:s1.toCharArray()){
//             freq[ch-'a']++;
//         }
//         int n=s2.length();
//         int m=s1.length();
//         for(int i=0;i<=n-m;i++){
//             char ch=s2.charAt(i);
//             if(freq[ch-'a']<1){
//                 continue;
//             }
//             boolean isPer=true;
//             int[] clone=freq.clone();
//             for(int j=0;j<m;j++){
//                 char cl=s2.charAt(i+j);
//                 if(clone[cl-'a']>0){
//                     clone[cl-'a']--;
//                 }
//                 else{
//                     isPer=false;
//                     break;
//                 }
                
//             }
//             if(isPer){
//                 return true;
//             }
//         }
//         return false;
//     }
// }
// the above approach is taking O(n2) so how to optimize it we will use sliding window

class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] freq=new int[26];
        int[] window=new int[26];
       
        for(char ch:s1.toCharArray()){
            freq[ch-'a']++;
        }
        int l=0;
        int r=0;
        int n=s2.length();
        int m=s1.length();
        while(r<n){
            char ch=s2.charAt(r);
            window[ch-'a']++;

            while(r-l+1>m){
                window[s2.charAt(l)-'a']--;
                l++;
            }
            if(r-l+1==m){
                if(Arrays.equals(window,freq)){
                    return true;
                }
            }
            r++;
        }
        return false;
    }
}


