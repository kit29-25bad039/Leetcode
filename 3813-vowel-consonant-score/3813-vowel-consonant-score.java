class Solution {
    public int vowelConsonantScore(String s) {
        int vow=0,cons=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u'){
                vow++;
            }else if(s.charAt(i)>=97&&s.charAt(i)<=123){
                cons++;
            }
        }
        if(cons==0){
            return 0;
        }
        return vow/cons;
    }
}