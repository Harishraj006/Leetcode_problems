class Solution {
    public long extremumRatioSum(int[] nums) {
        long answer=0L;
        long count=1L;
        for(int i=1;i<nums.length;i++){
            if(nums[i]==nums[i-1]){
                count++;
            }
            else{
                answer+=count*(count+1L)/2L;
                count=1L;
            }
        }
        answer+=count*(count+1L)/2L;
        return answer;
        
    }
}