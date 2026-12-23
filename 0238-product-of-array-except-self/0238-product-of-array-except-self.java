class Solution {
    public int[] productExceptSelf(int[] nums) {
        int left=1;
        int right=1;
        int n=nums.length;
        int[] ans=new int[n];
        for(int i=0;i<n;i++){
            ans[i]=left;
            left=left*nums[i];
        }
        for(int i=nums.length-1;i>=0;i--){
            ans[i]*=right;
            right=right*nums[i];
        }
        return ans;

    }
}