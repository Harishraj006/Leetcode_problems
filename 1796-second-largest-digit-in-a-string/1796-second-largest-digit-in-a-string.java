class Solution {
    public int secondHighest(String s) {
        String digit=s.replaceAll("\\D+","");
        int max=-1;
        int sec=-1;
        for(int i=0;i<digit.length();i++){
            int num=digit.charAt(i)-'0';
            if(num>max){
                sec=max;
                max=num;
            }
            else if(num<max&&num>sec){
                sec=num;
            }
        }
        return sec;
    }
}