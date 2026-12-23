class Solution {
    public void rotate(int[] nums, int k) {
        int[] temp=new int[nums.length];
        
        int len=nums.length;
        k=k%len;
        //back to front
        for(int i=0;i<k;i++){
            temp[i]=nums[len-k+i];
        }
        //front to back
        for(int i=0;i<len-k;i++){
            temp[k+i]=nums[i];
        }
        for(int i=0;i<len;i++){
            nums[i]=temp[i];
        }
    }
}