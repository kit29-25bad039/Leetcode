class Solution {
    public int longestPalindromeSubseq(String s) {
          String s2 = new StringBuilder(s).reverse().toString();
         int[][] dp= new int[s.length()+1][s2.length()+1];
         for(int i=1;i<s.length()+1;i++){
            for(int j=1;j<s2.length()+1;j++){
                boolean temp=s.charAt(i-1)==s2.charAt(j-1);
                if(temp){
                    dp[i][j]=dp[i-1][j-1]+1;
                }else{
                    dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
         }
         return dp[s.length()][s2.length()];
    }
}