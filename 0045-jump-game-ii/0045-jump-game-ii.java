class Solution {
    public int jump(int[] nums) {
        int jump=0;
        int current=0;
        int farth=0;
        for(int i=0;i<nums.length-1;i++){
            farth=Math.max(farth,i+nums[i]);
            if(i==current){
                jump++;
                current=farth;
            }
        }
        return jump;
    }
}