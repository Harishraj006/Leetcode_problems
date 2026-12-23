class Solution {
    public long appealSum(String s) {
        int[] arr=new int[26];
        Arrays.fill(arr,-1);
        long curr=0;
        long tot=0;
        for(int i=0;i<s.length();i++){
            int last=s.charAt(i)-'a';
            curr+=i-arr[last];
            arr[last]=i;
            tot+=curr;
        }
        return tot;
    }
}