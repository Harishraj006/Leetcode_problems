class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
           char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        if(map.size()<=k)return 0;
        ArrayList<Integer> arr=new ArrayList<>(map.values());
        Collections.sort(arr);
        int count=0;
        int remove=map.size()-k;
        for(int i=0;i<remove;i++){
            count+=arr.get(i);
        }
        return count;

    }
}