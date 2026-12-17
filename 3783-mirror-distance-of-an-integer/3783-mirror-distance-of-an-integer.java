class Solution {
    public int reverse(int num){
       int rev=0;
       while(num>0){
        int d=num%10;
         rev=rev*10+d;
        num/=10;
       }
        return rev;
    } 
    public int mirrorDistance(int n) {
        return Math.abs(n-reverse(n));
    }
}