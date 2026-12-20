class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<chars.length();i++){
            map.put(chars.charAt(i),limits[i]);
        }
        int out=0;
        for(char c:word.toCharArray()){
            if(map.containsKey(c)&&map.get(c)>0){
                 out++;
                map.put(c,map.get(c)-1);
            }
        }
        return out;
    }
}