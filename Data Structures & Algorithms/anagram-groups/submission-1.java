class Solution {
    List<List<String>> result;
    boolean[] visited;
    String[] strs;
    public List<List<String>> groupAnagrams(String[] strs) {
        result=new ArrayList<>();
        this.strs=strs;
        int m=strs.length;
        visited=new boolean[m];
        for(int i=0;i<strs.length;i++){
            if(!visited[i]){
                visited[i]=true;
                anagrams(i);
            }
        }
        return result;
    }
    public void anagrams(int start){
        int[] freq=new int[26];
        String s=strs[start];
        List<String> list=new ArrayList<>();
        for(char ch:s.toCharArray()){
            freq[ch-'a']++;
        }
        list.add(s);
        for(int i=start+1;i<strs.length;i++){
            if(s.length()!=strs[i].length()){
                continue;
            }
            int[] dummy=freq.clone();
            boolean isAnagram=true;
            for(char ch:strs[i].toCharArray()){
                if(dummy[ch-'a']==0){
                    isAnagram=false;
                    break;
                }
                dummy[ch-'a']--;
            }
            if(isAnagram){
            list.add(strs[i]);
            visited[i]=true;
            }
        }

        result.add(list);
    }
}
