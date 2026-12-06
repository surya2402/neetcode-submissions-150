class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int[] left=new int[n+1];
        int[] right=new int[n+1];
        left[0]=1;
        right[n]=1;
        for(int i=1;i<=n;i++){
            left[i]=nums[i-1]*left[i-1];
            right[n-i]=nums[n-i]*right[n-i+1];
        }
        int[] ans=new int[n];
        for(int i=0;i<n;i++){
            ans[i]=left[i]*right[i+1];
        }
        return ans;
    }
}  
