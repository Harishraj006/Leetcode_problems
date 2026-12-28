class Solution {
    public int[] findErrorNums(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int dup=-1;
        int miss=-1;
        int n=nums.length;
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for(int i=1;i<=n;i++){
            if(map.getOrDefault(i,0)==2){
                dup=i;
            }
            if(map.getOrDefault(i,0)==0){
                miss=i;
            }
        }
        return new int[]{dup,miss};
    }
}