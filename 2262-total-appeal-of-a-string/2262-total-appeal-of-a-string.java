class Solution {
    public long appealSum(String s) {
        int[] arr=new int[26];
        long curr=0L;
        long ans=0L;
        Arrays.fill(arr,-1);
        for(int i=0;i<s.length();i++){
            int last=s.charAt(i)-'a';
            curr+=i-arr[last];
            arr[last]=i;
            ans+=curr;
        }
        return ans;
    }
}