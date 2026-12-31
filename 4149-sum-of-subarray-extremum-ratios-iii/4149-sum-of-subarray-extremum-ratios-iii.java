class Solution {
    public long extremumRatioSum(int[] nums) {
        long ans=0L;
        long count=1L;
        for(int i=1;i<nums.length;i++){
            if(nums[i]==nums[i-1]){
                count++;
            }
            else{
                ans+=count*(count+1L)/2L;
                count=1L;
            }
        }
        ans+=count*(count+1L)/2L;
        return ans;
    }
}